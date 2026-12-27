// default package

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class to2 {
    public static int c;
    public static final x29 a = new x29(new tz1(18), new tz1(19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, ef6 ef6Var) {
        Object[] spans;
        Object[] spans2;
        if (i != i2) {
            boolean z = spannable instanceof no2;
            if (z) {
                int i3 = no2.b;
                spans = ((no2) spannable).c(i, i2, mo2.class);
            } else {
                spans = spannable.getSpans(i, i2, mo2.class);
            }
            for (mo2 mo2Var : (mo2[]) spans) {
                d(spannable, i, i2, mo2Var);
                spannable.removeSpan(mo2Var);
            }
            if (z) {
                int i4 = no2.b;
                spans2 = ((no2) spannable).c(i, i2, ro2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, ro2.class);
            }
            for (ro2 ro2Var : (ro2[]) spans2) {
                d(spannable, i, i2, ro2Var);
                spannable.removeSpan(ro2Var);
            }
            if (ef6Var != null) {
                int[] b2 = ef6Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & q28.d4;
                        if (i9 != 0) {
                            spannable.setSpan(new mo2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new ro2(i8), i6, i7, 33);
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
        String b2 = x29.b(str);
        if (b2.isEmpty() || charSequence.length() == 0) {
            return new SpannableString(charSequence);
        }
        String charSequence2 = charSequence.toString();
        lo2 lo2Var = new lo2(b2, charSequence2);
        boolean z = !(charSequence instanceof Spanned) && charSequence2.length() <= 65536;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            if (z) {
                SpannableString spannableString = (SpannableString) linkedHashMap.get(lo2Var);
                if (spannableString != null) {
                    return spannableString;
                }
            }
            no2 no2Var = new no2(charSequence);
            if (z) {
                linkedHashMap.put(lo2Var, no2Var);
                c += charSequence2.length();
                while (true) {
                    LinkedHashMap linkedHashMap2 = b;
                    if (linkedHashMap2.size() <= 8 && c <= 65536) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    c -= ((lo2) entry.getKey()).b.length();
                    linkedHashMap2.remove(entry.getKey());
                }
            }
            c(no2Var, 0, no2Var.length(), b2);
            return no2Var;
        }
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        so2 so2Var;
        w29 w29Var;
        if (spannable == null) {
            return;
        }
        if (i < 0 || i2 < i || i2 > spannable.length()) {
            throw new IndexOutOfBoundsException();
        }
        final po2 po2Var = new po2(spannable.subSequence(i, i2).toString());
        final long j = (i << 32) | (i2 & 4294967295L);
        synchronized (d) {
            ArrayList arrayList = e;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    so2Var = new so2(spannable);
                    arrayList.add(so2Var);
                    break;
                }
                so2Var = (so2) it.next();
                Spannable spannable2 = (Spannable) so2Var.a.get();
                if (spannable2 == null) {
                    it.remove();
                } else if (spannable2 == spannable) {
                    break;
                }
            }
            po2 po2Var2 = (po2) so2Var.b.put(Long.valueOf(j), po2Var);
            if (po2Var2 != null && (w29Var = po2Var2.b) != null) {
                w29Var.a = null;
            }
        }
        final so2 so2Var2 = so2Var;
        w29 e2 = a.e(po2Var.a, str, new u29() { // from class: jo2
            @Override // u29
            public final void i(ts4 ts4Var) {
                boolean z;
                so2 so2Var3 = so2.this;
                long j2 = j;
                po2 po2Var3 = po2Var;
                int i3 = i;
                int i4 = i2;
                synchronized (to2.d) {
                    Spannable spannable3 = (Spannable) so2Var3.a.get();
                    if (spannable3 == null || so2Var3.b.get(Long.valueOf(j2)) != po2Var3) {
                        return;
                    }
                    if (!(spannable3 instanceof no2) || ((no2) spannable3).a) {
                        z = false;
                    } else {
                        to2.a(spannable3, i3, i4, (ef6) ts4Var.b);
                        z = true;
                    }
                    an.h3(new j27(so2Var3, j2, po2Var3, i3, i4, z, ts4Var));
                }
            }
        });
        synchronized (d) {
            if (so2Var2.b.get(Long.valueOf(j)) == po2Var) {
                po2Var.b = e2;
            } else {
                e2.a = null;
            }
        }
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        if (spannable instanceof no2) {
            no2 no2Var = (no2) spannable;
            int i3 = no2.b;
            spanStart = no2Var.b(characterStyle);
            spanEnd = no2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            spannable.setSpan(characterStyle instanceof mo2 ? new mo2(((mo2) characterStyle).a) : new ro2(((ro2) characterStyle).b), spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            spannable.setSpan(characterStyle instanceof mo2 ? new mo2(((mo2) characterStyle).a) : new ro2(((ro2) characterStyle).b), Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
