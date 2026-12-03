// default package

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class dm2 {
    public static int c;
    public static final ds8 a = new ds8(new l32(15), new l32(16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, h66 h66Var) {
        Object[] spans;
        Object[] spans2;
        if (i != i2) {
            boolean z = spannable instanceof xl2;
            if (z) {
                int i3 = xl2.b;
                spans = ((xl2) spannable).c(i, i2, wl2.class);
            } else {
                spans = spannable.getSpans(i, i2, wl2.class);
            }
            for (wl2 wl2Var : (wl2[]) spans) {
                d(spannable, i, i2, wl2Var);
                spannable.removeSpan(wl2Var);
            }
            if (z) {
                int i4 = xl2.b;
                spans2 = ((xl2) spannable).c(i, i2, bm2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, bm2.class);
            }
            for (bm2 bm2Var : (bm2[]) spans2) {
                d(spannable, i, i2, bm2Var);
                spannable.removeSpan(bm2Var);
            }
            if (h66Var != null) {
                int[] b2 = h66Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & es7.d4;
                        if (i9 != 0) {
                            spannable.setSpan(new wl2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new bm2(i8), i6, i7, 33);
                        }
                    }
                }
            }
        }
    }

    public static SpannableString b(CharSequence charSequence, String str) {
        if (charSequence == null) {
            charSequence = "";
        }
        String b2 = ds8.b(str);
        if (b2.isEmpty() || charSequence.length() == 0) {
            return new SpannableString(charSequence);
        }
        String charSequence2 = charSequence.toString();
        vl2 vl2Var = new vl2(b2, charSequence2);
        boolean z = !(charSequence instanceof Spanned) && charSequence2.length() <= 65536;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            if (z) {
                SpannableString spannableString = (SpannableString) linkedHashMap.get(vl2Var);
                if (spannableString != null) {
                    return spannableString;
                }
            }
            xl2 xl2Var = new xl2(charSequence);
            if (z) {
                linkedHashMap.put(vl2Var, xl2Var);
                c += charSequence2.length();
                while (true) {
                    LinkedHashMap linkedHashMap2 = b;
                    if (linkedHashMap2.size() <= 8 && c <= 65536) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    c -= ((vl2) entry.getKey()).b.length();
                    linkedHashMap2.remove(entry.getKey());
                }
            }
            c(xl2Var, 0, xl2Var.length(), b2);
            return xl2Var;
        }
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        cm2 cm2Var;
        cs8 cs8Var;
        if (spannable == null) {
            return;
        }
        if (i < 0 || i2 < i || i2 > spannable.length()) {
            throw new IndexOutOfBoundsException();
        }
        final zl2 zl2Var = new zl2(spannable.subSequence(i, i2).toString());
        final long j = (i << 32) | (i2 & 4294967295L);
        synchronized (d) {
            ArrayList arrayList = e;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    cm2Var = new cm2(spannable);
                    arrayList.add(cm2Var);
                    break;
                }
                cm2Var = (cm2) it.next();
                Spannable spannable2 = (Spannable) cm2Var.a.get();
                if (spannable2 == null) {
                    it.remove();
                } else if (spannable2 == spannable) {
                    break;
                }
            }
            zl2 zl2Var2 = (zl2) cm2Var.b.put(Long.valueOf(j), zl2Var);
            if (zl2Var2 != null && (cs8Var = zl2Var2.b) != null) {
                cs8Var.a = null;
            }
        }
        final cm2 cm2Var2 = cm2Var;
        cs8 d2 = a.d(zl2Var.a, str, new as8() { // from class: sl2
            @Override // as8
            public final void a(up4 up4Var) {
                boolean z;
                cm2 cm2Var3 = cm2.this;
                long j2 = j;
                zl2 zl2Var3 = zl2Var;
                int i3 = i;
                int i4 = i2;
                synchronized (dm2.d) {
                    Spannable spannable3 = (Spannable) cm2Var3.a.get();
                    if (spannable3 == null || cm2Var3.b.get(Long.valueOf(j2)) != zl2Var3) {
                        return;
                    }
                    if (!(spannable3 instanceof xl2) || ((xl2) spannable3).a) {
                        z = false;
                    } else {
                        dm2.a(spannable3, i3, i4, (h66) up4Var.b);
                        z = true;
                    }
                    pl.e3(new tl2(cm2Var3, j2, zl2Var3, i3, i4, z, up4Var));
                }
            }
        });
        synchronized (d) {
            if (cm2Var2.b.get(Long.valueOf(j)) == zl2Var) {
                zl2Var.b = d2;
            } else {
                d2.a = null;
            }
        }
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        if (spannable instanceof xl2) {
            xl2 xl2Var = (xl2) spannable;
            int i3 = xl2.b;
            spanStart = xl2Var.b(characterStyle);
            spanEnd = xl2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            spannable.setSpan(characterStyle instanceof wl2 ? new wl2(((wl2) characterStyle).a) : new bm2(((bm2) characterStyle).b), spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            spannable.setSpan(characterStyle instanceof wl2 ? new wl2(((wl2) characterStyle).a) : new bm2(((bm2) characterStyle).b), Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
