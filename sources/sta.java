// default package

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sta implements pib {
    public static final Pattern h = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean a;
    public final vs3 b;
    public LinkedHashMap d;
    public float e = -3.4028235E38f;
    public float f = -3.4028235E38f;
    public final i18 c = new i18();

    public sta(List list) {
        if (list == null || list.isEmpty()) {
            this.a = false;
            this.b = null;
            return;
        }
        this.a = true;
        String r = egc.r((byte[]) list.get(0));
        u0f.f(r.startsWith("Format:"));
        vs3 a = vs3.a(r);
        a.getClass();
        this.b = a;
        b(new i18((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long c(String str) {
        Matcher matcher = h.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        String str2 = egc.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i18 i18Var, Charset charset) {
        int i;
        vta vtaVar;
        while (true) {
            String n = i18Var.n(charset);
            if (n == null) {
                return;
            }
            int i2 = 0;
            int i3 = 91;
            if ("[Script Info]".equalsIgnoreCase(n)) {
                while (true) {
                    String n2 = i18Var.n(charset);
                    if (n2 == null) {
                        break;
                    }
                    if (i18Var.a() != 0) {
                        if ((i18Var.h(charset) != 0 ? que.b(r2 >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] split = n2.split(":");
                    if (split.length == 2) {
                        String c = dwd.c(split[0].trim());
                        c.getClass();
                        if (c.equals("playresx")) {
                            this.e = Float.parseFloat(split[1].trim());
                        } else if (c.equals("playresy")) {
                            try {
                                this.f = Float.parseFloat(split[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(n)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    tta ttaVar = null;
                    while (true) {
                        String n3 = i18Var.n(charset);
                        if (n3 != null) {
                            if (i18Var.a() != 0) {
                                if ((i18Var.h(charset) != 0 ? que.b(r0 >>> 8) : 1114112) == i3) {
                                }
                            }
                            int i4 = -1;
                            if (n3.startsWith("Format:")) {
                                String[] split2 = TextUtils.split(n3.substring(7), ",");
                                int i5 = -1;
                                int i6 = -1;
                                int i7 = -1;
                                int i8 = -1;
                                int i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                for (int i15 = i2; i15 < split2.length; i15++) {
                                    String c2 = dwd.c(split2[i15].trim());
                                    c2.getClass();
                                    switch (c2.hashCode()) {
                                        case -1178781136:
                                            if (c2.equals("italic")) {
                                                i = i2;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case -1026963764:
                                            if (c2.equals("underline")) {
                                                i = 1;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case -192095652:
                                            if (c2.equals("strikeout")) {
                                                i = 2;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case -70925746:
                                            if (c2.equals("primarycolour")) {
                                                i = 3;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case 3029637:
                                            if (c2.equals("bold")) {
                                                i = 4;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case 3373707:
                                            if (c2.equals("name")) {
                                                i = 5;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case 366554320:
                                            if (c2.equals("fontsize")) {
                                                i = 6;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case 767321349:
                                            if (c2.equals("borderstyle")) {
                                                i = 7;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case 1767875043:
                                            if (c2.equals("alignment")) {
                                                i = 8;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        case 1988365454:
                                            if (c2.equals("outlinecolour")) {
                                                i = 9;
                                                break;
                                            }
                                            i = -1;
                                            break;
                                        default:
                                            i = -1;
                                            break;
                                    }
                                    switch (i) {
                                        case 0:
                                            i11 = i15;
                                            break;
                                        case 1:
                                            i12 = i15;
                                            break;
                                        case 2:
                                            i13 = i15;
                                            break;
                                        case 3:
                                            i7 = i15;
                                            break;
                                        case 4:
                                            i10 = i15;
                                            break;
                                        case 5:
                                            i5 = i15;
                                            break;
                                        case 6:
                                            i9 = i15;
                                            break;
                                        case 7:
                                            i14 = i15;
                                            break;
                                        case 8:
                                            i6 = i15;
                                            break;
                                        case 9:
                                            i8 = i15;
                                            break;
                                    }
                                }
                                if (i5 != -1) {
                                    ttaVar = new tta(i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, split2.length);
                                }
                            } else {
                                if (n3.startsWith("Style:")) {
                                    if (ttaVar == null) {
                                        xjd.f("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(n3));
                                    } else {
                                        u0f.f(n3.startsWith("Style:"));
                                        String[] split3 = TextUtils.split(n3.substring(6), ",");
                                        int length = split3.length;
                                        int i16 = ttaVar.k;
                                        if (length != i16) {
                                            int length2 = split3.length;
                                            String str = egc.a;
                                            Locale locale = Locale.US;
                                            StringBuilder o = ls2.o("Skipping malformed 'Style:' line (expected ", i16, " values, found ", length2, "): '");
                                            o.append(n3);
                                            o.append("'");
                                            xjd.f("SsaStyle", o.toString());
                                        } else {
                                            try {
                                                String trim = split3[ttaVar.a].trim();
                                                int i17 = ttaVar.b;
                                                int a = i17 != -1 ? vta.a(split3[i17].trim()) : -1;
                                                int i18 = ttaVar.c;
                                                Integer c3 = i18 != -1 ? vta.c(split3[i18].trim()) : null;
                                                int i19 = ttaVar.d;
                                                Integer c4 = i19 != -1 ? vta.c(split3[i19].trim()) : null;
                                                int i20 = ttaVar.e;
                                                float f = -3.4028235E38f;
                                                if (i20 != -1) {
                                                    String trim2 = split3[i20].trim();
                                                    try {
                                                        f = Float.parseFloat(trim2);
                                                    } catch (NumberFormatException e) {
                                                        xjd.g("SsaStyle", "Failed to parse font size: '" + trim2 + "'", e);
                                                    }
                                                }
                                                float f2 = f;
                                                int i21 = ttaVar.f;
                                                boolean z = i21 != -1 && vta.b(split3[i21].trim());
                                                int i22 = ttaVar.g;
                                                boolean z2 = i22 != -1 && vta.b(split3[i22].trim());
                                                int i23 = ttaVar.h;
                                                boolean z3 = i23 != -1 && vta.b(split3[i23].trim());
                                                int i24 = ttaVar.i;
                                                boolean z4 = i24 != -1 && vta.b(split3[i24].trim());
                                                int i25 = ttaVar.j;
                                                if (i25 != -1) {
                                                    String trim3 = split3[i25].trim();
                                                    try {
                                                        int parseInt = Integer.parseInt(trim3.trim());
                                                        if (parseInt == 1 || parseInt == 3) {
                                                            i4 = parseInt;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    xjd.f("SsaStyle", "Ignoring unknown BorderStyle: " + trim3);
                                                }
                                                vtaVar = new vta(trim, a, c3, c4, f2, z, z2, z3, z4, i4);
                                            } catch (RuntimeException e2) {
                                                xjd.g("SsaStyle", "Skipping malformed 'Style:' line: '" + n3 + "'", e2);
                                            }
                                            if (vtaVar != null) {
                                                linkedHashMap.put(vtaVar.a, vtaVar);
                                            }
                                        }
                                        vtaVar = null;
                                        if (vtaVar != null) {
                                        }
                                    }
                                }
                                i2 = 0;
                                i3 = 91;
                            }
                        }
                    }
                }
                this.d = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(n)) {
                xjd.e("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(n)) {
                return;
            }
        }
    }

    @Override // pib
    public final /* synthetic */ fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    @Override // pib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, oib oibVar, xt2 xt2Var) {
        Charset charset;
        i18 i18Var;
        vs3 vs3Var;
        long j;
        int parseInt;
        long c;
        float f;
        float f2;
        int i3;
        float f3;
        int i4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i5;
        float f4;
        float f5;
        boolean z;
        int i6;
        int i7;
        float f6;
        int i8;
        int i9;
        float f7;
        int i10;
        int i11;
        int i12;
        sta staVar = this;
        long j2 = oibVar.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        i18 i18Var2 = staVar.c;
        i18Var2.L(i + i2, bArr);
        i18Var2.N(i);
        Charset J = i18Var2.J();
        if (J == null) {
            J = StandardCharsets.UTF_8;
        }
        boolean z2 = staVar.a;
        if (!z2) {
            staVar.b(i18Var2, J);
        }
        vs3 vs3Var2 = z2 ? staVar.b : null;
        while (true) {
            String n = i18Var2.n(J);
            if (n == null) {
                long j3 = j2;
                ArrayList arrayList3 = (j3 == -9223372036854775807L || !oibVar.b) ? null : new ArrayList();
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    List list = (List) arrayList.get(i13);
                    if (!list.isEmpty() || i13 == 0) {
                        if (i13 == arrayList.size() - 1) {
                            llb.c();
                            return;
                        }
                        long longValue = ((Long) arrayList2.get(i13)).longValue();
                        long longValue2 = ((Long) arrayList2.get(i13 + 1)).longValue();
                        a53 a53Var = new a53(longValue, longValue2 - longValue, list);
                        if (j3 == -9223372036854775807L || longValue2 >= j3) {
                            xt2Var.accept(a53Var);
                        } else if (arrayList3 != null) {
                            arrayList3.add(a53Var);
                        }
                    }
                }
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        xt2Var.accept((a53) obj);
                    }
                    return;
                }
                return;
            }
            if (n.startsWith("Format:")) {
                vs3Var2 = vs3.a(n);
            } else {
                if (n.startsWith("Dialogue:")) {
                    if (vs3Var2 == null) {
                        xjd.f("SsaParser", "Skipping dialogue line before complete format: ".concat(n));
                    } else {
                        int i15 = vs3Var2.f;
                        u0f.f(n.startsWith("Dialogue:"));
                        String substring = n.substring(9);
                        int i16 = vs3Var2.a;
                        String[] split = substring.split(",", i15);
                        if (split.length != i15) {
                            xjd.f("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(n));
                        } else {
                            if (i16 != -1) {
                                try {
                                    parseInt = Integer.parseInt(split[i16].trim());
                                } catch (RuntimeException unused) {
                                    xjd.f("SsaParser", "Fail to parse layer: " + split[i16]);
                                }
                                c = c(split[vs3Var2.b]);
                                charset = J;
                                if (c != -9223372036854775807L) {
                                    xjd.f("SsaParser", "Skipping invalid timing: ".concat(n));
                                    j = j2;
                                    vs3Var = vs3Var2;
                                    i18Var = i18Var2;
                                    staVar = this;
                                    J = charset;
                                    j2 = j;
                                    vs3Var2 = vs3Var;
                                    i18Var2 = i18Var;
                                } else {
                                    j = j2;
                                    long c2 = c(split[vs3Var2.c]);
                                    if (c2 == -9223372036854775807L || c2 <= c) {
                                        vs3Var = vs3Var2;
                                        i18Var = i18Var2;
                                        xjd.f("SsaParser", "Skipping invalid timing: ".concat(n));
                                    } else {
                                        LinkedHashMap linkedHashMap = staVar.d;
                                        vta vtaVar = (linkedHashMap == null || (i12 = vs3Var2.d) == -1) ? null : (vta) linkedHashMap.get(split[i12].trim());
                                        String str = split[vs3Var2.e];
                                        Matcher matcher = uta.a.matcher(str);
                                        vs3Var = vs3Var2;
                                        PointF pointF = null;
                                        int i17 = -1;
                                        while (true) {
                                            i18Var = i18Var2;
                                            if (matcher.find()) {
                                                String group = matcher.group(1);
                                                group.getClass();
                                                try {
                                                    PointF a = uta.a(group);
                                                    if (a != null) {
                                                        pointF = a;
                                                    }
                                                } catch (RuntimeException unused2) {
                                                }
                                                try {
                                                    Matcher matcher2 = uta.d.matcher(group);
                                                    if (matcher2.find()) {
                                                        String group2 = matcher2.group(1);
                                                        group2.getClass();
                                                        i11 = vta.a(group2);
                                                    } else {
                                                        i11 = -1;
                                                    }
                                                    if (i11 != -1) {
                                                        i17 = i11;
                                                    }
                                                } catch (RuntimeException unused3) {
                                                }
                                                i18Var2 = i18Var;
                                            } else {
                                                String replace = uta.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                                float f8 = staVar.e;
                                                float f9 = staVar.f;
                                                SpannableString spannableString = new SpannableString(replace);
                                                if (vtaVar != null) {
                                                    boolean z3 = vtaVar.g;
                                                    Integer num = vtaVar.d;
                                                    Integer num2 = vtaVar.c;
                                                    if (num2 != null) {
                                                        z = z3;
                                                        f = f8;
                                                        f2 = f9;
                                                        i6 = 33;
                                                        i7 = 0;
                                                        spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                                    } else {
                                                        z = z3;
                                                        f = f8;
                                                        f2 = f9;
                                                        i6 = 33;
                                                        i7 = 0;
                                                    }
                                                    if (vtaVar.j == 3 && num != null) {
                                                        spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i7, spannableString.length(), i6);
                                                    }
                                                    float f10 = vtaVar.e;
                                                    if (f10 == -3.4028235E38f || f2 == -3.4028235E38f) {
                                                        f6 = -3.4028235E38f;
                                                        i8 = Integer.MIN_VALUE;
                                                    } else {
                                                        f6 = f10 / f2;
                                                        i8 = 1;
                                                    }
                                                    if (!vtaVar.f) {
                                                        i9 = i8;
                                                        f7 = f6;
                                                        i10 = 33;
                                                        i3 = 0;
                                                        if (z) {
                                                            spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                        }
                                                    } else if (z) {
                                                        i9 = i8;
                                                        f7 = f6;
                                                        i10 = 33;
                                                        i3 = 0;
                                                        spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                                    } else {
                                                        i9 = i8;
                                                        f7 = f6;
                                                        i10 = 33;
                                                        i3 = 0;
                                                        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                                    }
                                                    if (vtaVar.h) {
                                                        spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), i10);
                                                    }
                                                    if (vtaVar.i) {
                                                        spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), i10);
                                                    }
                                                    i4 = i9;
                                                    f3 = f7;
                                                } else {
                                                    f = f8;
                                                    f2 = f9;
                                                    i3 = 0;
                                                    f3 = -3.4028235E38f;
                                                    i4 = Integer.MIN_VALUE;
                                                }
                                                if (i17 == -1) {
                                                    i17 = vtaVar != null ? vtaVar.b : -1;
                                                }
                                                switch (i17) {
                                                    case 0:
                                                    default:
                                                        b00.p(i17, "Unknown alignment: ", "SsaParser");
                                                    case -1:
                                                        alignment2 = null;
                                                        break;
                                                    case 1:
                                                    case 4:
                                                    case 7:
                                                        alignment = Layout.Alignment.ALIGN_NORMAL;
                                                        alignment2 = alignment;
                                                        break;
                                                    case 2:
                                                    case 5:
                                                    case 8:
                                                        alignment = Layout.Alignment.ALIGN_CENTER;
                                                        alignment2 = alignment;
                                                        break;
                                                    case 3:
                                                    case 6:
                                                    case 9:
                                                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                        alignment2 = alignment;
                                                        break;
                                                }
                                                int i18 = TLObject.FLAG_31;
                                                switch (i17) {
                                                    case 0:
                                                    default:
                                                        b00.p(i17, "Unknown alignment: ", "SsaParser");
                                                    case -1:
                                                        i5 = Integer.MIN_VALUE;
                                                        break;
                                                    case 1:
                                                    case 4:
                                                    case 7:
                                                        i5 = i3;
                                                        break;
                                                    case 2:
                                                    case 5:
                                                    case 8:
                                                        i5 = 1;
                                                        break;
                                                    case 3:
                                                    case 6:
                                                    case 9:
                                                        i5 = 2;
                                                        break;
                                                }
                                                switch (i17) {
                                                    case -1:
                                                        break;
                                                    case 0:
                                                    default:
                                                        b00.p(i17, "Unknown alignment: ", "SsaParser");
                                                        break;
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                        i18 = 2;
                                                        break;
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                        i18 = 1;
                                                        break;
                                                    case 7:
                                                    case 8:
                                                    case 9:
                                                        i18 = i3;
                                                        break;
                                                }
                                                if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
                                                    float f11 = 0.95f;
                                                    float f12 = i5 != 0 ? i5 != 1 ? i5 != 2 ? -3.4028235E38f : 0.95f : 0.5f : 0.05f;
                                                    if (i18 == 0) {
                                                        f11 = 0.05f;
                                                    } else if (i18 == 1) {
                                                        f11 = 0.5f;
                                                    } else if (i18 != 2) {
                                                        f11 = -3.4028235E38f;
                                                    }
                                                    f4 = f11;
                                                    f5 = f12;
                                                } else {
                                                    f5 = pointF.x / f;
                                                    f4 = pointF.y / f2;
                                                }
                                                x43 x43Var = new x43(spannableString, alignment2, null, null, f4, i3, i18, f5, i5, i4, f3, -3.4028235E38f, -3.4028235E38f, false, -16777216, TLObject.FLAG_31, 0.0f, parseInt);
                                                int a2 = a(c2, arrayList2, arrayList);
                                                for (int a3 = a(c, arrayList2, arrayList); a3 < a2; a3++) {
                                                    ((List) arrayList.get(a3)).add(x43Var);
                                                }
                                            }
                                        }
                                    }
                                    staVar = this;
                                    J = charset;
                                    j2 = j;
                                    vs3Var2 = vs3Var;
                                    i18Var2 = i18Var;
                                }
                            }
                            parseInt = 0;
                            c = c(split[vs3Var2.b]);
                            charset = J;
                            if (c != -9223372036854775807L) {
                            }
                        }
                    }
                }
                charset = J;
                j = j2;
                vs3Var = vs3Var2;
                i18Var = i18Var2;
                staVar = this;
                J = charset;
                j2 = j;
                vs3Var2 = vs3Var;
                i18Var2 = i18Var;
            }
        }
    }

    @Override // pib
    public final int r() {
        return 1;
    }

    @Override // pib
    public final void reset() {
    }
}
