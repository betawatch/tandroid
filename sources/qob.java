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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qob implements sc2, vv7, vjb, y94, me9, rjd, u44, OnCompleteListener, otd, jfd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public qob(byte b) {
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
                this.b = new n28();
                this.c = new d5d();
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
    private final void e(Object obj, Object obj2) {
        boolean z;
        vqa vqaVar;
        owd owdVar;
        vqa vqaVar2;
        ga4 ga4Var;
        px pxVar = (px) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        byd bydVar = (byd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        bydVar.getClass();
        eb6 j = pxVar.j();
        cb6 cb6Var = j.b;
        cb6Var.getClass();
        hxe hxeVar = bydVar.B;
        ga4[] ga4VarArr = hxeVar == null ? null : hxeVar.b;
        if (ga4VarArr != null) {
            int length = ga4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    ga4Var = null;
                    break;
                }
                ga4Var = ga4VarArr[r11];
                if ("location_updates_with_callback".equals(ga4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (ga4Var != null && ga4Var.b() >= 1) {
                z = true;
                vqaVar = bydVar.G;
                synchronized (vqaVar) {
                    try {
                        try {
                            owd owdVar2 = (owd) bydVar.G.get(cb6Var);
                            if (owdVar2 == null || z) {
                                owdVar = new owd(pxVar);
                                bydVar.G.put(cb6Var, owdVar);
                            } else {
                                owdVar2.U(j);
                                owdVar = owdVar2;
                                owdVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(cb6Var.a);
                            String str = cb6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                idf idfVar = (idf) bydVar.k();
                                if (owdVar2 == null) {
                                    owdVar2 = null;
                                }
                                mud mudVar = new mud(null, taskCompletionSource);
                                Parcel R = idfVar.R();
                                int i = brd.a;
                                R.writeInt(1);
                                int r = y3f.r(R, 20293);
                                y3f.q(R, 1, 4);
                                R.writeInt(2);
                                y3f.f(R, 2, owdVar2);
                                y3f.f(R, 3, owdVar);
                                y3f.l(R, 6, sb2);
                                y3f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                brd.c(R, mudVar);
                                idfVar.V(R, 88);
                                vqaVar2 = vqaVar;
                            } else {
                                idf idfVar2 = (idf) bydVar.k();
                                int i2 = locationRequest.a;
                                vqaVar2 = vqaVar;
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
                                lxd lxdVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                tyd tydVar = new tyd(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), lxdVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                hvd hvdVar = new hvd(taskCompletionSource, owdVar);
                                int i6 = owd.c;
                                IInterface queryLocalInterface = owdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface thfVar = queryLocalInterface instanceof jlf ? (jlf) queryLocalInterface : new thf(owdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = hvdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface fseVar = queryLocalInterface2 instanceof q2f ? (q2f) queryLocalInterface2 : new fse(hvdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = idfVar2.R();
                                int i7 = brd.a;
                                R2.writeInt(1);
                                int r2 = y3f.r(R2, 20293);
                                y3f.q(R2, 1, 4);
                                R2.writeInt(1);
                                y3f.k(R2, 2, tydVar, 0);
                                y3f.f(R2, 5, thfVar.asBinder());
                                y3f.f(R2, 6, fseVar.asBinder());
                                y3f.l(R2, 8, sb2);
                                y3f.s(R2, r2);
                                idfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = vqaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        vqaVar = bydVar.G;
        synchronized (vqaVar) {
        }
    }

    @Override // sc2
    public final boolean A0(long j) {
        return ((wob) this.c).w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(d5d.b(r11, r6)) == false) goto L58;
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
    @Override // vjb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(byte[] bArr, int i, int i2, ujb ujbVar, ru2 ru2Var) {
        f5d f5dVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        qob qobVar = this;
        n28 n28Var = (n28) qobVar.b;
        n28Var.L(i + i2, bArr);
        n28Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            m5d.d(n28Var);
            while (!TextUtils.isEmpty(n28Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = n28Var.b;
                        String n = n28Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        n28Var.N(i5);
                        if (c2 == 0) {
                            dye.b(new is9(arrayList2), ujbVar, ru2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(n28Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    te6.i("A style block was found after the first cue.");
                                    return;
                                }
                                n28Var.n(StandardCharsets.UTF_8);
                                d5d d5dVar = (d5d) qobVar.c;
                                n28 n28Var2 = d5dVar.a;
                                StringBuilder sb2 = d5dVar.b;
                                sb2.setLength(0);
                                int i6 = n28Var.b;
                                while (!TextUtils.isEmpty(n28Var.n(StandardCharsets.UTF_8))) {
                                }
                                n28Var2.L(n28Var.b, n28Var.a);
                                n28Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    d5d.c(n28Var2);
                                    if (n28Var2.a() >= 5 && "::cue".equals(n28Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = n28Var2.b;
                                        String b = d5d.b(n28Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                n28Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = n28Var2.b;
                                                int i9 = n28Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) n28Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = n28Var2.y((i8 - 1) - n28Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(d5d.b(n28Var2, sb2))) {
                                                e5d e5dVar = new e5d();
                                                e5dVar.a = "";
                                                e5dVar.b = "";
                                                e5dVar.c = Collections.EMPTY_SET;
                                                e5dVar.d = "";
                                                e5dVar.e = str2;
                                                e5dVar.g = z;
                                                e5dVar.i = z;
                                                e5dVar.j = i4;
                                                e5dVar.k = i4;
                                                e5dVar.l = i4;
                                                e5dVar.m = i4;
                                                e5dVar.n = i4;
                                                e5dVar.p = i4;
                                                e5dVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = d5d.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            e5dVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = mhc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        e5dVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        e5dVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        e5dVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        y1f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        e5dVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = n28Var2.b;
                                                    str5 = d5d.b(n28Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        n28Var2.N(i11);
                                                        d5d.c(n28Var2);
                                                        String a = d5d.a(n28Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(d5d.b(n28Var2, sb2))) {
                                                            d5d.c(n28Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = n28Var2.b;
                                                                    String b2 = d5d.b(n28Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        n28Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = n28Var2.b;
                                                                String b3 = d5d.b(n28Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        n28Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    e5dVar.f = fn2.a(sb, true);
                                                                    e5dVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        e5dVar.h = fn2.a(sb, true);
                                                                        e5dVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                e5dVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                e5dVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            e5dVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                e5dVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            e5dVar.e = hxd.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    e5dVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = d5d.d.matcher(hxd.c(sb));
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
                                                                                            e5dVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            e5dVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            e5dVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            rmb.c();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    e5dVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    bld.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            e5dVar.l = 1;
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
                                                    arrayList3.add(e5dVar);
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
                                Pattern pattern = k5d.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = n28Var.n(charset);
                                if (n2 == null) {
                                    f5dVar = null;
                                } else {
                                    Pattern pattern2 = k5d.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        f5dVar = k5d.d(null, matcher3, n28Var, arrayList);
                                    } else {
                                        f5dVar = null;
                                        String n3 = n28Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                f5dVar = k5d.d(n2.trim(), matcher4, n28Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (f5dVar != null) {
                                    arrayList2.add(f5dVar);
                                }
                            }
                            qobVar = this;
                        }
                    }
                }
            }
        } catch (q28 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void C(j0f j0fVar) {
        try {
            z31 z31Var = (z31) this.c;
            vye t = dze.t();
            t.c((vve) this.b);
            t.b();
            dze.r((dze) t.b, j0fVar);
            z31Var.o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // y94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(float f, int i) {
        boolean z;
        p8d p8dVar = (p8d) this.c;
        boolean z2 = true;
        if ((p8dVar.c() == 0.0f && p8dVar.s == 2) || p8dVar.s == 3) {
            p8dVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = p8dVar.x;
            int i3 = p8dVar.w;
            if (i2 != i3) {
                p8dVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                p8dVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        p8dVar.a();
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void I(y0f y0fVar) {
        if (y0fVar == null) {
            return;
        }
        try {
            vye t = dze.t();
            t.c((vve) this.b);
            t.b();
            dze.s((dze) t.b, y0fVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(ore oreVar, vve vveVar) {
        if (oreVar == null) {
            return;
        }
        try {
            vye t = dze.t();
            t.c(vveVar);
            t.b();
            dze.n((dze) t.b, oreVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    @Override // vjb
    public final int L() {
        return 1;
    }

    @Override // sc2
    public final si8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return ((wob) this.c).s;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        return true;
    }

    public final void V(ose oseVar, vve vveVar) {
        try {
            vye t = dze.t();
            t.c(vveVar);
            t.b();
            dze.o((dze) t.b, oseVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // u44
    public final /* bridge */ /* synthetic */ u44 a(Class cls, hv7 hv7Var) {
        ((HashMap) this.b).put(cls, hv7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // me9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 8:
                jdd jddVar = new jdd((nc4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                add addVar = (add) ((xdd) obj).k();
                eo eoVar = (eo) this.c;
                Parcel c = addVar.c();
                ocd.c(c, jddVar);
                ocd.b(c, eoVar);
                addVar.d(c, 1);
                return;
            case 12:
                e(obj, obj2);
                return;
            default:
                lpd lpdVar = (lpd) this.b;
                String str = (String) this.c;
                trf trfVar = (trf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                x1f.j("Not connected to device", lpdVar.G == 2);
                jhd jhdVar = (jhd) trfVar.k();
                Parcel R = jhdVar.R();
                R.writeString(str);
                jhdVar.W(R, 5);
                synchronized (lpdVar.t) {
                    if (lpdVar.q != null) {
                        taskCompletionSource.setException(rwd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        lpdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // sc2
    public final boolean b() {
        return false;
    }

    @Override // jfd
    public final void c(Bitmap bitmap) {
        xhb xhbVar = (xhb) this.b;
        xhbVar.c = bitmap;
        lff lffVar = (lff) this.c;
        lffVar.l = xhbVar;
        lffVar.b();
    }

    @Override // rjd
    public final void c0(String str, long j, int i, djd djdVar, long j2, long j3) {
        ((kjd) this.c).g = null;
        rjd rjdVar = (rjd) this.b;
        if (rjdVar != null) {
            rjdVar.c0(str, j, i, djdVar, j2, j3);
        }
    }

    @Override // sc2
    public final boolean d0() {
        return false;
    }

    public final View f(int i, int i2, int i3, int i4) {
        f22 f22Var = (f22) this.c;
        bmc bmcVar = (bmc) this.b;
        int D = bmcVar.D();
        int N = bmcVar.N();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View X = bmcVar.X(i);
            int t = bmcVar.t(X);
            int a0 = bmcVar.a0(X);
            f22Var.b = D;
            f22Var.c = N;
            f22Var.d = t;
            f22Var.e = a0;
            if (i3 != 0) {
                f22Var.a = i3;
                if (f22Var.a()) {
                    return X;
                }
            }
            if (i4 != 0) {
                f22Var.a = i4;
                if (f22Var.a()) {
                    view = X;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    public final boolean i(View view) {
        f22 f22Var = (f22) this.c;
        bmc bmcVar = (bmc) this.b;
        int D = bmcVar.D();
        int N = bmcVar.N();
        int t = bmcVar.t(view);
        int a0 = bmcVar.a0(view);
        f22Var.b = D;
        f22Var.c = N;
        f22Var.d = t;
        f22Var.e = a0;
        f22Var.a = 24579;
        return f22Var.a();
    }

    public final synchronized void j(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    bld.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    bld.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    public final int k(Context context, s25 s25Var) {
        x1f.h(context);
        x1f.h(s25Var);
        int i = 0;
        if (!s25Var.v()) {
            return 0;
        }
        int i2 = s25Var.i();
        int n = n(i2);
        if (n != -1) {
            return n;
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
                i = ((y25) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    public final int n(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    public final void o(Status status, boolean z) {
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

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        zd1 zd1Var;
        bnd bndVar = (bnd) this.b;
        zd1 zd1Var2 = (zd1) this.c;
        oz6 oz6Var = bndVar.b;
        oh6 oh6Var = bnd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            oh6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(oh6Var.a, oh6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(zd1Var2.y)));
                boolean z3 = !z && zd1Var2.y;
                if (oz6Var != null || (zd1Var = bndVar.c) == null) {
                }
                boolean z4 = zd1Var.w;
                boolean z5 = zd1Var.s;
                pz6 pz6Var = new pz6();
                if (Build.VERSION.SDK_INT >= 30) {
                    pz6Var.b = z3;
                    pz6Var.d = z4;
                    pz6Var.c = z5;
                }
                oz6.i(new qz6(pz6Var));
                Log.i(oh6Var.a, oh6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(bndVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    jod jodVar = bndVar.e;
                    x1f.h(jodVar);
                    hmd hmdVar = new hmd(jodVar);
                    oz6.b();
                    oz6.c().f = hmdVar;
                    rff.a(tbf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(oh6Var.a, oh6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(zd1Var2.y)));
        if (z) {
        }
        if (oz6Var != null) {
        }
    }

    public final void p(ore oreVar) {
        try {
            J(oreVar, (vve) this.b);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sc2
    public final hrb p2() {
        return null;
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        lnc lncVar = (lnc) this.c;
        f8d i = pmc.i(view, f8dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = lncVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            f8d b = pmc.b(lncVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void r(ore oreVar, int i, long j) {
        try {
            kve kveVar = (kve) ((vve) this.b).g();
            kveVar.b();
            vve.p((vve) kveVar.b, i);
            vve vveVar = (vve) kveVar.a();
            this.b = vveVar;
            if (j != 0) {
                kve kveVar2 = (kve) vveVar.g();
                kveVar2.b();
                vve.r((vve) kveVar2.b, j);
                vveVar = (vve) kveVar2.a();
            }
            J(oreVar, vveVar);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // vjb
    public final /* synthetic */ ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
    }

    @Override // sc2
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((wob) this.c).s || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ou9 ou9Var = (ou9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : ou9Var.d(bundle).onSuccessTask(tp3.d, qgd.a);
    }

    @Override // rjd
    public final void u0(String str, long j, long j2, long j3) {
        rjd rjdVar = (rjd) this.b;
        if (rjdVar != null) {
            rjdVar.u0(str, j, j2, j3);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        p8d p8dVar = (p8d) this.c;
        p8dVar.c.a(f);
        p8dVar.d.a(f);
        p8dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void w(ore oreVar, long j, boolean z) {
        try {
            cre creVar = (cre) oreVar.g();
            pxe pxeVar = (pxe) oreVar.o().g();
            pxeVar.b();
            pye.n((pye) pxeVar.b, z);
            creVar.b();
            ore.r((ore) creVar.b, (pye) pxeVar.a());
            ore oreVar2 = (ore) creVar.a();
            vve vveVar = (vve) this.b;
            if (j != 0) {
                kve kveVar = (kve) vveVar.g();
                kveVar.b();
                vve.r((vve) kveVar.b, j);
                vveVar = (vve) kveVar.a();
            }
            J(oreVar2, vveVar);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void x(ore oreVar, int i, long j, boolean z) {
        try {
            kve kveVar = (kve) ((vve) this.b).g();
            kveVar.b();
            vve.p((vve) kveVar.b, i);
            this.b = (vve) kveVar.a();
            cre creVar = (cre) oreVar.g();
            pxe pxeVar = (pxe) oreVar.o().g();
            pxeVar.b();
            pye.n((pye) pxeVar.b, z);
            creVar.b();
            ore.r((ore) creVar.b, (pye) pxeVar.a());
            ore oreVar2 = (ore) creVar.a();
            vve vveVar = (vve) this.b;
            if (j != 0) {
                kve kveVar2 = (kve) vveVar.g();
                kveVar2.b();
                vve.r((vve) kveVar2.b, j);
                vveVar = (vve) kveVar2.a();
            }
            J(oreVar2, vveVar);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    public final void y(fue fueVar) {
        try {
            vye t = dze.t();
            t.c((vve) this.b);
            t.b();
            dze.p((dze) t.b, fueVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // vjb
    public final void reset() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(z77 z77Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    public /* synthetic */ qob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ qob(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qob(Context context, vve vveVar) {
        this.a = (byte) 15;
        z31 z31Var = new z31((byte) 12);
        try {
            nac.b(context);
            z31Var.c = nac.a().c(c61.e).a("PLAY_BILLING_LIBRARY", new v44("proto"), new kgd());
        } catch (Throwable unused) {
            z31Var.b = true;
        }
        this.c = z31Var;
        this.b = vveVar;
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    public qob(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new sxd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qob(nxd nxdVar) {
        this.a = (byte) 20;
        this.c = new z2f();
        this.b = nxdVar;
        rcf.O3();
    }

    public qob(y25 y25Var) {
        this.a = (byte) 7;
        this.b = new SparseIntArray();
        x1f.h(y25Var);
        this.c = y25Var;
    }

    public /* synthetic */ qob(byte b, boolean z) {
        this.a = b;
    }

    public qob(bmc bmcVar) {
        this.a = (byte) 1;
        this.b = bmcVar;
        f22 f22Var = new f22();
        f22Var.a = 0;
        this.c = f22Var;
    }

    public qob(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new AtomicLong(-1L);
                this.b = new nc4(context, nc4.o, new opb("mlkit:vision"), v25.c);
                break;
            default:
                this.b = context;
                break;
        }
    }

    public qob(lnc lncVar) {
        this.a = (byte) 2;
        this.c = lncVar;
        this.b = new Rect();
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
