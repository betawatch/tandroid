// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaExtractor;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k49 implements p59, m12, w19, v19, ib9, nab, ac2, c09, j7b, lx7, uhb, ka4, fe9, xmg, v44 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public k49(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new h48();
                this.c = new p8g();
                break;
            case 23:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 26:
                break;
            case 28:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.c = new HashMap();
                break;
        }
    }

    public static k49 L(char c) {
        return new k49(new uv9(new zk1(c, (byte) 0), (byte) 16));
    }

    @Override // ac2
    public final boolean B0(long j) {
        return ((sqe) this.c).s;
    }

    @Override // xmg
    public final void C(String str, long j, int i, shf shfVar, long j2, long j3) {
        ((qmg) this.c).g = null;
        xmg xmgVar = (xmg) this.b;
        if (xmgVar != null) {
            xmgVar.C(str, j, i, shfVar, j2, j3);
        }
    }

    public final int C0(Context context, w45 w45Var) {
        z6i.h(context);
        z6i.h(w45Var);
        int i = 0;
        if (!w45Var.v()) {
            return 0;
        }
        int i2 = w45Var.i();
        int D0 = D0(i2);
        if (D0 != -1) {
            return D0;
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
                i = ((b55) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int D0(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final boolean E(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            ed9 ed9Var = (ed9) ((HashMap) this.c).get(l);
            z = (ed9Var == null || ed9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    @Override // xmg
    public final void F(String str, long j, long j2, long j3) {
        xmg xmgVar = (xmg) this.b;
        if (xmgVar != null) {
            xmgVar.F(str, j, j2, j3);
        }
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // ka4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(float f, int i) {
        boolean z;
        ybg ybgVar = (ybg) this.c;
        boolean z2 = true;
        if ((ybgVar.c() == 0.0f && ybgVar.s == 2) || ybgVar.s == 3) {
            ybgVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = ybgVar.x;
            int i3 = ybgVar.w;
            if (i2 != i3) {
                ybgVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                ybgVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        ybgVar.a();
    }

    @Override // m12
    public final boolean G1() {
        return false;
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    public final void H0(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new pp(status));
            }
        }
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    public final boolean I(View view) {
        o12 o12Var = (o12) this.c;
        rpf rpfVar = (rpf) this.b;
        int a0 = rpfVar.a0();
        int D0 = rpfVar.D0();
        int H = rpfVar.H(view);
        int Z0 = rpfVar.Z0(view);
        o12Var.b = a0;
        o12Var.c = D0;
        o12Var.d = H;
        o12Var.e = Z0;
        o12Var.a = 24579;
        return o12Var.a();
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return ((sqe) this.c).r;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(p8g.b(r11, r6)) == false) goto L58;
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
    @Override // uhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        r8g r8gVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        k49 k49Var = this;
        h48 h48Var = (h48) k49Var.b;
        h48Var.L(i + i2, bArr);
        h48Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            y8g.d(h48Var);
            while (!TextUtils.isEmpty(h48Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = h48Var.b;
                        String n = h48Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        h48Var.N(i5);
                        if (c2 == 0) {
                            m2i.b(new qqf(arrayList2), thbVar, zt2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(h48Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    qf6.j("A style block was found after the first cue.");
                                    return;
                                }
                                h48Var.n(StandardCharsets.UTF_8);
                                p8g p8gVar = (p8g) k49Var.c;
                                h48 h48Var2 = p8gVar.a;
                                StringBuilder sb2 = p8gVar.b;
                                sb2.setLength(0);
                                int i6 = h48Var.b;
                                while (!TextUtils.isEmpty(h48Var.n(StandardCharsets.UTF_8))) {
                                }
                                h48Var2.L(h48Var.b, h48Var.a);
                                h48Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    p8g.c(h48Var2);
                                    if (h48Var2.a() >= 5 && "::cue".equals(h48Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = h48Var2.b;
                                        String b = p8g.b(h48Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                h48Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = h48Var2.b;
                                                int i9 = h48Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) h48Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = h48Var2.y((i8 - 1) - h48Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(p8g.b(h48Var2, sb2))) {
                                                q8g q8gVar = new q8g();
                                                q8gVar.a = "";
                                                q8gVar.b = "";
                                                q8gVar.c = Collections.EMPTY_SET;
                                                q8gVar.d = "";
                                                q8gVar.e = str2;
                                                q8gVar.g = z;
                                                q8gVar.i = z;
                                                q8gVar.j = i4;
                                                q8gVar.k = i4;
                                                q8gVar.l = i4;
                                                q8gVar.m = i4;
                                                q8gVar.n = i4;
                                                q8gVar.p = i4;
                                                q8gVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = p8g.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            q8gVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = pjf.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        q8gVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        q8gVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        q8gVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        a7i.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        q8gVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = h48Var2.b;
                                                    str5 = p8g.b(h48Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        h48Var2.N(i11);
                                                        p8g.c(h48Var2);
                                                        String a = p8g.a(h48Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(p8g.b(h48Var2, sb2))) {
                                                            p8g.c(h48Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = h48Var2.b;
                                                                    String b2 = p8g.b(h48Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        h48Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = h48Var2.b;
                                                                String b3 = p8g.b(h48Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        h48Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    q8gVar.f = km2.a(sb, true);
                                                                    q8gVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        q8gVar.h = km2.a(sb, true);
                                                                        q8gVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                q8gVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                q8gVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            q8gVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                q8gVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            q8gVar.e = r1h.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    q8gVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = p8g.d.matcher(r1h.c(sb));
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
                                                                                            q8gVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            q8gVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            q8gVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            une.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    q8gVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    log.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            q8gVar.l = 1;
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
                                                    arrayList3.add(q8gVar);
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
                                Pattern pattern = w8g.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = h48Var.n(charset);
                                if (n2 == null) {
                                    r8gVar = null;
                                } else {
                                    Pattern pattern2 = w8g.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        r8gVar = w8g.d(null, matcher3, h48Var, arrayList);
                                    } else {
                                        r8gVar = null;
                                        String n3 = h48Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                r8gVar = w8g.d(n2.trim(), matcher4, h48Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (r8gVar != null) {
                                    arrayList2.add(r8gVar);
                                }
                            }
                            k49Var = this;
                        }
                    }
                }
            }
        } catch (k48 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ybg ybgVar = (ybg) this.c;
        ybgVar.c.a(f);
        ybgVar.d.a(f);
        ybgVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    public final void T(int i) {
        y01[] y01VarArr = (y01[]) this.b;
        y01 y01Var = y01VarArr[i];
        Integer num = (Integer) y01Var.e;
        if (num != null) {
            int i2 = i << 1;
            p(y01VarArr[i2], num.intValue());
            p(y01VarArr[i2 + 1], ((Integer) y01Var.e).intValue());
            y01Var.e = null;
        }
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        erf erfVar = (erf) this.c;
        qbg i = fqf.i(view, qbgVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = erfVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            qbg b = fqf.b(erfVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    @Override // v44
    public final /* bridge */ /* synthetic */ v44 a(Class cls, lw7 lw7Var) {
        ((HashMap) this.b).put(cls, lw7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    public final long a0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return h0(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    @Override // fe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj, Object obj2) {
        boolean z;
        zoa zoaVar;
        tzg tzgVar;
        zoa zoaVar2;
        sa4 sa4Var;
        switch (this.a) {
            case 25:
                ugg uggVar = new ugg((fd4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                lgg lggVar = (lgg) ((ihg) obj).k();
                tp tpVar = (tp) this.c;
                Parcel c = lggVar.c();
                yfg.c(c, uggVar);
                yfg.b(c, tpVar);
                lggVar.d(c, 1);
                return;
            default:
                yy yyVar = (yy) this.b;
                LocationRequest locationRequest = (LocationRequest) this.c;
                e1h e1hVar = (e1h) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                e1hVar.getClass();
                lb6 k = yyVar.k();
                jb6 jb6Var = k.b;
                jb6Var.getClass();
                g0i g0iVar = e1hVar.B;
                sa4[] sa4VarArr = g0iVar == null ? null : g0iVar.b;
                if (sa4VarArr != null) {
                    int length = sa4VarArr.length;
                    ?? r11 = 0;
                    while (true) {
                        if (r11 < length) {
                            sa4Var = sa4VarArr[r11];
                            if (!"location_updates_with_callback".equals(sa4Var.a)) {
                                r11++;
                            }
                        } else {
                            sa4Var = null;
                        }
                    }
                    if (sa4Var != null && sa4Var.b() >= 1) {
                        z = true;
                        zoaVar = e1hVar.G;
                        synchronized (zoaVar) {
                            try {
                                try {
                                    tzg tzgVar2 = (tzg) e1hVar.G.get(jb6Var);
                                    if (tzgVar2 == null || z) {
                                        tzgVar = new tzg(yyVar);
                                        e1hVar.G.put(jb6Var, tzgVar);
                                    } else {
                                        tzgVar2.U(k);
                                        tzgVar = tzgVar2;
                                        tzgVar2 = null;
                                    }
                                    int identityHashCode = System.identityHashCode(jb6Var.a);
                                    String str = jb6Var.b;
                                    StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                                    sb.append(str);
                                    sb.append("@");
                                    sb.append(identityHashCode);
                                    String sb2 = sb.toString();
                                    if (z) {
                                        hgi hgiVar = (hgi) e1hVar.k();
                                        if (tzgVar2 == null) {
                                            tzgVar2 = null;
                                        }
                                        pxg pxgVar = new pxg(null, taskCompletionSource);
                                        Parcel R = hgiVar.R();
                                        int i = gug.a;
                                        R.writeInt(1);
                                        int r = o8i.r(R, 20293);
                                        o8i.q(R, 1, 4);
                                        R.writeInt(2);
                                        o8i.f(R, 2, tzgVar2);
                                        o8i.f(R, 3, tzgVar);
                                        o8i.l(R, 6, sb2);
                                        o8i.s(R, r);
                                        R.writeInt(1);
                                        locationRequest.writeToParcel(R, 0);
                                        gug.c(R, pxgVar);
                                        hgiVar.V(R, 88);
                                        zoaVar2 = zoaVar;
                                    } else {
                                        hgi hgiVar2 = (hgi) e1hVar.k();
                                        int i2 = locationRequest.a;
                                        zoaVar2 = zoaVar;
                                        long j = locationRequest.b;
                                        long j2 = locationRequest.c;
                                        long j3 = locationRequest.d;
                                        long j4 = locationRequest.e;
                                        int i3 = locationRequest.f;
                                        float f = locationRequest.h;
                                        boolean z2 = locationRequest.n;
                                        long j5 = locationRequest.r;
                                        int i4 = locationRequest.s;
                                        int i5 = locationRequest.w;
                                        String str2 = locationRequest.x;
                                        boolean z3 = locationRequest.y;
                                        WorkSource workSource = locationRequest.H;
                                        o0h o0hVar = locationRequest.I;
                                        String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                        if (j2 == -1) {
                                            j2 = j;
                                        } else if (i2 != 105) {
                                            j2 = Math.min(j2, j);
                                        }
                                        w1h w1hVar = new w1h(new LocationRequest(i2, j, j2, Math.max(j3, j), Long.MAX_VALUE, j4, i3, f, z2, j5 == -1 ? j : j5, i4, i5, str3, z3, new WorkSource(workSource), o0hVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                        kyg kygVar = new kyg(taskCompletionSource, tzgVar);
                                        int i6 = tzg.c;
                                        IInterface queryLocalInterface = tzgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                        IInterface rkiVar = queryLocalInterface instanceof goi ? (goi) queryLocalInterface : new rki(tzgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                        IInterface queryLocalInterface2 = kygVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                        IInterface fvhVar = queryLocalInterface2 instanceof p5i ? (p5i) queryLocalInterface2 : new fvh(kygVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                        Parcel R2 = hgiVar2.R();
                                        int i7 = gug.a;
                                        R2.writeInt(1);
                                        int r2 = o8i.r(R2, 20293);
                                        o8i.q(R2, 1, 4);
                                        R2.writeInt(1);
                                        o8i.k(R2, 2, w1hVar, 0);
                                        o8i.f(R2, 5, rkiVar.asBinder());
                                        o8i.f(R2, 6, fvhVar.asBinder());
                                        o8i.l(R2, 8, sb2);
                                        o8i.s(R2, r2);
                                        hgiVar2.V(R2, 59);
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    r11 = zoaVar;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                z = false;
                zoaVar = e1hVar.G;
                synchronized (zoaVar) {
                }
                break;
        }
    }

    @Override // p59
    public final void b(o59 o59Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            o59Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            o59Var.close();
        }
    }

    @Override // ac2
    public final boolean b0() {
        return false;
    }

    @Override // uhb
    public final int b1() {
        return 1;
    }

    @Override // ac2
    public final boolean c() {
        return false;
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021d  */
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        vja vjaVar = (vja) this.b;
        tla tlaVar = (tla) this.c;
        nka nkaVar = tlaVar.Q;
        int i3 = 0;
        if (tlaVar.t0() || vjaVar.h.getAdapter() == tlaVar.L) {
            return false;
        }
        if (!tlaVar.r1 || vjaVar.y == 11) {
            int i4 = vjaVar.y;
            if (i4 == 7 && (view2 instanceof whf)) {
                if (nkaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= nkaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) nkaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= nkaVar.d.participants.participants.size()) {
                    return false;
                }
                ksb ksbVar = nkaVar.d.participants.participants.get(i2);
                rb9 rb9Var = (rb9) view2.getParent();
                while (true) {
                    if (i3 >= rb9Var.getChildCount()) {
                        break;
                    }
                    View childAt = rb9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return tlaVar.V0(ksbVar, true, view2);
            }
            if (i4 == 1 && (view2 instanceof qia)) {
                return tlaVar.U0(((qia) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof tia)) {
                return tlaVar.U0(((tia) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof mia)) {
                return tlaVar.U0(((mia) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof dx2)) {
                return tlaVar.U0((z77) ((dx2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (tla.n0(i4) && tlaVar.p())) && (view2 instanceof wla)) {
                z77 messageObject = ((wla) view2).getMessageObject();
                if (messageObject != null) {
                    return tlaVar.U0(messageObject, view2, vjaVar.y, true);
                }
                return false;
            }
            int i5 = vjaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                tlaVar.K.E(view2);
                return true;
            }
            mka mkaVar = tlaVar.J;
            ArrayList arrayList = mkaVar.d;
            tla tlaVar2 = mkaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof iqb;
                if (z2) {
                    bundle.putLong("chat_id", ((iqb) tLObject).id);
                } else if (tLObject instanceof s8d) {
                    bundle.putLong("user_id", ((s8d) tLObject).id);
                }
                wu1 wu1Var = new wu1(bundle);
                e eVar = tlaVar2.k1;
                wue wueVar = tlaVar2.u1;
                if (eVar instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) eVar;
                    if (profileActivity.X != null) {
                        int measuredWidth = (int) (profileActivity.fragmentView.getMeasuredWidth() / 6.0f);
                        z = true;
                        int measuredHeight = (int) (profileActivity.fragmentView.getMeasuredHeight() / 6.0f);
                        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.scale(0.16666667f, 0.16666667f);
                        profileActivity.fragmentView.draw(canvas);
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ws7.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, wueVar, tlaVar2.getContext());
                        bwe.h(ave.A8, wueVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof s8d)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(wu1Var);
                            return z;
                        }
                        c8 c8Var = new c8(tlaVar2.getContext(), false, false);
                        c8Var.k(rf6.M0(2131747343, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(ws7.p2);
                        c8Var.setOnClickListener(new nea(mkaVar, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(tlaVar2.getContext(), false, false);
                        c8Var2.k(rf6.M0(2131746193, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(ws7.p2);
                        c8Var2.setOnClickListener(new ag((Object) mkaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(wu1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, wueVar, tlaVar2.getContext());
                bwe.h(ave.A8, wueVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            yja yjaVar = vjaVar.h;
            fb9 fb9Var = yjaVar.X0;
            if (fb9Var != null) {
                fb9Var.f(i, view2);
                return true;
            }
            gb9 gb9Var = yjaVar.Y0;
            if (gb9Var != null) {
                gb9Var.e(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    public final void f(int i, int i2, int i3) {
        y01[] y01VarArr = (y01[]) this.b;
        y01 y01Var = new y01();
        y01Var.e = null;
        y01VarArr[i] = y01Var;
        y01Var.c = i2;
        y01Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            y01Var.a = j;
            y01Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        y01 y01Var2 = y01VarArr[i];
        y01 y01Var3 = y01VarArr[i4];
        y01Var3.getClass();
        y01 y01Var4 = y01VarArr[i6];
        y01Var4.getClass();
        y01Var2.getClass();
        y01Var2.a = Math.max(y01Var3.a, y01Var4.a);
        y01VarArr[i].b = Math.min(y01VarArr[i4].b, y01VarArr[i6].b);
    }

    @Override // ib9
    public final void g() {
        e eVar = ((tla) this.c).k1;
        if (eVar != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // uhb
    public final /* synthetic */ khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // w19
    public final Object get() {
        switch (this.a) {
            case 5:
                uxf uxfVar = new uxf();
                shf shfVar = new shf();
                Object obj = ((j23) this.b).get();
                w19 w19Var = (w19) this.c;
                return new cw9(uxfVar, shfVar, pb0.f, (iy9) obj, w19Var);
            default:
                return new rea((qfa) ((v19) this.b).get(), (qfa) ((v19) this.c).get());
        }
    }

    @Override // ib9
    public final void h(float f) {
        e eVar = ((tla) this.c).k1;
        if (eVar != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }

    public final long h0(int i, int i2, int i3) {
        y01 y01Var = ((y01[]) this.b)[i];
        if (((Integer) y01Var.e) != null) {
            int i4 = y01Var.c;
            int i5 = y01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = y01Var.c;
        int i7 = y01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return y01Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        T(i);
        int i8 = i << 1;
        return Math.max(h0(i8, i2, i3), h0(i8 + 1, i2, i3));
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // nab
    public final boolean j() {
        return true;
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // c09
    public final void k() {
        o6f o6fVar = (o6f) ((qf1) this.c).b;
        fyb fybVar = (fyb) this.b;
        o6fVar.e0(fybVar.id);
        pm.i3(new mwe((Object) this, (Object) fybVar, (byte) 10), 300L);
    }

    @Override // j7b
    public final void l() {
        q6c q6cVar = (q6c) this.b;
        edf edfVar = (edf) this.c;
        vb9 adapter = edfVar.n.getAdapter();
        ddf ddfVar = edfVar.s;
        int i = 0;
        if (adapter == ddfVar) {
            while (i < ddfVar.e.size()) {
                szc szcVar = (szc) ddfVar.e.get(i);
                if (szcVar.set.id == q6cVar.id) {
                    ddfVar.F(szcVar, null);
                    return;
                }
                i++;
            }
            return;
        }
        p7b p7bVar = edfVar.w;
        ArrayList arrayList = p7bVar.I;
        while (i < arrayList.size()) {
            szc szcVar2 = (szc) arrayList.get(i);
            if (szcVar2.set.id == q6cVar.id) {
                p7bVar.F(szcVar2, null);
                return;
            }
            i++;
        }
    }

    public final long l0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return o0(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        zk9 zk9Var = (zk9) this.c;
        s12 s12Var = (s12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            om9 om9Var = zk9Var.T;
            hm0 hm0Var = om9Var.m4;
            om9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ds6) {
                    om9 om9Var2 = zk9Var.T;
                    if (hm0Var != null) {
                        om9Var2.Y1(hm0Var, (ds6) obj);
                    } else {
                        om9Var2.j2((ds6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        zk9Var.T.m4 = null;
        s12Var.V(true);
    }

    @Override // nab
    public final String n() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    public final long o0(int i, int i2, int i3) {
        y01 y01Var = ((y01[]) this.b)[i];
        if (((Integer) y01Var.e) != null) {
            int i4 = y01Var.c;
            int i5 = y01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = y01Var.c;
        int i7 = y01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return y01Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        T(i);
        int i8 = i << 1;
        return Math.min(o0(i8, i2, i3), o0(i8 + 1, i2, i3));
    }

    public final void p(y01 y01Var, int i) {
        y01Var.e = Integer.valueOf(i);
        int i2 = y01Var.c;
        long j = i;
        y01Var.a = j;
        y01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final List p0(CharSequence charSequence) {
        charSequence.getClass();
        lsa lsaVar = new lsa(this, charSequence, (zk1) ((uv9) this.c).b);
        ArrayList arrayList = new ArrayList();
        while (lsaVar.hasNext()) {
            arrayList.add((String) lsaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    public final sy r(tw3 tw3Var, Looper looper, ry ryVar, qy qyVar) {
        if (tw3.d(tw3Var.a)) {
            return new wba((yba) this.c, tw3Var.d);
        }
        va3 va3Var = (va3) this.b;
        ww6 ww6Var = tw3Var.a;
        Context context = va3Var.a;
        String a = qdi.a(context, ww6Var);
        if (a != null && rj7.k(a)) {
            sw6 sw6Var = ww6Var.b;
            sw6Var.getClass();
            if (sw6Var.h != -9223372036854775807L) {
                nw3 nw3Var = va3Var.e;
                if (nw3Var == null) {
                    nw3Var = new nw3((Object) context, (Object) va3Var.c, (byte) 12);
                    va3Var.e = nw3Var;
                }
                return new pp5((Context) nw3Var.b, tw3Var, ryVar, (v73) nw3Var.c, qyVar.b);
            }
        }
        q74 q74Var = va3Var.f;
        if (q74Var == null) {
            q74Var = new q74(context, va3Var.b, va3Var.d);
            va3Var.f = q74Var;
        }
        Context context2 = q74Var.a;
        tw3Var.getClass();
        fc3 fc3Var = new fc3();
        synchronized (fc3Var) {
        }
        fc3Var.b();
        kd3 kd3Var = new kd3(context2, fc3Var);
        kd3Var.d = true;
        wk0 wk0Var = q74Var.b;
        int i = qyVar.a;
        ge3 ge3Var = q74Var.c;
        LogSessionId logSessionId = q74Var.d;
        fd3 fd3Var = (fd3) q74Var.e.get();
        pa0 pa0Var = new pa0();
        pa0Var.c = context2;
        pa0Var.d = tw3Var;
        f17 f17Var = new f17((Object) wk0Var, (byte) 17);
        pa0Var.e = f17Var;
        pa0Var.g = kd3Var;
        le3 le3Var = ge3Var.a;
        qe3 qe3Var = new qe3(context2);
        qe3Var.m(le3Var);
        o74 o74Var = new o74(context2, new s74(tw3Var, f17Var, i, ryVar, logSessionId));
        a7i.q(!o74Var.A);
        o74Var.d = new id3(kd3Var, (byte) 2);
        o74Var.d(qe3Var);
        o74Var.c(fd3Var);
        a7i.q(!o74Var.A);
        looper.getClass();
        o74Var.i = looper;
        a7i.q(!o74Var.A);
        o74Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
        a7i.q(!o74Var.A);
        o74Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
        a7i.q(!o74Var.A);
        o74Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
        a7i.q(!o74Var.A);
        o74Var.z = false;
        o74Var.b();
        e84 a2 = o74Var.a();
        pa0Var.f = a2;
        a2.m.a(new r74(pa0Var, ryVar, (byte) 0));
        pa0Var.a = (byte) 0;
        pa0Var.b = -9223372036854775807L;
        return pa0Var;
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    public final cn t0(s8d s8dVar, iqb iqbVar, int i, boolean z) {
        cn cnVar = (cn) this.b;
        if (iqbVar != null) {
            if (iqbVar.verified) {
                in2 in2Var = (in2) this.c;
                if (in2Var == null) {
                    in2Var = new in2(ave.c1, ave.g1);
                }
                this.c = in2Var;
                cnVar.g(in2Var, z);
                cnVar.k(null);
                return cnVar;
            }
            if (nth.f(iqbVar.emoji_status) != 0) {
                cnVar.j(nth.f(iqbVar.emoji_status), z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
        }
        if (s8dVar != null) {
            if (s8dVar.verified) {
                in2 in2Var2 = (in2) this.c;
                if (in2Var2 == null) {
                    in2Var2 = new in2(ave.c1, ave.g1);
                }
                this.c = in2Var2;
                cnVar.g(in2Var2, z);
                cnVar.k(null);
                return cnVar;
            }
            if (nth.f(s8dVar.emoji_status) != 0) {
                cnVar.j(nth.f(s8dVar.emoji_status), z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
            if (s8dVar.premium) {
                cnVar.g(kq8.d().e, z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
        }
        cnVar.g(null, z);
        cnVar.k(null);
        return cnVar;
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((sqe) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    public final View v(int i, int i2, int i3, int i4) {
        o12 o12Var = (o12) this.c;
        rpf rpfVar = (rpf) this.b;
        int a0 = rpfVar.a0();
        int D0 = rpfVar.D0();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View U0 = rpfVar.U0(i);
            int H = rpfVar.H(U0);
            int Z0 = rpfVar.Z0(U0);
            o12Var.b = a0;
            o12Var.c = D0;
            o12Var.d = H;
            o12Var.e = Z0;
            if (i3 != 0) {
                o12Var.a = i3;
                if (o12Var.a()) {
                    return U0;
                }
            }
            if (i4 != 0) {
                o12Var.a = i4;
                if (o12Var.a()) {
                    view = U0;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // m12
    public final void x(o1 o1Var) {
        ws7.f(((zk9) this.c).getCurrentAccount()).d(o1Var);
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    public final String y(String str) {
        String str2 = (String) this.b;
        Resources resources = (Resources) this.c;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final cn y0(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof s8d ? t0((s8d) tLObject, null, i, z) : tLObject instanceof iqb ? t0(null, (iqb) tLObject, i, z) : t0(null, null, i, z);
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // nab
    public final Closeable z(MediaExtractor mediaExtractor) {
        oab oabVar = new oab(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(oabVar);
        return oabVar;
    }

    public final synchronized void z0(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    log.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    log.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // m12
    public final void A0() {
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // m12
    public final void n0() {
    }

    @Override // uhb
    public final void reset() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // c09
    public final void d(iv7 iv7Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    public /* synthetic */ k49(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public k49(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.b = context;
                break;
            default:
                z6i.h(context);
                Resources resources = context.getResources();
                this.c = resources;
                this.b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
        }
    }

    public k49(b55 b55Var) {
        this.a = (byte) 24;
        this.b = new SparseIntArray();
        z6i.h(b55Var);
        this.c = b55Var;
    }

    public k49(long[] jArr) {
        this.a = (byte) 6;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new y01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k49(FrameLayout frameLayout) {
        this(18, frameLayout);
        this.a = (byte) 11;
    }

    public k49(int i, View view) {
        this.a = (byte) 11;
        this.b = new cn(pm.M(i), view);
    }

    public k49(ExecutorService executorService) {
        this.a = (byte) 3;
        this.c = new cu(0);
        this.b = executorService;
    }

    public /* synthetic */ k49(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public k49(uv9 uv9Var) {
        this.a = (byte) 10;
        wk1 wk1Var = wk1.f;
        this.c = uv9Var;
        this.b = wk1Var;
    }

    public k49(rpf rpfVar) {
        this.a = (byte) 17;
        this.b = rpfVar;
        o12 o12Var = new o12();
        o12Var.a = 0;
        this.c = o12Var;
    }

    public k49(erf erfVar) {
        this.a = (byte) 18;
        this.c = erfVar;
        this.b = new Rect();
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
