// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class odf {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final sdf f;
    public final String[] g;
    public final String h;
    public final String i;
    public final odf j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public odf(String str, String str2, long j, long j2, sdf sdfVar, String[] strArr, String str3, String str4, odf odfVar) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = sdfVar;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.h = str3;
        this.j = odfVar;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static odf a(String str) {
        return new odf(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            u43 u43Var = new u43();
            u43Var.a = new SpannableStringBuilder();
            u43Var.b = null;
            treeMap.put(str, u43Var);
        }
        CharSequence charSequence = ((u43) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final odf b(int i) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (odf) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z) {
        String str = this.a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z || equals || (equals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m != null) {
            for (int i = 0; i < this.m.size(); i++) {
                ((odf) this.m.get(i)).d(treeSet, z || equals);
            }
        }
    }

    public final boolean f(long j) {
        long j2 = this.d;
        long j3 = this.e;
        if (j2 == -9223372036854775807L && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && "div".equals(this.a) && (str2 = this.i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < c(); i++) {
            b(i).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(long j, Map map, HashMap hashMap, String str, TreeMap treeMap) {
        Iterator it;
        int i;
        odf odfVar;
        int i2;
        sdf a;
        int i3;
        float f;
        int i4;
        byte b;
        int i5;
        Map map2 = map;
        if (f(j)) {
            String str2 = this.h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap hashMap2 = this.k;
                int intValue = hashMap2.containsKey(str4) ? ((Integer) hashMap2.get(str4)).intValue() : 0;
                int intValue2 = ((Integer) entry.getValue()).intValue();
                if (intValue != intValue2) {
                    u43 u43Var = (u43) treeMap.get(str4);
                    u43Var.getClass();
                    rdf rdfVar = (rdf) hashMap.get(str3);
                    rdfVar.getClass();
                    int i6 = rdfVar.j;
                    sdf a2 = udi.a(this.f, this.g, map2);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) u43Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        u43Var.a = spannableStringBuilder;
                        u43Var.b = null;
                    }
                    if (a2 != null) {
                        int i7 = a2.h;
                        int i8 = 1;
                        if (((i7 == -1 && a2.i == -1) ? -1 : (i7 == 1 ? (char) 1 : (char) 0) | (a2.i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i9 = a2.h;
                            if (i9 == -1) {
                                if (a2.i == -1) {
                                    i5 = -1;
                                    i8 = 1;
                                    StyleSpan styleSpan = new StyleSpan(i5);
                                    i = 33;
                                    spannableStringBuilder.setSpan(styleSpan, intValue, intValue2, 33);
                                } else {
                                    i8 = 1;
                                }
                            }
                            i5 = (i9 == i8 ? i8 : 0) | (a2.i == i8 ? 2 : 0);
                            StyleSpan styleSpan2 = new StyleSpan(i5);
                            i = 33;
                            spannableStringBuilder.setSpan(styleSpan2, intValue, intValue2, 33);
                        } else {
                            i = 33;
                        }
                        if (a2.f == i8) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), intValue, intValue2, i);
                        }
                        if (a2.g == i8) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), intValue, intValue2, i);
                        }
                        if (a2.c) {
                            if (!a2.c) {
                                une.b("Font color has not been defined.");
                                return;
                            }
                            hai.a(spannableStringBuilder, new ForegroundColorSpan(a2.b), intValue, intValue2);
                        }
                        if (a2.e) {
                            if (!a2.e) {
                                une.b("Background color has not been defined.");
                                return;
                            }
                            hai.a(spannableStringBuilder, new BackgroundColorSpan(a2.d), intValue, intValue2);
                        }
                        if (a2.a != null) {
                            hai.a(spannableStringBuilder, new TypefaceSpan(a2.a), intValue, intValue2);
                        }
                        ese eseVar = a2.r;
                        if (eseVar != null) {
                            int i10 = eseVar.a;
                            if (i10 == -1) {
                                i10 = (i6 == 2 || i6 == 1) ? 3 : 1;
                                b = 1;
                            } else {
                                b = eseVar.b;
                            }
                            int i11 = eseVar.c;
                            if (i11 == -2) {
                                i11 = 1;
                            }
                            hai.a(spannableStringBuilder, new fse(i10, b, i11), intValue, intValue2);
                        }
                        int i12 = a2.m;
                        if (i12 == 2) {
                            odf odfVar2 = this.j;
                            while (true) {
                                if (odfVar2 == null) {
                                    odfVar2 = null;
                                    break;
                                }
                                sdf a3 = udi.a(odfVar2.f, odfVar2.g, map2);
                                if (a3 != null && a3.m == 1) {
                                    break;
                                } else {
                                    odfVar2 = odfVar2.j;
                                }
                            }
                            if (odfVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(odfVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        odfVar = null;
                                        break;
                                    }
                                    odf odfVar3 = (odf) arrayDeque.pop();
                                    sdf a4 = udi.a(odfVar3.f, odfVar3.g, map2);
                                    if (a4 != null && a4.m == 3) {
                                        odfVar = odfVar3;
                                        break;
                                    }
                                    for (int c = odfVar3.c() - 1; c >= 0; c--) {
                                        arrayDeque.push(odfVar3.b(c));
                                    }
                                }
                                if (odfVar != null) {
                                    if (odfVar.c() == 1) {
                                        i2 = 0;
                                        if (odfVar.b(0).b != null) {
                                            String str5 = odfVar.b(0).b;
                                            String str6 = pjf.a;
                                            sdf a5 = udi.a(odfVar.f, odfVar.g, map2);
                                            int i13 = a5 != null ? a5.n : -1;
                                            if (i13 == -1 && (a = udi.a(odfVar2.f, odfVar2.g, map2)) != null) {
                                                i13 = a.n;
                                            }
                                            spannableStringBuilder.setSpan(new vv9(str5, i13), intValue, intValue2, 33);
                                            if (a2.q == 1) {
                                                hai.a(spannableStringBuilder, new ll5(), intValue, intValue2);
                                            }
                                            i3 = a2.j;
                                            float f2 = 100.0f;
                                            if (i3 == 1) {
                                                it = it2;
                                                f = 100.0f;
                                                hai.a(spannableStringBuilder, new AbsoluteSizeSpan((int) a2.k, true), intValue, intValue2);
                                            } else if (i3 == 2) {
                                                it = it2;
                                                f = 100.0f;
                                                hai.a(spannableStringBuilder, new RelativeSizeSpan(a2.k), intValue, intValue2);
                                            } else if (i3 != 3) {
                                                it = it2;
                                                f = 100.0f;
                                            } else {
                                                float f3 = a2.k / 100.0f;
                                                RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(intValue, intValue2, RelativeSizeSpan.class);
                                                int length = relativeSizeSpanArr.length;
                                                int i14 = i2;
                                                float f4 = f3;
                                                int i15 = i14;
                                                while (i15 < length) {
                                                    float f5 = f2;
                                                    RelativeSizeSpan relativeSizeSpan = relativeSizeSpanArr[i15];
                                                    Iterator it3 = it2;
                                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= intValue2) {
                                                        f4 = relativeSizeSpan.getSizeChange() * f4;
                                                    }
                                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) == intValue2) {
                                                        i4 = i15;
                                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                                        }
                                                    } else {
                                                        i4 = i15;
                                                    }
                                                    i15 = i4 + 1;
                                                    f2 = f5;
                                                    it2 = it3;
                                                }
                                                it = it2;
                                                f = f2;
                                                spannableStringBuilder.setSpan(new RelativeSizeSpan(f4), intValue, intValue2, 33);
                                            }
                                            if ("p".equals(this.a)) {
                                                float f6 = a2.s;
                                                if (f6 != Float.MAX_VALUE) {
                                                    u43Var.q = (f6 * (-90.0f)) / f;
                                                }
                                                Layout.Alignment alignment = a2.o;
                                                if (alignment != null) {
                                                    u43Var.c = alignment;
                                                }
                                                Layout.Alignment alignment2 = a2.p;
                                                if (alignment2 != null) {
                                                    u43Var.d = alignment2;
                                                }
                                            }
                                            it2 = it;
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    log.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    if (a2.q == 1) {
                                    }
                                    i3 = a2.j;
                                    float f22 = 100.0f;
                                    if (i3 == 1) {
                                    }
                                    if ("p".equals(this.a)) {
                                    }
                                    it2 = it;
                                }
                            }
                        } else if (i12 == 3 || i12 == 4) {
                            spannableStringBuilder.setSpan(new hg3(), intValue, intValue2, 33);
                        }
                        i2 = 0;
                        if (a2.q == 1) {
                        }
                        i3 = a2.j;
                        float f222 = 100.0f;
                        if (i3 == 1) {
                        }
                        if ("p".equals(this.a)) {
                        }
                        it2 = it;
                    }
                }
                it = it2;
                it2 = it;
            }
            int i16 = 0;
            while (i16 < c()) {
                b(i16).h(j, map2, hashMap, str3, treeMap);
                i16++;
                map2 = map;
            }
        }
    }

    public final void i(long j, boolean z, String str, TreeMap treeMap) {
        HashMap hashMap = this.k;
        hashMap.clear();
        HashMap hashMap2 = this.l;
        hashMap2.clear();
        String str2 = this.a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.c && z) {
            SpannableStringBuilder e = e(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            e.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((u43) entry.getValue()).a;
                charSequence.getClass();
                hashMap.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean equals = "p".equals(str2);
            for (int i = 0; i < c(); i++) {
                b(i).i(j, z || equals, str4, treeMap);
            }
            if (equals) {
                SpannableStringBuilder e2 = e(str4, treeMap);
                int length = e2.length() - 1;
                while (true) {
                    if (length < 0) {
                        break;
                    }
                    if (e2.charAt(length) == ' ') {
                        length--;
                    } else if (e2.charAt(length) != '\n') {
                        e2.append('\n');
                    }
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((u43) entry2.getValue()).a;
                charSequence2.getClass();
                hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
