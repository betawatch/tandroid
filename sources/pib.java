// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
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
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pib implements v3a, cq3, nkb, sa4, bf9, qkd, OnCompleteListener, mud, hgd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public pib(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = cmb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new amb(k));
            return;
        }
        String k2 = cmb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                amb ambVar = (amb) hashMap.get(str.trim());
                if (ambVar != null) {
                    ((ArrayList) this.b).add(ambVar);
                }
            }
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
    private final void j(Object obj, Object obj2) {
        boolean z;
        kra kraVar;
        nxd nxdVar;
        kra kraVar2;
        ab4 ab4Var;
        dy dyVar = (dy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        azd azdVar = (azd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        azdVar.getClass();
        xb6 j = dyVar.j();
        vb6 vb6Var = j.b;
        vb6Var.getClass();
        eye eyeVar = azdVar.B;
        ab4[] ab4VarArr = eyeVar == null ? null : eyeVar.b;
        if (ab4VarArr != null) {
            int length = ab4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    ab4Var = null;
                    break;
                }
                ab4Var = ab4VarArr[r11];
                if ("location_updates_with_callback".equals(ab4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (ab4Var != null && ab4Var.b() >= 1) {
                z = true;
                kraVar = azdVar.G;
                synchronized (kraVar) {
                    try {
                        try {
                            nxd nxdVar2 = (nxd) azdVar.G.get(vb6Var);
                            if (nxdVar2 == null || z) {
                                nxdVar = new nxd(dyVar);
                                azdVar.G.put(vb6Var, nxdVar);
                            } else {
                                nxdVar2.U(j);
                                nxdVar = nxdVar2;
                                nxdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(vb6Var.a);
                            String str = vb6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                hef hefVar = (hef) azdVar.k();
                                if (nxdVar2 == null) {
                                    nxdVar2 = null;
                                }
                                kvd kvdVar = new kvd(null, taskCompletionSource);
                                Parcel R = hefVar.R();
                                int i = asd.a;
                                R.writeInt(1);
                                int r = v4f.r(R, 20293);
                                v4f.q(R, 1, 4);
                                R.writeInt(2);
                                v4f.f(R, 2, nxdVar2);
                                v4f.f(R, 3, nxdVar);
                                v4f.l(R, 6, sb2);
                                v4f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                asd.c(R, kvdVar);
                                hefVar.V(R, 88);
                                kraVar2 = kraVar;
                            } else {
                                hef hefVar2 = (hef) azdVar.k();
                                int i2 = locationRequest.a;
                                kraVar2 = kraVar;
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
                                kyd kydVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                szd szdVar = new szd(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), kydVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                fwd fwdVar = new fwd(taskCompletionSource, nxdVar);
                                int i6 = nxd.c;
                                IInterface queryLocalInterface = nxdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface sifVar = queryLocalInterface instanceof imf ? (imf) queryLocalInterface : new sif(nxdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = fwdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface dteVar = queryLocalInterface2 instanceof n3f ? (n3f) queryLocalInterface2 : new dte(fwdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = hefVar2.R();
                                int i7 = asd.a;
                                R2.writeInt(1);
                                int r2 = v4f.r(R2, 20293);
                                v4f.q(R2, 1, 4);
                                R2.writeInt(1);
                                v4f.k(R2, 2, szdVar, 0);
                                v4f.f(R2, 5, sifVar.asBinder());
                                v4f.f(R2, 6, dteVar.asBinder());
                                v4f.l(R2, 8, sb2);
                                v4f.s(R2, r2);
                                hefVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = kraVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        kraVar = azdVar.G;
        synchronized (kraVar) {
        }
    }

    public final void A(mse mseVar, long j, boolean z) {
        try {
            ase aseVar = (ase) mseVar.g();
            mye myeVar = (mye) mseVar.o().g();
            myeVar.b();
            mze.n((mze) myeVar.b, z);
            aseVar.b();
            mse.r((mse) aseVar.b, (mze) myeVar.a());
            mse mseVar2 = (mse) aseVar.a();
            swe sweVar = (swe) this.b;
            if (j != 0) {
                hwe hweVar = (hwe) sweVar.g();
                hweVar.b();
                swe.r((swe) hweVar.b, j);
                sweVar = (swe) hweVar.a();
            }
            I(mseVar2, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(mse mseVar, int i, long j, boolean z) {
        try {
            hwe hweVar = (hwe) ((swe) this.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            this.b = (swe) hweVar.a();
            ase aseVar = (ase) mseVar.g();
            mye myeVar = (mye) mseVar.o().g();
            myeVar.b();
            mze.n((mze) myeVar.b, z);
            aseVar.b();
            mse.r((mse) aseVar.b, (mze) myeVar.a());
            mse mseVar2 = (mse) aseVar.a();
            swe sweVar = (swe) this.b;
            if (j != 0) {
                hwe hweVar2 = (hwe) sweVar.g();
                hweVar2.b();
                swe.r((swe) hweVar2.b, j);
                sweVar = (swe) hweVar2.a();
            }
            I(mseVar2, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(cve cveVar) {
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.p((a0f) t.b, cveVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        n9d n9dVar = (n9d) this.c;
        n9dVar.c.a(f);
        n9dVar.d.a(f);
        n9dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(a6d.b(r11, r6)) == false) goto L58;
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
    @Override // nkb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        c6d c6dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        pib pibVar = this;
        c38 c38Var = (c38) pibVar.b;
        c38Var.L(i + i2, bArr);
        c38Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            j6d.d(c38Var);
            while (!TextUtils.isEmpty(c38Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = c38Var.b;
                        String n = c38Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        c38Var.N(i5);
                        if (c2 == 0) {
                            aze.b(new xs9(arrayList2), mkbVar, kv2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(c38Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    nf6.i("A style block was found after the first cue.");
                                    return;
                                }
                                c38Var.n(StandardCharsets.UTF_8);
                                a6d a6dVar = (a6d) pibVar.c;
                                c38 c38Var2 = a6dVar.a;
                                StringBuilder sb2 = a6dVar.b;
                                sb2.setLength(0);
                                int i6 = c38Var.b;
                                while (!TextUtils.isEmpty(c38Var.n(StandardCharsets.UTF_8))) {
                                }
                                c38Var2.L(c38Var.b, c38Var.a);
                                c38Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    a6d.c(c38Var2);
                                    if (c38Var2.a() >= 5 && "::cue".equals(c38Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = c38Var2.b;
                                        String b = a6d.b(c38Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                c38Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = c38Var2.b;
                                                int i9 = c38Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) c38Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = c38Var2.y((i8 - 1) - c38Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(a6d.b(c38Var2, sb2))) {
                                                b6d b6dVar = new b6d();
                                                b6dVar.a = "";
                                                b6dVar.b = "";
                                                b6dVar.c = Collections.EMPTY_SET;
                                                b6dVar.d = "";
                                                b6dVar.e = str2;
                                                b6dVar.g = z;
                                                b6dVar.i = z;
                                                b6dVar.j = i4;
                                                b6dVar.k = i4;
                                                b6dVar.l = i4;
                                                b6dVar.m = i4;
                                                b6dVar.n = i4;
                                                b6dVar.p = i4;
                                                b6dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = a6d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            b6dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = gic.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        b6dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        b6dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        b6dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        v2f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        b6dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = c38Var2.b;
                                                    str5 = a6d.b(c38Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        c38Var2.N(i11);
                                                        a6d.c(c38Var2);
                                                        String a = a6d.a(c38Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(a6d.b(c38Var2, sb2))) {
                                                            a6d.c(c38Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = c38Var2.b;
                                                                    String b2 = a6d.b(c38Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        c38Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = c38Var2.b;
                                                                String b3 = a6d.b(c38Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        c38Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    b6dVar.f = tn2.a(sb, true);
                                                                    b6dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        b6dVar.h = tn2.a(sb, true);
                                                                        b6dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                b6dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                b6dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            b6dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                b6dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            b6dVar.e = gyd.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    b6dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = a6d.d.matcher(gyd.c(sb));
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
                                                                                            b6dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            b6dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            b6dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            jnb.c();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    b6dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    amd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            b6dVar.l = 1;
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
                                                    arrayList3.add(b6dVar);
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
                                Pattern pattern = h6d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = c38Var.n(charset);
                                if (n2 == null) {
                                    c6dVar = null;
                                } else {
                                    Pattern pattern2 = h6d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        c6dVar = h6d.d(null, matcher3, c38Var, arrayList);
                                    } else {
                                        c6dVar = null;
                                        String n3 = c38Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                c6dVar = h6d.d(n2.trim(), matcher4, c38Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (c6dVar != null) {
                                    arrayList2.add(c6dVar);
                                }
                            }
                            pibVar = this;
                        }
                    }
                }
            }
        } catch (f38 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void F(g1f g1fVar) {
        try {
            l41 l41Var = (l41) this.c;
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.r((a0f) t.b, g1fVar);
            l41Var.o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // sa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(float f, int i) {
        boolean z;
        n9d n9dVar = (n9d) this.c;
        boolean z2 = true;
        if ((n9dVar.c() == 0.0f && n9dVar.s == 2) || n9dVar.s == 3) {
            n9dVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = n9dVar.x;
            int i3 = n9dVar.w;
            if (i2 != i3) {
                n9dVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                n9dVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        n9dVar.a();
    }

    public final void H(v1f v1fVar) {
        if (v1fVar == null) {
            return;
        }
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.s((a0f) t.b, v1fVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(mse mseVar, swe sweVar) {
        if (mseVar == null) {
            return;
        }
        try {
            sze t = a0f.t();
            t.c(sweVar);
            t.b();
            a0f.n((a0f) t.b, mseVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(mte mteVar, swe sweVar) {
        try {
            sze t = a0f.t();
            t.c(sweVar);
            t.b();
            a0f.o((a0f) t.b, mteVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // nkb
    public final int K() {
        return 1;
    }

    @Override // cq3
    public final void a(String str, String str2) {
        vtc vtcVar = (vtc) this.c;
        dq3 dq3Var = (dq3) this.b;
        if (!vtcVar.K) {
            if (dq3Var == vtcVar.f) {
                vtcVar.a(str, str2);
                return;
            }
            return;
        }
        if (dq3Var == vtcVar.V) {
            vtcVar.V = null;
            if (!str.isEmpty()) {
                vtcVar.v(dq3Var, str);
            }
            vtcVar.g();
            ue4.b("VoiceLive: field: final words in (" + vtcVar.M.size() + " words)");
            vtcVar.p();
            return;
        }
        if (dq3Var != vtcVar.f) {
            return;
        }
        ue4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            vtcVar.v(dq3Var, str);
        }
        vtcVar.f = null;
        if (m9f.a == vtcVar) {
            m9f.a = null;
        }
        vtcVar.d = null;
        vtcVar.e = null;
        vtcVar.g();
        vtcVar.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 11:
                hed hedVar = new hed((id4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                ydd yddVar = (ydd) ((ved) obj).k();
                ro roVar = (ro) this.c;
                Parcel c = yddVar.c();
                mdd.c(c, hedVar);
                mdd.b(c, roVar);
                yddVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                kqd kqdVar = (kqd) this.b;
                String str = (String) this.c;
                ssf ssfVar = (ssf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                u2f.j("Not connected to device", kqdVar.G == 2);
                hid hidVar = (hid) ssfVar.k();
                Parcel R = hidVar.R();
                R.writeString(str);
                hidVar.W(R, 5);
                synchronized (kqdVar.t) {
                    if (kqdVar.q != null) {
                        taskCompletionSource.setException(qxd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        kqdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // v3a
    public final void b(c38 c38Var) {
        gcc gccVar = (gcc) this.c;
        SparseArray sparseArray = gccVar.h;
        ze1 ze1Var = (ze1) this.b;
        if (c38Var.A() != 0 || (c38Var.A() & 128) == 0) {
            return;
        }
        c38Var.O(6);
        int a = c38Var.a() / 4;
        for (int i = 0; i < a; i++) {
            c38Var.k(0, 4, ze1Var.b);
            ze1Var.l(0);
            int f = ze1Var.f(16);
            ze1Var.n(3);
            if (f == 0) {
                ze1Var.n(13);
            } else {
                int f2 = ze1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new w3a(new a8c(gccVar, f2)));
                    gccVar.n++;
                }
            }
        }
        if (gccVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // qkd
    public final void b0(String str, long j, int i, bkd bkdVar, long j2, long j3) {
        ((jkd) this.c).g = null;
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.b0(str, j, i, bkdVar, j2, j3);
        }
    }

    @Override // cq3
    public final void d(String[] strArr, float[] fArr, int i) {
        dq3 dq3Var = (dq3) this.b;
        vtc vtcVar = (vtc) this.c;
        if (dq3Var == vtcVar.f) {
            String[] j = cp3.j(strArr, fArr, i);
            vtcVar.J = j;
            ytc ytcVar = vtcVar.h;
            if (ytcVar != null) {
                ytcVar.setDetected(j);
            }
            ntc ntcVar = vtcVar.L;
            if (ntcVar != null) {
                ntcVar.setDetected(vtcVar.J);
            }
        }
    }

    @Override // cq3
    public final void e(float f) {
        dq3 dq3Var = (dq3) this.b;
        vtc vtcVar = (vtc) this.c;
        if (dq3Var == vtcVar.f) {
            vtcVar.e(f);
        }
    }

    @Override // cq3
    public final void f(String str) {
        ((vtc) this.c).o((dq3) this.b, str, -1);
    }

    @Override // hgd
    public final void g(Bitmap bitmap) {
        ipb ipbVar = (ipb) this.b;
        ipbVar.c = bitmap;
        kgf kgfVar = (kgf) this.c;
        kgfVar.l = ipbVar;
        kgfVar.b();
    }

    @Override // cq3
    public final void h(int i, String str) {
        ((vtc) this.c).o((dq3) this.b, str, i);
    }

    @Override // cq3
    public final void i(String str) {
        dq3 dq3Var = (dq3) this.b;
        vtc vtcVar = (vtc) this.c;
        if (dq3Var == vtcVar.f) {
            vtcVar.i(str);
        }
    }

    public final void k(od9 od9Var, v59 v59Var) {
        bt btVar = (bt) this.b;
        nnc nncVar = (nnc) btVar.get(od9Var);
        if (nncVar == null) {
            nncVar = nnc.a();
            btVar.put(od9Var, nncVar);
        }
        nncVar.c = v59Var;
        nncVar.a |= 8;
    }

    public final void l(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new vlc(this, ob3Var, (byte) 1));
        }
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((amb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? cmb.k(str, (Attributes) this.c) : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer n(String str) {
        String m = m(str);
        if (m == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(m.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = cmb.a;
            String lowerCase = m.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    public final boolean o() {
        xwc xwcVar = (xwc) this.c;
        return xwcVar.R0 > 0.0f || xwcVar.u0();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        le1 le1Var;
        aod aodVar = (aod) this.b;
        le1 le1Var2 = (le1) this.c;
        h07 h07Var = aodVar.b;
        ii6 ii6Var = aod.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            ii6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ii6Var.a, ii6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
                boolean z3 = !z && le1Var2.y;
                if (h07Var != null || (le1Var = aodVar.c) == null) {
                }
                boolean z4 = le1Var.w;
                boolean z5 = le1Var.s;
                i07 i07Var = new i07();
                if (Build.VERSION.SDK_INT >= 30) {
                    i07Var.b = z3;
                    i07Var.d = z4;
                    i07Var.c = z5;
                }
                h07.i(new j07(i07Var));
                Log.i(ii6Var.a, ii6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(aodVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    ipd ipdVar = aodVar.e;
                    u2f.h(ipdVar);
                    gnd gndVar = new gnd(ipdVar);
                    h07.b();
                    h07.c().f = gndVar;
                    qgf.a(scf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(ii6Var.a, ii6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
        if (z) {
        }
        if (h07Var != null) {
        }
    }

    public final v59 p(od9 od9Var, int i) {
        nnc nncVar;
        v59 v59Var;
        bt btVar = (bt) this.b;
        int d = btVar.d(od9Var);
        if (d >= 0 && (nncVar = (nnc) btVar.i(d)) != null) {
            int i2 = nncVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                nncVar.a = i3;
                if (i == 4) {
                    v59Var = nncVar.b;
                } else if (i == 8) {
                    v59Var = nncVar.c;
                } else {
                    nf6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    btVar.g(d);
                    nncVar.a = 0;
                    nncVar.b = null;
                    nncVar.c = null;
                    nnc.d.r0(nncVar);
                }
                return v59Var;
            }
        }
        return null;
    }

    public final void q(od9 od9Var) {
        nnc nncVar = (nnc) ((bt) this.b).get(od9Var);
        if (nncVar == null) {
            return;
        }
        nncVar.a &= -2;
    }

    public final void r(od9 od9Var) {
        bt btVar = (bt) this.b;
        zl6 zl6Var = (zl6) this.c;
        int m = zl6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (od9Var == zl6Var.n(m)) {
                Object[] objArr = zl6Var.c;
                Object obj = objArr[m];
                Object obj2 = bmd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    zl6Var.a = true;
                }
            } else {
                m--;
            }
        }
        nnc nncVar = (nnc) btVar.get(od9Var);
        if (nncVar != null) {
            btVar.remove(od9Var);
            nncVar.a = 0;
            nncVar.b = null;
            nncVar.c = null;
            nnc.d.r0(nncVar);
        }
    }

    @Override // nkb
    public final /* synthetic */ dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new dbb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override // qkd
    public final void t0(String str, long j, long j2, long j3) {
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.t0(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        dv9 dv9Var = (dv9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : dv9Var.d(bundle).onSuccessTask(oq3.d, ohd.a);
    }

    public final void u(hmc hmcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new bac(this, hmcVar, (byte) 24));
        }
    }

    public final int v(Context context, m35 m35Var) {
        u2f.h(context);
        u2f.h(m35Var);
        int i = 0;
        if (!m35Var.v()) {
            return 0;
        }
        int i2 = m35Var.i();
        int w = w(i2);
        if (w != -1) {
            return w;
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
                i = ((s35) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int w(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void x(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new no(status));
            }
        }
    }

    public final void y(mse mseVar) {
        try {
            I(mseVar, (swe) this.b);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void z(mse mseVar, int i, long j) {
        try {
            hwe hweVar = (hwe) ((swe) this.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            swe sweVar = (swe) hweVar.a();
            this.b = sweVar;
            if (j != 0) {
                hwe hweVar2 = (hwe) sweVar.g();
                hweVar2.b();
                swe.r((swe) hweVar2.b, j);
                sweVar = (swe) hweVar2.a();
            }
            I(mseVar, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // nkb
    public final void reset() {
    }

    @Override // v3a
    public final void c(ryb rybVar, ga4 ga4Var, icc iccVar) {
    }

    public /* synthetic */ pib(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ pib(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public pib(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new id4(context, id4.o, new gqb("mlkit:vision"), p35.c);
    }

    public pib(Context context, swe sweVar) {
        this.a = (byte) 17;
        l41 l41Var = new l41((byte) 12);
        try {
            fbc.b(context);
            l41Var.c = fbc.a().c(o61.e).a("PLAY_BILLING_LIBRARY", new q54("proto"), new ihd());
        } catch (Throwable unused) {
            l41Var.b = true;
        }
        this.c = l41Var;
        this.b = sweVar;
    }

    public pib(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new ryd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public pib(myd mydVar) {
        this.a = (byte) 22;
        this.c = new w3f();
        this.b = mydVar;
        qdf.O3();
    }

    public pib(s35 s35Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        u2f.h(s35Var);
        this.c = s35Var;
    }

    public pib(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new c38();
                this.c = new a6d();
                break;
            case 8:
            default:
                this.b = new bt(0);
                this.c = new zl6();
                break;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public pib(Handler handler, wlc wlcVar) {
        this.a = (byte) 3;
        if (wlcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = wlcVar;
    }

    public pib(vtc vtcVar) {
        this.a = (byte) 5;
        this.c = vtcVar;
    }

    public pib(gcc gccVar) {
        this.a = (byte) 2;
        this.c = gccVar;
        this.b = new ze1(4, new byte[4]);
    }

    public /* synthetic */ pib(byte b, boolean z) {
        this.a = b;
    }
}
