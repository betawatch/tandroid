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
import android.os.Bundle;
import android.os.Looper;
import android.os.PowerManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u38 implements lze, ed2, fk0, c29, my8, z02, ny8, r79, g5b, gb2, tw8, g2b, vu7, mcb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public u38(long[] jArr) {
        this.a = (byte) 14;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new t01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            e(1, 0, jArr.length);
        }
    }

    public static u38 O(char c) {
        return new u38(new mr9(new sk1(c, (byte) 0), (byte) 16));
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // g5b
    public final String B() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // gb2
    public final boolean B2(long j) {
        return ((xqe) this.c).r;
    }

    public final View C(int i, int i2, int i3, int i4) {
        b12 b12Var = (b12) this.c;
        qpf qpfVar = (qpf) this.b;
        int N = qpfVar.N();
        int t0 = qpfVar.t0();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View G1 = qpfVar.G1(i);
            int B = qpfVar.B(G1);
            int L1 = qpfVar.L1(G1);
            b12Var.b = N;
            b12Var.c = t0;
            b12Var.d = B;
            b12Var.e = L1;
            if (i3 != 0) {
                b12Var.a = i3;
                if (b12Var.b()) {
                    return G1;
                }
            }
            if (i4 != 0) {
                b12Var.a = i4;
                if (b12Var.b()) {
                    view = G1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // gb2
    public final String D(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((xqe) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // g5b
    public final Closeable E(MediaExtractor mediaExtractor) {
        h5b h5bVar = new h5b(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(h5bVar);
        return h5bVar;
    }

    public final File F() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((xi4) this.c).d() + ".json";
                    xi4 xi4Var = (xi4) this.c;
                    xi4Var.a();
                    File file = new File(xi4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    xi4 xi4Var2 = (xi4) this.c;
                    xi4Var2.a();
                    File file2 = new File(xi4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final String G(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final boolean H(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            l99 l99Var = (l99) ((HashMap) this.c).get(l);
            z = (l99Var == null || l99Var.isEmpty()) ? false : true;
        }
        return z;
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        jq7.f(((ch9) this.c).getCurrentAccount()).d(o1Var);
    }

    public final void K(ec0 ec0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ec0Var.a);
            jSONObject.put("Status", qm8.F(ec0Var.b));
            jSONObject.put("AuthToken", ec0Var.c);
            jSONObject.put("RefreshToken", ec0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ec0Var.f);
            jSONObject.put("ExpiresInSecs", ec0Var.e);
            jSONObject.put("FisError", ec0Var.g);
            xi4 xi4Var = (xi4) this.c;
            xi4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", xi4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(F())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    public final boolean N(View view) {
        b12 b12Var = (b12) this.c;
        qpf qpfVar = (qpf) this.b;
        int N = qpfVar.N();
        int t0 = qpfVar.t0();
        int B = qpfVar.B(view);
        int L1 = qpfVar.L1(view);
        b12Var.b = N;
        b12Var.c = t0;
        b12Var.d = B;
        b12Var.e = L1;
        b12Var.a = 24579;
        return b12Var.b();
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // lze
    public final void Q(boolean z, float f) {
        rb8 rb8Var = (rb8) this.b;
        xf8 xf8Var = (xf8) this.c;
        aof aofVar = xf8Var.d;
        if (aofVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * aofVar.U());
            xf8Var.e = U;
            xf8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            pm.r(rb8Var);
            pm.i3(rb8Var, 120L);
        }
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    public final void R(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        i48 i48Var = (i48) ((kn5) this.c).b;
        if (equals) {
            i48Var.Z1(true, str2, (xp7) this.b, this, i48Var.F1);
        } else {
            i48Var.Y1(true, false);
        }
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(j8g.b(r11, r6)) == false) goto L58;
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
    @Override // mcb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(byte[] bArr, int i, int i2, lcb lcbVar, ct2 ct2Var) {
        l8g l8gVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        u38 u38Var = this;
        r18 r18Var = (r18) u38Var.b;
        r18Var.L(i + i2, bArr);
        r18Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            s8g.d(r18Var);
            while (!TextUtils.isEmpty(r18Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = r18Var.b;
                        String n = r18Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        r18Var.N(i5);
                        if (c2 == 0) {
                            p2i.b(new mlf(arrayList2), lcbVar, ct2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(r18Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    ld6.l("A style block was found after the first cue.");
                                    return;
                                }
                                r18Var.n(StandardCharsets.UTF_8);
                                j8g j8gVar = (j8g) u38Var.c;
                                r18 r18Var2 = j8gVar.a;
                                StringBuilder sb2 = j8gVar.b;
                                sb2.setLength(0);
                                int i6 = r18Var.b;
                                while (!TextUtils.isEmpty(r18Var.n(StandardCharsets.UTF_8))) {
                                }
                                r18Var2.L(r18Var.b, r18Var.a);
                                r18Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    j8g.c(r18Var2);
                                    if (r18Var2.a() >= 5 && "::cue".equals(r18Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = r18Var2.b;
                                        String b = j8g.b(r18Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                r18Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = r18Var2.b;
                                                int i9 = r18Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) r18Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = r18Var2.y((i8 - 1) - r18Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(j8g.b(r18Var2, sb2))) {
                                                k8g k8gVar = new k8g();
                                                k8gVar.a = "";
                                                k8gVar.b = "";
                                                k8gVar.c = Collections.EMPTY_SET;
                                                k8gVar.d = "";
                                                k8gVar.e = str2;
                                                k8gVar.g = z;
                                                k8gVar.i = z;
                                                k8gVar.j = i4;
                                                k8gVar.k = i4;
                                                k8gVar.l = i4;
                                                k8gVar.m = i4;
                                                k8gVar.n = i4;
                                                k8gVar.p = i4;
                                                k8gVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = j8g.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            k8gVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = ojf.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        k8gVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        k8gVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        k8gVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        d7i.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        k8gVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = r18Var2.b;
                                                    str5 = j8g.b(r18Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        r18Var2.N(i11);
                                                        j8g.c(r18Var2);
                                                        String a = j8g.a(r18Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(j8g.b(r18Var2, sb2))) {
                                                            j8g.c(r18Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = r18Var2.b;
                                                                    String b2 = j8g.b(r18Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        r18Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = r18Var2.b;
                                                                String b3 = j8g.b(r18Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        r18Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    k8gVar.f = ol2.a(sb, true);
                                                                    k8gVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        k8gVar.h = ol2.a(sb, true);
                                                                        k8gVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                k8gVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                k8gVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            k8gVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                k8gVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            k8gVar.e = k1h.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    k8gVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = j8g.d.matcher(k1h.c(sb));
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
                                                                                            k8gVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            k8gVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            k8gVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            fce.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    k8gVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    dog.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            k8gVar.l = 1;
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
                                                    arrayList3.add(k8gVar);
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
                                Pattern pattern = q8g.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = r18Var.n(charset);
                                if (n2 == null) {
                                    l8gVar = null;
                                } else {
                                    Pattern pattern2 = q8g.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        l8gVar = q8g.d(null, matcher3, r18Var, arrayList);
                                    } else {
                                        l8gVar = null;
                                        String n3 = r18Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                l8gVar = q8g.d(n2.trim(), matcher4, r18Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (l8gVar != null) {
                                    arrayList2.add(l8gVar);
                                }
                            }
                            u38Var = this;
                        }
                    }
                }
            }
        } catch (u18 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    public final void T(int i) {
        t01[] t01VarArr = (t01[]) this.b;
        t01 t01Var = t01VarArr[i];
        Integer num = (Integer) t01Var.e;
        if (num != null) {
            int i2 = i << 1;
            f(t01VarArr[i2], num.intValue());
            f(t01VarArr[i2 + 1], ((Integer) t01Var.e).intValue());
            t01Var.e = null;
        }
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ch9 ch9Var = (ch9) this.c;
        f12 f12Var = (f12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            ni9 ni9Var = ch9Var.T;
            em0 em0Var = ni9Var.m4;
            ni9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof vp6) {
                    ni9 ni9Var2 = ch9Var.T;
                    if (em0Var != null) {
                        ni9Var2.Y1(em0Var, (vp6) obj);
                    } else {
                        ni9Var2.j2((vp6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        ch9Var.T.m4 = null;
        f12Var.V(true);
    }

    public final long W(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return Y(1, i, i2);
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

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    public final long Y(int i, int i2, int i3) {
        t01 t01Var = ((t01[]) this.b)[i];
        if (((Integer) t01Var.e) != null) {
            int i4 = t01Var.c;
            int i5 = t01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = t01Var.c;
        int i7 = t01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return t01Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        T(i);
        int i8 = i << 1;
        return Math.max(Y(i8, i2, i3), Y(i8 + 1, i2, i3));
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // fk0
    public final ek0 a(ab3 ab3Var, long j) {
        long j2 = ab3Var.d;
        int min = (int) Math.min(20000L, ab3Var.c - j2);
        r18 r18Var = (r18) this.c;
        r18Var.K(min);
        ab3Var.j(r18Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (r18Var.a() >= 4) {
            if (qk4.b(r18Var.b, r18Var.a) != 442) {
                r18Var.O(1);
            } else {
                r18Var.O(4);
                long c = fz8.c(r18Var);
                if (c != -9223372036854775807L) {
                    long b = ((c0f) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new ek0(b, -1, j2) : new ek0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = r18Var.b;
                    if (j4 > j) {
                        return new ek0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = r18Var.c;
                if (r18Var.a() >= 10) {
                    r18Var.O(9);
                    int A = r18Var.A() & 7;
                    if (r18Var.a() >= A) {
                        r18Var.O(A);
                        if (r18Var.a() >= 4) {
                            if (qk4.b(r18Var.b, r18Var.a) == 443) {
                                r18Var.O(4);
                                int H = r18Var.H();
                                if (r18Var.a() < H) {
                                    r18Var.N(i4);
                                } else {
                                    r18Var.O(H);
                                }
                            }
                            while (true) {
                                if (r18Var.a() < 4) {
                                    break;
                                }
                                int b2 = qk4.b(r18Var.b, r18Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                r18Var.O(4);
                                if (r18Var.a() < 2) {
                                    r18Var.N(i4);
                                    break;
                                }
                                r18Var.N(Math.min(r18Var.c, r18Var.b + r18Var.H()));
                            }
                        } else {
                            r18Var.N(i4);
                        }
                    } else {
                        r18Var.N(i4);
                    }
                } else {
                    r18Var.N(i4);
                }
                i = r18Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new ek0(j3, -2, j2 + i) : ek0.d;
    }

    public final long a0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return b0(1, i, i2);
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

    @Override // c29
    public final void b(b29 b29Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            b29Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            b29Var.close();
        }
    }

    public final long b0(int i, int i2, int i3) {
        t01 t01Var = ((t01[]) this.b)[i];
        if (((Integer) t01Var.e) != null) {
            int i4 = t01Var.c;
            int i5 = t01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = t01Var.c;
        int i7 = t01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return t01Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        T(i);
        int i8 = i << 1;
        return Math.min(b0(i8, i2, i3), b0(i8 + 1, i2, i3));
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // fk0
    public final void d() {
        r18 r18Var = (r18) this.c;
        byte[] bArr = ojf.b;
        r18Var.L(bArr.length, bArr);
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    public final void e(int i, int i2, int i3) {
        t01[] t01VarArr = (t01[]) this.b;
        t01 t01Var = new t01();
        t01Var.e = null;
        t01VarArr[i] = t01Var;
        t01Var.c = i2;
        t01Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            t01Var.a = j;
            t01Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        e(i4, i2, i5);
        int i6 = i4 + 1;
        e(i6, i2 + i5, i3 - i5);
        t01 t01Var2 = t01VarArr[i];
        t01 t01Var3 = t01VarArr[i4];
        t01Var3.getClass();
        t01 t01Var4 = t01VarArr[i6];
        t01Var4.getClass();
        t01Var2.getClass();
        t01Var2.a = Math.max(t01Var3.a, t01Var4.a);
        t01VarArr[i].b = Math.min(t01VarArr[i4].b, t01VarArr[i6].b);
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    public final void f(t01 t01Var, int i) {
        t01Var.e = Integer.valueOf(i);
        int i2 = t01Var.c;
        long j = i;
        t01Var.a = j;
        t01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final ec0 f0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(F());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = ec0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = qm8.G(5)[optInt];
        if (i2 == 0) {
            tag.j("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new ec0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }

    @Override // gb2
    public final boolean f1(long j) {
        return ((xqe) this.c).s;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0221  */
    @Override // r79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        ffa ffaVar = (ffa) this.b;
        yga ygaVar = (yga) this.c;
        wfa wfaVar = ygaVar.Q;
        int i3 = 0;
        if (ygaVar.t0() || ffaVar.h.getAdapter() == ygaVar.L) {
            return false;
        }
        if (!ygaVar.r1 || ffaVar.y == 11) {
            int i4 = ffaVar.y;
            if (i4 == 7 && (view2 instanceof vhf)) {
                if (wfaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= wfaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) wfaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= wfaVar.d.participants.participants.size()) {
                    return false;
                }
                qnb qnbVar = wfaVar.d.participants.participants.get(i2);
                a89 a89Var = (a89) view2.getParent();
                while (true) {
                    if (i3 >= a89Var.getChildCount()) {
                        break;
                    }
                    View childAt = a89Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return ygaVar.V0(qnbVar, true, view2);
            }
            if (i4 == 1 && (view2 instanceof aea)) {
                return ygaVar.U0(((aea) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof dea)) {
                return ygaVar.U0(((dea) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof wda)) {
                return ygaVar.U0(((wda) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof ew2)) {
                return ygaVar.U0((n57) ((ew2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (yga.n0(i4) && ygaVar.p())) && (view2 instanceof bha)) {
                n57 messageObject = ((bha) view2).getMessageObject();
                if (messageObject != null) {
                    return ygaVar.U0(messageObject, view2, ffaVar.y, true);
                }
                return false;
            }
            int i5 = ffaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                ygaVar.K.E(view2);
                return true;
            }
            ci1 ci1Var = ygaVar.J;
            ArrayList arrayList = (ArrayList) ci1Var.f;
            yga ygaVar2 = (yga) ci1Var.h;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof jlb;
                if (z2) {
                    bundle.putLong("chat_id", ((jlb) tLObject).id);
                } else if (tLObject instanceof w8d) {
                    bundle.putLong("user_id", ((w8d) tLObject).id);
                }
                ku1 ku1Var = new ku1(bundle);
                e eVar = ygaVar2.k1;
                ave aveVar = ygaVar2.u1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / jq7.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, aveVar, ygaVar2.getContext());
                        fwe.h(eve.A8, aveVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof w8d)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(ku1Var);
                            return z;
                        }
                        c8 c8Var = new c8(ygaVar2.getContext(), false, false);
                        c8Var.k(md6.M0(2131747343, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(jq7.p2);
                        c8Var.setOnClickListener(new baa(ci1Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(ygaVar2.getContext(), false, false);
                        c8Var2.k(md6.M0(2131746193, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(jq7.p2);
                        c8Var2.setOnClickListener(new ag((Object) ci1Var, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(ku1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, aveVar, ygaVar2.getContext());
                fwe.h(eve.A8, aveVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            ifa ifaVar = ffaVar.h;
            o79 o79Var = ifaVar.X0;
            if (o79Var != null) {
                o79Var.f(i, view2);
                return true;
            }
            p79 p79Var = ifaVar.Y0;
            if (p79Var != null) {
                p79Var.g(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // ny8
    public final Object get() {
        switch (this.a) {
            case 10:
                return new wa9((ft) ((my8) this.b).get(), (uw2) ((v9) this.c).a);
            case 13:
                sxf sxfVar = new sxf();
                rhf rhfVar = new rhf();
                Object obj = ((mq6) this.b).get();
                ny8 ny8Var = (ny8) this.c;
                return new ur9(sxfVar, rhfVar, ob0.f, (au9) obj, ny8Var);
            default:
                return new faa((eba) ((my8) this.b).get(), (eba) ((my8) this.c).get());
        }
    }

    @Override // r79
    public final void h() {
        e eVar = ((yga) this.c).k1;
        if (eVar != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ry i(iv3 iv3Var, Looper looper, qy qyVar, py pyVar) {
        if (iv3.d(iv3Var.a)) {
            return new j7a((l7a) this.c, iv3Var.d);
        }
        q93 q93Var = (q93) this.b;
        pu6 pu6Var = iv3Var.a;
        Context context = q93Var.a;
        String a = nei.a(context, pu6Var);
        boolean z = false;
        Object[] objArr = 0;
        if (a != null && ch7.k(a)) {
            ku6 ku6Var = pu6Var.b;
            ku6Var.getClass();
            if (ku6Var.h != -9223372036854775807L) {
                nf3 nf3Var = q93Var.e;
                if (nf3Var == null) {
                    nf3Var = new nf3(context, q93Var.c, z, (byte) 16);
                    q93Var.e = nf3Var;
                }
                return new rn5((Context) nf3Var.b, iv3Var, qyVar, (r63) nf3Var.c, pyVar.b);
            }
        }
        y54 y54Var = q93Var.f;
        if (y54Var == null) {
            y54Var = new y54(context, q93Var.b, q93Var.d);
            q93Var.f = y54Var;
        }
        Context context2 = y54Var.a;
        iv3Var.getClass();
        bb3 bb3Var = new bb3();
        synchronized (bb3Var) {
        }
        bb3Var.b();
        gc3 gc3Var = new gc3(context2, bb3Var);
        gc3Var.d = true;
        m13 m13Var = y54Var.b;
        int i = pyVar.a;
        cd3 cd3Var = y54Var.c;
        LogSessionId logSessionId = y54Var.d;
        bc3 bc3Var = (bc3) y54Var.e.get();
        oa0 oa0Var = new oa0();
        oa0Var.c = context2;
        oa0Var.d = iv3Var;
        yy6 yy6Var = new yy6((Object) m13Var, (byte) 17);
        oa0Var.e = yy6Var;
        oa0Var.g = gc3Var;
        hd3 hd3Var = cd3Var.a;
        md3 md3Var = new md3(context2);
        md3Var.m(hd3Var);
        w54 w54Var = new w54(context2, new a64(iv3Var, yy6Var, i, qyVar, logSessionId));
        d7i.q(!w54Var.A);
        w54Var.d = new ec3(gc3Var, (byte) 2);
        w54Var.d(md3Var);
        w54Var.c(bc3Var);
        d7i.q(!w54Var.A);
        looper.getClass();
        w54Var.i = looper;
        d7i.q(!w54Var.A);
        w54Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
        d7i.q(!w54Var.A);
        w54Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
        d7i.q(!w54Var.A);
        w54Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
        d7i.q(!w54Var.A);
        w54Var.z = false;
        w54Var.b();
        m64 a2 = w54Var.a();
        oa0Var.f = a2;
        a2.m.a(new z54(oa0Var, qyVar, objArr == true ? 1 : 0));
        oa0Var.a = (byte) 0;
        oa0Var.b = -9223372036854775807L;
        return oa0Var;
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // gb2
    public final boolean l() {
        return true;
    }

    public final List l0(CharSequence charSequence) {
        charSequence.getClass();
        pna pnaVar = new pna(this, charSequence, (sk1) ((mr9) this.c).b);
        ArrayList arrayList = new ArrayList();
        while (pnaVar.hasNext()) {
            arrayList.add((String) pnaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // r79
    public final void m(float f) {
        e eVar = ((yga) this.c).k1;
        if (eVar != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }

    public final cn m0(w8d w8dVar, jlb jlbVar, int i, boolean z) {
        cn cnVar = (cn) this.b;
        if (jlbVar != null) {
            if (jlbVar.verified) {
                mm2 mm2Var = (mm2) this.c;
                if (mm2Var == null) {
                    mm2Var = new mm2(eve.c1, eve.g1);
                }
                this.c = mm2Var;
                cnVar.i(mm2Var, z);
                cnVar.k(null);
                return cnVar;
            }
            if (pth.f(jlbVar.emoji_status) != 0) {
                cnVar.j(pth.f(jlbVar.emoji_status), z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
        }
        if (w8dVar != null) {
            if (w8dVar.verified) {
                mm2 mm2Var2 = (mm2) this.c;
                if (mm2Var2 == null) {
                    mm2Var2 = new mm2(eve.c1, eve.g1);
                }
                this.c = mm2Var2;
                cnVar.i(mm2Var2, z);
                cnVar.k(null);
                return cnVar;
            }
            if (pth.f(w8dVar.emoji_status) != 0) {
                cnVar.j(pth.f(w8dVar.emoji_status), z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
            if (w8dVar.premium) {
                cnVar.i(kn8.d().e, z);
                cnVar.k(Integer.valueOf(i));
                return cnVar;
            }
        }
        cnVar.i(null, z);
        cnVar.k(null);
        return cnVar;
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        ProfileActivity profileActivity = ((zs8) this.c).b;
        profileActivity.Q1 = true;
        ((dk3) this.b).removeSelfFromStack();
        jq7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = jq7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // g5b
    public final boolean r() {
        return true;
    }

    @Override // mcb
    public final int r0() {
        return 1;
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        drf drfVar = (drf) this.c;
        mbg i = eqf.i(view, mbgVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = drfVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            mbg b = eqf.b(drfVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final cn s0(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof w8d ? m0((w8d) tLObject, null, i, z) : tLObject instanceof jlb ? m0(null, (jlb) tLObject, i, z) : m0(null, null, i, z);
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    public final synchronized void t0(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    dog.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    dog.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // g2b
    public final void u() {
        a5c a5cVar = (a5c) this.b;
        ddf ddfVar = (ddf) this.c;
        d89 adapter = ddfVar.n.getAdapter();
        cdf cdfVar = ddfVar.s;
        int i = 0;
        if (adapter == cdfVar) {
            while (i < cdfVar.e.size()) {
                vzc vzcVar = (vzc) cdfVar.e.get(i);
                if (vzcVar.set.id == a5cVar.id) {
                    cdfVar.F(vzcVar, null);
                    return;
                }
                i++;
            }
            return;
        }
        k2b k2bVar = ddfVar.w;
        ArrayList arrayList = k2bVar.I;
        while (i < arrayList.size()) {
            vzc vzcVar2 = (vzc) arrayList.get(i);
            if (vzcVar2.set.id == a5cVar.id) {
                k2bVar.F(vzcVar2, null);
                return;
            }
            i++;
        }
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // mcb
    public final /* synthetic */ ccb w(int i, int i2, byte[] bArr) {
        return dja.c(this, bArr, i2);
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // tw8
    public final void y() {
        q6f q6fVar = (q6f) ((kf1) this.c).b;
        xvb xvbVar = (xvb) this.b;
        q6fVar.e0(xvbVar.id);
        pm.i3(new qwe((Object) this, (Object) xvbVar, (byte) 10), 300L);
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // lze
    public final void M() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // lze
    public final void X1() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // z02
    public final void d1() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // mcb
    public final void reset() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // lze
    public final void G0(float f) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // lze
    public final void S1(float f) {
    }

    @Override // lze
    public final void U(float f) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // lze
    public final void V0(long j) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // lze
    public final void X(boolean z) {
    }

    @Override // lze
    public final void Z1(float f) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // lze
    public final void b1(boolean z) {
    }

    @Override // lze
    public final void g1(float f) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // lze
    public final void j(int i) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // lze
    public final void k(float f) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // lze
    public final void l2(long j) {
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // lze
    public final void o1(float f) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // lze
    public final void t(float f) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // tw8
    public final void v(vs7 vs7Var) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // lze
    public final void N1(float f, int i) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // lze
    public final void c1(float f, int i) {
    }

    @Override // lze
    public final void f2(int i, long j) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // lze
    public final void o0(float f, int i) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // lze
    public final void x(long j, boolean z) {
    }

    public /* synthetic */ u38(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public u38(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 27:
                this.b = context;
                break;
            default:
                c7i.h(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
        }
    }

    public /* synthetic */ u38(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u38(FrameLayout frameLayout) {
        this(18, frameLayout);
        this.a = (byte) 19;
    }

    public u38(int i, View view) {
        this.a = (byte) 19;
        this.b = new cn(pm.M(i), view);
    }

    public u38(ExecutorService executorService) {
        this.a = (byte) 11;
        this.c = new cu(0);
        this.b = executorService;
    }

    public u38(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.c = new HashMap();
                break;
            case 29:
                this.b = new r18();
                this.c = new j8g();
                break;
        }
    }

    public u38(c0f c0fVar) {
        this.a = (byte) 6;
        this.b = c0fVar;
        this.c = new r18();
    }

    public u38(xf8 xf8Var) {
        this.a = (byte) 3;
        this.c = xf8Var;
        this.b = new rb8(this, (byte) 13);
    }

    public u38(xi4 xi4Var) {
        this.a = (byte) 2;
        this.c = xi4Var;
    }

    public u38(mr9 mr9Var) {
        this.a = (byte) 18;
        pk1 pk1Var = pk1.f;
        this.c = mr9Var;
        this.b = pk1Var;
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    public u38(qpf qpfVar) {
        this.a = (byte) 25;
        this.b = qpfVar;
        b12 b12Var = new b12();
        b12Var.a = 0;
        this.c = b12Var;
    }

    public u38(drf drfVar) {
        this.a = (byte) 26;
        this.c = drfVar;
        this.b = new Rect();
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
