// default package

import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lp6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public sl5 b = new sl5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public lp6(yj2 yj2Var, rfi rfiVar) {
    }

    public static Map a(w0f w0fVar) {
        b00 b00Var = w0fVar.m;
        int i = b00Var.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < b00Var.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = b00Var.c[i2];
            String str2 = b00Var.b[i2];
            if (str == null) {
                str = "";
            }
            a00 a00Var = new a00();
            if (str2 == null) {
                qf6.j("Object must not be null");
                return null;
            }
            a00Var.a = str2.trim();
            if (str2.length() == 0) {
                qf6.j("String must not be empty");
                return null;
            }
            a00Var.b = str;
            a00Var.c = b00Var;
            i2++;
            hashMap.put(a00Var.a.toLowerCase(Locale.US), a00Var.b);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0160, code lost:
    
        if (r12 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0162, code lost:
    
        r17.append(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0166, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0167, code lost:
    
        une.c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x016a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x016b, code lost:
    
        r6.b(r11.length());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0174, code lost:
    
        if (r4 == r6.d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0176, code lost:
    
        r16.d = r10.contains(r6.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0182, code lost:
    
        if ("p".equals(r3) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0184, code lost:
    
        i1h.a(r17, '\n');
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0187, code lost:
    
        r16.b = r6.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0149, code lost:
    
        r4 = r6.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014f, code lost:
    
        if ("pre".equals(r3) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0151, code lost:
    
        r16.c = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0153, code lost:
    
        r11 = (java.lang.CharSequence) r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x015a, code lost:
    
        if (r4 != r11.length()) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x015c, code lost:
    
        r12 = yj2.J5(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [zx5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        r0f r0fVar;
        String J5;
        int length;
        c1f c1fVar = new c1f(new fl1(str), new i48(0));
        while (true) {
            if (c1fVar.e) {
                StringBuilder sb = c1fVar.g;
                int length2 = sb.length();
                tl5 tl5Var = null;
                r0f r0fVar2 = c1fVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    c1fVar.f = null;
                    r0fVar2.e = sb2;
                    r0fVar = r0fVar2;
                } else {
                    String str2 = c1fVar.f;
                    if (str2 != null) {
                        r0fVar2.e = str2;
                        c1fVar.f = null;
                        r0fVar = r0fVar2;
                    } else {
                        c1fVar.e = false;
                        r0fVar = c1fVar.d;
                    }
                }
                int i = r0fVar.b;
                if (6 == i) {
                    return;
                }
                int F = qp8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    w0f w0fVar = (w0f) r0fVar;
                    boolean contains = set2.contains(w0fVar.f);
                    String str3 = w0fVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        tl5 tl5Var2 = new tl5(charSequence.length(), str3, a(w0fVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                i1h.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || w0fVar.l) {
                            String J52 = yj2.J5(tl5Var2);
                            if (J52 != null && J52.length() > 0) {
                                try {
                                    appendable.append(J52);
                                } catch (IOException e2) {
                                    une.c(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (tl5Var2.d <= -1) {
                                tl5Var2.d = length4;
                            }
                        }
                        arrayList.add(tl5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            i1h.a(appendable, '\n');
                            this.b = this.b.e;
                        } else if ("li".equals(str3) && "li".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            this.b = this.b.e;
                        }
                        if (set.contains(str3)) {
                            this.c = "pre".equals(str3);
                            CharSequence charSequence2 = (CharSequence) appendable;
                            int length5 = charSequence2.length();
                            if (length5 > 0 && '\n' != charSequence2.charAt(length5 - 1)) {
                                i1h.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                i1h.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(w0fVar);
                        sl5 sl5Var = this.b;
                        sl5 sl5Var2 = new sl5(str3, length7, a, sl5Var);
                        boolean z = set3.contains(str3) || w0fVar.l;
                        if (z) {
                            String J53 = yj2.J5(sl5Var2);
                            if (J53 != null && J53.length() > 0) {
                                try {
                                    appendable.append(J53);
                                } catch (IOException e3) {
                                    une.c(e3);
                                    return;
                                }
                            }
                            sl5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = sl5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            sl5Var.f = arrayList2;
                        }
                        arrayList2.add(sl5Var2);
                        if (!z) {
                            this.b = sl5Var2;
                        }
                    }
                } else if (F == 2) {
                    v0f v0fVar = (v0f) r0fVar;
                    boolean contains2 = set2.contains(v0fVar.f);
                    String str4 = v0fVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            tl5 tl5Var3 = (tl5) arrayList.get(size);
                            if (str4.equals(tl5Var3.a) && tl5Var3.d < 0) {
                                tl5Var = tl5Var3;
                                break;
                            }
                            size--;
                        }
                        if (tl5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (tl5Var.b == charSequence5.length() && (J5 = yj2.J5(tl5Var)) != null) {
                                try {
                                    appendable.append(J5);
                                } catch (IOException e4) {
                                    une.c(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (tl5Var.d <= -1) {
                                tl5Var.d = length8;
                            }
                        }
                    } else {
                        sl5 sl5Var3 = this.b;
                        while (sl5Var3 != null && !str4.equals(sl5Var3.a) && sl5Var3.d <= -1) {
                            sl5Var3 = sl5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    r0f r0fVar3 = r0fVar;
                    if (this.c) {
                        try {
                            appendable.append(r0fVar3.e);
                        } catch (IOException e5) {
                            une.c(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                i1h.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = r0fVar3.e;
                        CharSequence charSequence7 = (CharSequence) appendable;
                        int length10 = charSequence7.length();
                        int length11 = str5.length();
                        boolean z2 = false;
                        for (int i2 = 0; i2 < length11; i2++) {
                            char charAt = str5.charAt(i2);
                            if (Character.isWhitespace(charAt)) {
                                z2 = true;
                            } else {
                                if (z2 && (length = charSequence7.length()) > 0 && !Character.isWhitespace(charSequence7.charAt(length - 1))) {
                                    i1h.a(appendable, ' ');
                                }
                                i1h.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            i1h.a(appendable, ' ');
                        }
                    }
                }
                r0fVar.s();
            } else {
                c1fVar.c.c(c1fVar, c1fVar.a);
            }
        }
    }
}
