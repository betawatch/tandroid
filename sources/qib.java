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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qib implements w3a, cq3, okb, ta4, cf9, rkd, OnCompleteListener, nud, igd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public qib(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = dmb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new bmb(k));
            return;
        }
        String k2 = dmb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                bmb bmbVar = (bmb) hashMap.get(str.trim());
                if (bmbVar != null) {
                    ((ArrayList) this.b).add(bmbVar);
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
        lra lraVar;
        oxd oxdVar;
        lra lraVar2;
        bb4 bb4Var;
        dy dyVar = (dy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        bzd bzdVar = (bzd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        bzdVar.getClass();
        yb6 j = dyVar.j();
        wb6 wb6Var = j.b;
        wb6Var.getClass();
        fye fyeVar = bzdVar.B;
        bb4[] bb4VarArr = fyeVar == null ? null : fyeVar.b;
        if (bb4VarArr != null) {
            int length = bb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    bb4Var = null;
                    break;
                }
                bb4Var = bb4VarArr[r11];
                if ("location_updates_with_callback".equals(bb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (bb4Var != null && bb4Var.b() >= 1) {
                z = true;
                lraVar = bzdVar.G;
                synchronized (lraVar) {
                    try {
                        try {
                            oxd oxdVar2 = (oxd) bzdVar.G.get(wb6Var);
                            if (oxdVar2 == null || z) {
                                oxdVar = new oxd(dyVar);
                                bzdVar.G.put(wb6Var, oxdVar);
                            } else {
                                oxdVar2.U(j);
                                oxdVar = oxdVar2;
                                oxdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(wb6Var.a);
                            String str = wb6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                ief iefVar = (ief) bzdVar.k();
                                if (oxdVar2 == null) {
                                    oxdVar2 = null;
                                }
                                lvd lvdVar = new lvd(null, taskCompletionSource);
                                Parcel R = iefVar.R();
                                int i = bsd.a;
                                R.writeInt(1);
                                int r = w4f.r(R, 20293);
                                w4f.q(R, 1, 4);
                                R.writeInt(2);
                                w4f.f(R, 2, oxdVar2);
                                w4f.f(R, 3, oxdVar);
                                w4f.l(R, 6, sb2);
                                w4f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                bsd.c(R, lvdVar);
                                iefVar.V(R, 88);
                                lraVar2 = lraVar;
                            } else {
                                ief iefVar2 = (ief) bzdVar.k();
                                int i2 = locationRequest.a;
                                lraVar2 = lraVar;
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
                                lyd lydVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                tzd tzdVar = new tzd(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), lydVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                gwd gwdVar = new gwd(taskCompletionSource, oxdVar);
                                int i6 = oxd.c;
                                IInterface queryLocalInterface = oxdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface tifVar = queryLocalInterface instanceof jmf ? (jmf) queryLocalInterface : new tif(oxdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = gwdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface eteVar = queryLocalInterface2 instanceof o3f ? (o3f) queryLocalInterface2 : new ete(gwdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = iefVar2.R();
                                int i7 = bsd.a;
                                R2.writeInt(1);
                                int r2 = w4f.r(R2, 20293);
                                w4f.q(R2, 1, 4);
                                R2.writeInt(1);
                                w4f.k(R2, 2, tzdVar, 0);
                                w4f.f(R2, 5, tifVar.asBinder());
                                w4f.f(R2, 6, eteVar.asBinder());
                                w4f.l(R2, 8, sb2);
                                w4f.s(R2, r2);
                                iefVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = lraVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        lraVar = bzdVar.G;
        synchronized (lraVar) {
        }
    }

    public final void A(nse nseVar, long j, boolean z) {
        try {
            bse bseVar = (bse) nseVar.g();
            nye nyeVar = (nye) nseVar.o().g();
            nyeVar.b();
            nze.n((nze) nyeVar.b, z);
            bseVar.b();
            nse.r((nse) bseVar.b, (nze) nyeVar.a());
            nse nseVar2 = (nse) bseVar.a();
            twe tweVar = (twe) this.b;
            if (j != 0) {
                iwe iweVar = (iwe) tweVar.g();
                iweVar.b();
                twe.r((twe) iweVar.b, j);
                tweVar = (twe) iweVar.a();
            }
            I(nseVar2, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(nse nseVar, int i, long j, boolean z) {
        try {
            iwe iweVar = (iwe) ((twe) this.b).g();
            iweVar.b();
            twe.p((twe) iweVar.b, i);
            this.b = (twe) iweVar.a();
            bse bseVar = (bse) nseVar.g();
            nye nyeVar = (nye) nseVar.o().g();
            nyeVar.b();
            nze.n((nze) nyeVar.b, z);
            bseVar.b();
            nse.r((nse) bseVar.b, (nze) nyeVar.a());
            nse nseVar2 = (nse) bseVar.a();
            twe tweVar = (twe) this.b;
            if (j != 0) {
                iwe iweVar2 = (iwe) tweVar.g();
                iweVar2.b();
                twe.r((twe) iweVar2.b, j);
                tweVar = (twe) iweVar2.a();
            }
            I(nseVar2, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(dve dveVar) {
        try {
            tze t = b0f.t();
            t.c((twe) this.b);
            t.b();
            b0f.p((b0f) t.b, dveVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        o9d o9dVar = (o9d) this.c;
        o9dVar.c.a(f);
        o9dVar.d.a(f);
        o9dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(b6d.b(r11, r6)) == false) goto L58;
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
    @Override // okb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, kv2 kv2Var) {
        d6d d6dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        qib qibVar = this;
        d38 d38Var = (d38) qibVar.b;
        d38Var.L(i + i2, bArr);
        d38Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            k6d.d(d38Var);
            while (!TextUtils.isEmpty(d38Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = d38Var.b;
                        String n = d38Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        d38Var.N(i5);
                        if (c2 == 0) {
                            bze.b(new ys9(arrayList2), nkbVar, kv2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(d38Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    of6.i("A style block was found after the first cue.");
                                    return;
                                }
                                d38Var.n(StandardCharsets.UTF_8);
                                b6d b6dVar = (b6d) qibVar.c;
                                d38 d38Var2 = b6dVar.a;
                                StringBuilder sb2 = b6dVar.b;
                                sb2.setLength(0);
                                int i6 = d38Var.b;
                                while (!TextUtils.isEmpty(d38Var.n(StandardCharsets.UTF_8))) {
                                }
                                d38Var2.L(d38Var.b, d38Var.a);
                                d38Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    b6d.c(d38Var2);
                                    if (d38Var2.a() >= 5 && "::cue".equals(d38Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = d38Var2.b;
                                        String b = b6d.b(d38Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                d38Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = d38Var2.b;
                                                int i9 = d38Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) d38Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = d38Var2.y((i8 - 1) - d38Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(b6d.b(d38Var2, sb2))) {
                                                c6d c6dVar = new c6d();
                                                c6dVar.a = "";
                                                c6dVar.b = "";
                                                c6dVar.c = Collections.EMPTY_SET;
                                                c6dVar.d = "";
                                                c6dVar.e = str2;
                                                c6dVar.g = z;
                                                c6dVar.i = z;
                                                c6dVar.j = i4;
                                                c6dVar.k = i4;
                                                c6dVar.l = i4;
                                                c6dVar.m = i4;
                                                c6dVar.n = i4;
                                                c6dVar.p = i4;
                                                c6dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = b6d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            c6dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = hic.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        c6dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        c6dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        c6dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        w2f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        c6dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = d38Var2.b;
                                                    str5 = b6d.b(d38Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        d38Var2.N(i11);
                                                        b6d.c(d38Var2);
                                                        String a = b6d.a(d38Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(b6d.b(d38Var2, sb2))) {
                                                            b6d.c(d38Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = d38Var2.b;
                                                                    String b2 = b6d.b(d38Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        d38Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = d38Var2.b;
                                                                String b3 = b6d.b(d38Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        d38Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    c6dVar.f = tn2.a(sb, true);
                                                                    c6dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        c6dVar.h = tn2.a(sb, true);
                                                                        c6dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                c6dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                c6dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            c6dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                c6dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            c6dVar.e = hyd.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    c6dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = b6d.d.matcher(hyd.c(sb));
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
                                                                                            c6dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            c6dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            c6dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            knb.c();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    c6dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    bmd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            c6dVar.l = 1;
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
                                                    arrayList3.add(c6dVar);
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
                                Pattern pattern = i6d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = d38Var.n(charset);
                                if (n2 == null) {
                                    d6dVar = null;
                                } else {
                                    Pattern pattern2 = i6d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        d6dVar = i6d.d(null, matcher3, d38Var, arrayList);
                                    } else {
                                        d6dVar = null;
                                        String n3 = d38Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                d6dVar = i6d.d(n2.trim(), matcher4, d38Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (d6dVar != null) {
                                    arrayList2.add(d6dVar);
                                }
                            }
                            qibVar = this;
                        }
                    }
                }
            }
        } catch (g38 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void F(h1f h1fVar) {
        try {
            l41 l41Var = (l41) this.c;
            tze t = b0f.t();
            t.c((twe) this.b);
            t.b();
            b0f.r((b0f) t.b, h1fVar);
            l41Var.o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // ta4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(float f, int i) {
        boolean z;
        o9d o9dVar = (o9d) this.c;
        boolean z2 = true;
        if ((o9dVar.c() == 0.0f && o9dVar.s == 2) || o9dVar.s == 3) {
            o9dVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = o9dVar.x;
            int i3 = o9dVar.w;
            if (i2 != i3) {
                o9dVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                o9dVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        o9dVar.a();
    }

    public final void H(w1f w1fVar) {
        if (w1fVar == null) {
            return;
        }
        try {
            tze t = b0f.t();
            t.c((twe) this.b);
            t.b();
            b0f.s((b0f) t.b, w1fVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(nse nseVar, twe tweVar) {
        if (nseVar == null) {
            return;
        }
        try {
            tze t = b0f.t();
            t.c(tweVar);
            t.b();
            b0f.n((b0f) t.b, nseVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(nte nteVar, twe tweVar) {
        try {
            tze t = b0f.t();
            t.c(tweVar);
            t.b();
            b0f.o((b0f) t.b, nteVar);
            ((l41) this.c).o((b0f) t.a());
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // okb
    public final int K() {
        return 1;
    }

    @Override // cq3
    public final void a(String str, String str2) {
        wtc wtcVar = (wtc) this.c;
        dq3 dq3Var = (dq3) this.b;
        if (!wtcVar.K) {
            if (dq3Var == wtcVar.f) {
                wtcVar.a(str, str2);
                return;
            }
            return;
        }
        if (dq3Var == wtcVar.V) {
            wtcVar.V = null;
            if (!str.isEmpty()) {
                wtcVar.v(dq3Var, str);
            }
            wtcVar.g();
            ve4.b("VoiceLive: field: final words in (" + wtcVar.M.size() + " words)");
            wtcVar.p();
            return;
        }
        if (dq3Var != wtcVar.f) {
            return;
        }
        ve4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            wtcVar.v(dq3Var, str);
        }
        wtcVar.f = null;
        if (n9f.a == wtcVar) {
            n9f.a = null;
        }
        wtcVar.d = null;
        wtcVar.e = null;
        wtcVar.g();
        wtcVar.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 11:
                ied iedVar = new ied((jd4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                zdd zddVar = (zdd) ((wed) obj).k();
                ro roVar = (ro) this.c;
                Parcel c = zddVar.c();
                ndd.c(c, iedVar);
                ndd.b(c, roVar);
                zddVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                lqd lqdVar = (lqd) this.b;
                String str = (String) this.c;
                tsf tsfVar = (tsf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                v2f.j("Not connected to device", lqdVar.G == 2);
                iid iidVar = (iid) tsfVar.k();
                Parcel R = iidVar.R();
                R.writeString(str);
                iidVar.W(R, 5);
                synchronized (lqdVar.t) {
                    if (lqdVar.q != null) {
                        taskCompletionSource.setException(rxd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        lqdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // w3a
    public final void b(d38 d38Var) {
        hcc hccVar = (hcc) this.c;
        SparseArray sparseArray = hccVar.h;
        ze1 ze1Var = (ze1) this.b;
        if (d38Var.A() != 0 || (d38Var.A() & 128) == 0) {
            return;
        }
        d38Var.O(6);
        int a = d38Var.a() / 4;
        for (int i = 0; i < a; i++) {
            d38Var.k(0, 4, ze1Var.b);
            ze1Var.l(0);
            int f = ze1Var.f(16);
            ze1Var.n(3);
            if (f == 0) {
                ze1Var.n(13);
            } else {
                int f2 = ze1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new x3a(new b8c(hccVar, f2)));
                    hccVar.n++;
                }
            }
        }
        if (hccVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // rkd
    public final void b0(String str, long j, int i, ckd ckdVar, long j2, long j3) {
        ((kkd) this.c).g = null;
        rkd rkdVar = (rkd) this.b;
        if (rkdVar != null) {
            rkdVar.b0(str, j, i, ckdVar, j2, j3);
        }
    }

    @Override // cq3
    public final void d(String[] strArr, float[] fArr, int i) {
        dq3 dq3Var = (dq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (dq3Var == wtcVar.f) {
            String[] j = cp3.j(strArr, fArr, i);
            wtcVar.J = j;
            ztc ztcVar = wtcVar.h;
            if (ztcVar != null) {
                ztcVar.setDetected(j);
            }
            otc otcVar = wtcVar.L;
            if (otcVar != null) {
                otcVar.setDetected(wtcVar.J);
            }
        }
    }

    @Override // cq3
    public final void e(float f) {
        dq3 dq3Var = (dq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (dq3Var == wtcVar.f) {
            wtcVar.e(f);
        }
    }

    @Override // cq3
    public final void f(String str) {
        ((wtc) this.c).o((dq3) this.b, str, -1);
    }

    @Override // igd
    public final void g(Bitmap bitmap) {
        jpb jpbVar = (jpb) this.b;
        jpbVar.c = bitmap;
        lgf lgfVar = (lgf) this.c;
        lgfVar.l = jpbVar;
        lgfVar.b();
    }

    @Override // cq3
    public final void h(int i, String str) {
        ((wtc) this.c).o((dq3) this.b, str, i);
    }

    @Override // cq3
    public final void i(String str) {
        dq3 dq3Var = (dq3) this.b;
        wtc wtcVar = (wtc) this.c;
        if (dq3Var == wtcVar.f) {
            wtcVar.i(str);
        }
    }

    public final void k(pd9 pd9Var, w59 w59Var) {
        bt btVar = (bt) this.b;
        onc oncVar = (onc) btVar.get(pd9Var);
        if (oncVar == null) {
            oncVar = onc.a();
            btVar.put(pd9Var, oncVar);
        }
        oncVar.c = w59Var;
        oncVar.a |= 8;
    }

    public final void l(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wlc(this, ob3Var, (byte) 1));
        }
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((bmb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? dmb.k(str, (Attributes) this.c) : str2;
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
            double[] dArr = dmb.a;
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
        ywc ywcVar = (ywc) this.c;
        return ywcVar.R0 > 0.0f || ywcVar.u0();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        le1 le1Var;
        bod bodVar = (bod) this.b;
        le1 le1Var2 = (le1) this.c;
        i07 i07Var = bodVar.b;
        ji6 ji6Var = bod.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            ji6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ji6Var.a, ji6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
                boolean z3 = !z && le1Var2.y;
                if (i07Var != null || (le1Var = bodVar.c) == null) {
                }
                boolean z4 = le1Var.w;
                boolean z5 = le1Var.s;
                j07 j07Var = new j07();
                if (Build.VERSION.SDK_INT >= 30) {
                    j07Var.b = z3;
                    j07Var.d = z4;
                    j07Var.c = z5;
                }
                i07.i(new k07(j07Var));
                Log.i(ji6Var.a, ji6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(bodVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    jpd jpdVar = bodVar.e;
                    v2f.h(jpdVar);
                    hnd hndVar = new hnd(jpdVar);
                    i07.b();
                    i07.c().f = hndVar;
                    rgf.a(tcf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(ji6Var.a, ji6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
        if (z) {
        }
        if (i07Var != null) {
        }
    }

    public final w59 p(pd9 pd9Var, int i) {
        onc oncVar;
        w59 w59Var;
        bt btVar = (bt) this.b;
        int d = btVar.d(pd9Var);
        if (d >= 0 && (oncVar = (onc) btVar.i(d)) != null) {
            int i2 = oncVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                oncVar.a = i3;
                if (i == 4) {
                    w59Var = oncVar.b;
                } else if (i == 8) {
                    w59Var = oncVar.c;
                } else {
                    of6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    btVar.g(d);
                    oncVar.a = 0;
                    oncVar.b = null;
                    oncVar.c = null;
                    onc.d.r0(oncVar);
                }
                return w59Var;
            }
        }
        return null;
    }

    public final void q(pd9 pd9Var) {
        onc oncVar = (onc) ((bt) this.b).get(pd9Var);
        if (oncVar == null) {
            return;
        }
        oncVar.a &= -2;
    }

    public final void r(pd9 pd9Var) {
        bt btVar = (bt) this.b;
        am6 am6Var = (am6) this.c;
        int m = am6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (pd9Var == am6Var.n(m)) {
                Object[] objArr = am6Var.c;
                Object obj = objArr[m];
                Object obj2 = cmd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    am6Var.a = true;
                }
            } else {
                m--;
            }
        }
        onc oncVar = (onc) btVar.get(pd9Var);
        if (oncVar != null) {
            btVar.remove(pd9Var);
            oncVar.a = 0;
            oncVar.b = null;
            oncVar.c = null;
            onc.d.r0(oncVar);
        }
    }

    @Override // okb
    public final /* synthetic */ ekb s(int i, int i2, byte[] bArr) {
        return dn9.c(this, bArr, i2);
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ebb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override // rkd
    public final void t0(String str, long j, long j2, long j3) {
        rkd rkdVar = (rkd) this.b;
        if (rkdVar != null) {
            rkdVar.t0(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ev9 ev9Var = (ev9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : ev9Var.d(bundle).onSuccessTask(oq3.d, phd.a);
    }

    public final void u(imc imcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cac(this, imcVar, (byte) 24));
        }
    }

    public final int v(Context context, n35 n35Var) {
        v2f.h(context);
        v2f.h(n35Var);
        int i = 0;
        if (!n35Var.v()) {
            return 0;
        }
        int i2 = n35Var.i();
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
                i = ((t35) this.c).c(context, i2);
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

    public final void y(nse nseVar) {
        try {
            I(nseVar, (twe) this.b);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void z(nse nseVar, int i, long j) {
        try {
            iwe iweVar = (iwe) ((twe) this.b).g();
            iweVar.b();
            twe.p((twe) iweVar.b, i);
            twe tweVar = (twe) iweVar.a();
            this.b = tweVar;
            if (j != 0) {
                iwe iweVar2 = (iwe) tweVar.g();
                iweVar2.b();
                twe.r((twe) iweVar2.b, j);
                tweVar = (twe) iweVar2.a();
            }
            I(nseVar, tweVar);
        } catch (Throwable th) {
            hsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // okb
    public final void reset() {
    }

    @Override // w3a
    public final void c(syb sybVar, ha4 ha4Var, jcc jccVar) {
    }

    public /* synthetic */ qib(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ qib(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qib(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new jd4(context, jd4.o, new hqb("mlkit:vision"), q35.c);
    }

    public qib(Context context, twe tweVar) {
        this.a = (byte) 17;
        l41 l41Var = new l41((byte) 12);
        try {
            gbc.b(context);
            l41Var.c = gbc.a().c(o61.e).a("PLAY_BILLING_LIBRARY", new q54("proto"), new jhd());
        } catch (Throwable unused) {
            l41Var.b = true;
        }
        this.c = l41Var;
        this.b = tweVar;
    }

    public qib(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new syd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qib(nyd nydVar) {
        this.a = (byte) 22;
        this.c = new x3f();
        this.b = nydVar;
        rdf.O3();
    }

    public qib(t35 t35Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        v2f.h(t35Var);
        this.c = t35Var;
    }

    public qib(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new d38();
                this.c = new b6d();
                break;
            case 8:
            default:
                this.b = new bt(0);
                this.c = new am6();
                break;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
        }
    }

    public qib(Handler handler, xlc xlcVar) {
        this.a = (byte) 3;
        if (xlcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = xlcVar;
    }

    public qib(wtc wtcVar) {
        this.a = (byte) 5;
        this.c = wtcVar;
    }

    public qib(hcc hccVar) {
        this.a = (byte) 2;
        this.c = hccVar;
        this.b = new ze1(4, new byte[4]);
    }

    public /* synthetic */ qib(byte b, boolean z) {
        this.a = b;
    }
}
