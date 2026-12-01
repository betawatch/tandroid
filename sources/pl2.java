// default package

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class pl2 {
    public static int c;
    public static final or8 a = new or8(new x22(15), new x22(16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, l56 l56Var) {
        Object[] spans;
        Object[] spans2;
        if (i != i2) {
            boolean z = spannable instanceof jl2;
            if (z) {
                int i3 = jl2.b;
                spans = ((jl2) spannable).c(i, i2, il2.class);
            } else {
                spans = spannable.getSpans(i, i2, il2.class);
            }
            for (il2 il2Var : (il2[]) spans) {
                d(spannable, i, i2, il2Var);
                spannable.removeSpan(il2Var);
            }
            if (z) {
                int i4 = jl2.b;
                spans2 = ((jl2) spannable).c(i, i2, nl2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, nl2.class);
            }
            for (nl2 nl2Var : (nl2[]) spans2) {
                d(spannable, i, i2, nl2Var);
                spannable.removeSpan(nl2Var);
            }
            if (l56Var != null) {
                int[] b2 = l56Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & or7.d4;
                        if (i9 != 0) {
                            spannable.setSpan(new il2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new nl2(i8), i6, i7, 33);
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
        String b2 = or8.b(str);
        if (b2.isEmpty() || charSequence.length() == 0) {
            return new SpannableString(charSequence);
        }
        String charSequence2 = charSequence.toString();
        hl2 hl2Var = new hl2(b2, charSequence2);
        boolean z = !(charSequence instanceof Spanned) && charSequence2.length() <= 65536;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            if (z) {
                SpannableString spannableString = (SpannableString) linkedHashMap.get(hl2Var);
                if (spannableString != null) {
                    return spannableString;
                }
            }
            jl2 jl2Var = new jl2(charSequence);
            if (z) {
                linkedHashMap.put(hl2Var, jl2Var);
                c += charSequence2.length();
                while (true) {
                    LinkedHashMap linkedHashMap2 = b;
                    if (linkedHashMap2.size() <= 8 && c <= 65536) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    c -= ((hl2) entry.getKey()).b.length();
                    linkedHashMap2.remove(entry.getKey());
                }
            }
            c(jl2Var, 0, jl2Var.length(), b2);
            return jl2Var;
        }
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        ol2 ol2Var;
        nr8 nr8Var;
        if (spannable == null) {
            return;
        }
        if (i < 0 || i2 < i || i2 > spannable.length()) {
            throw new IndexOutOfBoundsException();
        }
        final ll2 ll2Var = new ll2(spannable.subSequence(i, i2).toString());
        final long j = (i << 32) | (i2 & 4294967295L);
        synchronized (d) {
            ArrayList arrayList = e;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    ol2Var = new ol2(spannable);
                    arrayList.add(ol2Var);
                    break;
                }
                ol2Var = (ol2) it.next();
                Spannable spannable2 = (Spannable) ol2Var.a.get();
                if (spannable2 == null) {
                    it.remove();
                } else if (spannable2 == spannable) {
                    break;
                }
            }
            ll2 ll2Var2 = (ll2) ol2Var.b.put(Long.valueOf(j), ll2Var);
            if (ll2Var2 != null && (nr8Var = ll2Var2.b) != null) {
                nr8Var.a = null;
            }
        }
        final ol2 ol2Var2 = ol2Var;
        nr8 d2 = a.d(ll2Var.a, str, new lr8() { // from class: el2
            @Override // lr8
            public final void a(zo4 zo4Var) {
                boolean z;
                ol2 ol2Var3 = ol2.this;
                long j2 = j;
                ll2 ll2Var3 = ll2Var;
                int i3 = i;
                int i4 = i2;
                synchronized (pl2.d) {
                    Spannable spannable3 = (Spannable) ol2Var3.a.get();
                    if (spannable3 == null || ol2Var3.b.get(Long.valueOf(j2)) != ll2Var3) {
                        return;
                    }
                    if (!(spannable3 instanceof jl2) || ((jl2) spannable3).a) {
                        z = false;
                    } else {
                        pl2.a(spannable3, i3, i4, (l56) zo4Var.b);
                        z = true;
                    }
                    gl.d3(new fl2(ol2Var3, j2, ll2Var3, i3, i4, z, zo4Var));
                }
            }
        });
        synchronized (d) {
            if (ol2Var2.b.get(Long.valueOf(j)) == ll2Var) {
                ll2Var.b = d2;
            } else {
                d2.a = null;
            }
        }
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        if (spannable instanceof jl2) {
            jl2 jl2Var = (jl2) spannable;
            int i3 = jl2.b;
            spanStart = jl2Var.b(characterStyle);
            spanEnd = jl2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            spannable.setSpan(characterStyle instanceof il2 ? new il2(((il2) characterStyle).a) : new nl2(((nl2) characterStyle).b), spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            spannable.setSpan(characterStyle instanceof il2 ? new il2(((il2) characterStyle).a) : new nl2(((nl2) characterStyle).b), Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
