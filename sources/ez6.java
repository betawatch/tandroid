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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ez6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public su5 b = new su5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public ez6(wuf wufVar, o7g o7gVar) {
    }

    public static Map a(vec vecVar) {
        w00 w00Var = vecVar.m;
        int i = w00Var.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < w00Var.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = w00Var.c[i2];
            String str2 = w00Var.b[i2];
            if (str == null) {
                str = "";
            }
            v00 v00Var = new v00();
            if (str2 == null) {
                wo6.j("Object must not be null");
                return null;
            }
            v00Var.a = str2.trim();
            if (str2.length() == 0) {
                wo6.j("String must not be empty");
                return null;
            }
            v00Var.b = str;
            v00Var.c = w00Var;
            i2++;
            hashMap.put(v00Var.a.toLowerCase(Locale.US), v00Var.b);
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
    
        w5c.m(r0);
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
    
        ofe.a(r17, '\n');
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
    
        r12 = wuf.L1(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [j76] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        qec qecVar;
        String L1;
        int length;
        bfc bfcVar = new bfc(new on1(str), new ze8(0));
        while (true) {
            if (bfcVar.e) {
                StringBuilder sb = bfcVar.g;
                int length2 = sb.length();
                tu5 tu5Var = null;
                qec qecVar2 = bfcVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    bfcVar.f = null;
                    qecVar2.e = sb2;
                    qecVar = qecVar2;
                } else {
                    String str2 = bfcVar.f;
                    if (str2 != null) {
                        qecVar2.e = str2;
                        bfcVar.f = null;
                        qecVar = qecVar2;
                    } else {
                        bfcVar.e = false;
                        qecVar = bfcVar.d;
                    }
                }
                int i = qecVar.b;
                if (6 == i) {
                    return;
                }
                int F = j19.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    vec vecVar = (vec) qecVar;
                    boolean contains = set2.contains(vecVar.f);
                    String str3 = vecVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        tu5 tu5Var2 = new tu5(charSequence.length(), str3, a(vecVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                ofe.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || vecVar.l) {
                            String L12 = wuf.L1(tu5Var2);
                            if (L12 != null && L12.length() > 0) {
                                try {
                                    appendable.append(L12);
                                } catch (IOException e2) {
                                    w5c.m(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (tu5Var2.d <= -1) {
                                tu5Var2.d = length4;
                            }
                        }
                        arrayList.add(tu5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            ofe.a(appendable, '\n');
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
                                ofe.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                ofe.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(vecVar);
                        su5 su5Var = this.b;
                        su5 su5Var2 = new su5(str3, length7, a, su5Var);
                        boolean z = set3.contains(str3) || vecVar.l;
                        if (z) {
                            String L13 = wuf.L1(su5Var2);
                            if (L13 != null && L13.length() > 0) {
                                try {
                                    appendable.append(L13);
                                } catch (IOException e3) {
                                    w5c.m(e3);
                                    return;
                                }
                            }
                            su5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = su5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            su5Var.f = arrayList2;
                        }
                        arrayList2.add(su5Var2);
                        if (!z) {
                            this.b = su5Var2;
                        }
                    }
                } else if (F == 2) {
                    uec uecVar = (uec) qecVar;
                    boolean contains2 = set2.contains(uecVar.f);
                    String str4 = uecVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            tu5 tu5Var3 = (tu5) arrayList.get(size);
                            if (str4.equals(tu5Var3.a) && tu5Var3.d < 0) {
                                tu5Var = tu5Var3;
                                break;
                            }
                            size--;
                        }
                        if (tu5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (tu5Var.b == charSequence5.length() && (L1 = wuf.L1(tu5Var)) != null) {
                                try {
                                    appendable.append(L1);
                                } catch (IOException e4) {
                                    w5c.m(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (tu5Var.d <= -1) {
                                tu5Var.d = length8;
                            }
                        }
                    } else {
                        su5 su5Var3 = this.b;
                        while (su5Var3 != null && !str4.equals(su5Var3.a) && su5Var3.d <= -1) {
                            su5Var3 = su5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    qec qecVar3 = qecVar;
                    if (this.c) {
                        try {
                            appendable.append(qecVar3.e);
                        } catch (IOException e5) {
                            w5c.m(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                ofe.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = qecVar3.e;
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
                                    ofe.a(appendable, ' ');
                                }
                                ofe.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            ofe.a(appendable, ' ');
                        }
                    }
                }
                qecVar.s();
            } else {
                bfcVar.c.c(bfcVar, bfcVar.a);
            }
        }
    }
}
