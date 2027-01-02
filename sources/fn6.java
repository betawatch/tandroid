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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fn6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public uj5 b = new uj5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public fn6(cj2 cj2Var, kfi kfiVar) {
    }

    public static Map a(a1f a1fVar) {
        a00 a00Var = a1fVar.m;
        int i = a00Var.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < a00Var.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = a00Var.c[i2];
            String str2 = a00Var.b[i2];
            if (str == null) {
                str = "";
            }
            zz zzVar = new zz();
            if (str2 == null) {
                ld6.l("Object must not be null");
                return null;
            }
            zzVar.a = str2.trim();
            if (str2.length() == 0) {
                ld6.l("String must not be empty");
                return null;
            }
            zzVar.b = str;
            zzVar.c = a00Var;
            i2++;
            hashMap.put(zzVar.a.toLowerCase(Locale.US), zzVar.b);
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
    
        o7f.i(r0);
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
    
        b1h.a(r17, '\n');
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
    
        r12 = cj2.J5(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [xv5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        v0f v0fVar;
        String J5;
        int length;
        g1f g1fVar = new g1f(new yk1(str), new s18(0));
        while (true) {
            if (g1fVar.e) {
                StringBuilder sb = g1fVar.g;
                int length2 = sb.length();
                vj5 vj5Var = null;
                v0f v0fVar2 = g1fVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    g1fVar.f = null;
                    v0fVar2.e = sb2;
                    v0fVar = v0fVar2;
                } else {
                    String str2 = g1fVar.f;
                    if (str2 != null) {
                        v0fVar2.e = str2;
                        g1fVar.f = null;
                        v0fVar = v0fVar2;
                    } else {
                        g1fVar.e = false;
                        v0fVar = g1fVar.d;
                    }
                }
                int i = v0fVar.b;
                if (6 == i) {
                    return;
                }
                int F = qm8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    a1f a1fVar = (a1f) v0fVar;
                    boolean contains = set2.contains(a1fVar.f);
                    String str3 = a1fVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        vj5 vj5Var2 = new vj5(charSequence.length(), str3, a(a1fVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                b1h.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || a1fVar.l) {
                            String J52 = cj2.J5(vj5Var2);
                            if (J52 != null && J52.length() > 0) {
                                try {
                                    appendable.append(J52);
                                } catch (IOException e2) {
                                    o7f.i(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (vj5Var2.d <= -1) {
                                vj5Var2.d = length4;
                            }
                        }
                        arrayList.add(vj5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            b1h.a(appendable, '\n');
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
                                b1h.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                b1h.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(a1fVar);
                        uj5 uj5Var = this.b;
                        uj5 uj5Var2 = new uj5(str3, length7, a, uj5Var);
                        boolean z = set3.contains(str3) || a1fVar.l;
                        if (z) {
                            String J53 = cj2.J5(uj5Var2);
                            if (J53 != null && J53.length() > 0) {
                                try {
                                    appendable.append(J53);
                                } catch (IOException e3) {
                                    o7f.i(e3);
                                    return;
                                }
                            }
                            uj5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = uj5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            uj5Var.f = arrayList2;
                        }
                        arrayList2.add(uj5Var2);
                        if (!z) {
                            this.b = uj5Var2;
                        }
                    }
                } else if (F == 2) {
                    z0f z0fVar = (z0f) v0fVar;
                    boolean contains2 = set2.contains(z0fVar.f);
                    String str4 = z0fVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            vj5 vj5Var3 = (vj5) arrayList.get(size);
                            if (str4.equals(vj5Var3.a) && vj5Var3.d < 0) {
                                vj5Var = vj5Var3;
                                break;
                            }
                            size--;
                        }
                        if (vj5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (vj5Var.b == charSequence5.length() && (J5 = cj2.J5(vj5Var)) != null) {
                                try {
                                    appendable.append(J5);
                                } catch (IOException e4) {
                                    o7f.i(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (vj5Var.d <= -1) {
                                vj5Var.d = length8;
                            }
                        }
                    } else {
                        uj5 uj5Var3 = this.b;
                        while (uj5Var3 != null && !str4.equals(uj5Var3.a) && uj5Var3.d <= -1) {
                            uj5Var3 = uj5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    v0f v0fVar3 = v0fVar;
                    if (this.c) {
                        try {
                            appendable.append(v0fVar3.e);
                        } catch (IOException e5) {
                            o7f.i(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                b1h.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = v0fVar3.e;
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
                                    b1h.a(appendable, ' ');
                                }
                                b1h.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            b1h.a(appendable, ' ');
                        }
                    }
                }
                v0fVar.s();
            } else {
                g1fVar.c.c(g1fVar, g1fVar.a);
            }
        }
    }
}
