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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ux6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public lt5 b = new lt5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public ux6(jsf jsfVar, c5g c5gVar) {
    }

    public static Map a(pcc pccVar) {
        uz uzVar = pccVar.m;
        int i = uzVar.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < uzVar.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = uzVar.c[i2];
            String str2 = uzVar.b[i2];
            if (str == null) {
                str = "";
            }
            tz tzVar = new tz();
            if (str2 == null) {
                nn6.k("Object must not be null");
                return null;
            }
            tzVar.a = str2.trim();
            if (str2.length() == 0) {
                nn6.k("String must not be empty");
                return null;
            }
            tzVar.b = str;
            tzVar.c = uzVar;
            i2++;
            hashMap.put(tzVar.a.toLowerCase(Locale.US), tzVar.b);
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
    
        nhc.n(r0);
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
    
        xce.a(r17, '\n');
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
    
        r12 = jsf.Z1(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [b66] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        kcc kccVar;
        String Z1;
        int length;
        vcc vccVar = new vcc(new qm1(str), new kd8(0));
        while (true) {
            if (vccVar.e) {
                StringBuilder sb = vccVar.g;
                int length2 = sb.length();
                mt5 mt5Var = null;
                kcc kccVar2 = vccVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    vccVar.f = null;
                    kccVar2.e = sb2;
                    kccVar = kccVar2;
                } else {
                    String str2 = vccVar.f;
                    if (str2 != null) {
                        kccVar2.e = str2;
                        vccVar.f = null;
                        kccVar = kccVar2;
                    } else {
                        vccVar.e = false;
                        kccVar = vccVar.d;
                    }
                }
                int i = kccVar.b;
                if (6 == i) {
                    return;
                }
                int F = wz8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    pcc pccVar = (pcc) kccVar;
                    boolean contains = set2.contains(pccVar.f);
                    String str3 = pccVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        mt5 mt5Var2 = new mt5(charSequence.length(), str3, a(pccVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                xce.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || pccVar.l) {
                            String Z12 = jsf.Z1(mt5Var2);
                            if (Z12 != null && Z12.length() > 0) {
                                try {
                                    appendable.append(Z12);
                                } catch (IOException e2) {
                                    nhc.n(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (mt5Var2.d <= -1) {
                                mt5Var2.d = length4;
                            }
                        }
                        arrayList.add(mt5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            xce.a(appendable, '\n');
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
                                xce.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                xce.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(pccVar);
                        lt5 lt5Var = this.b;
                        lt5 lt5Var2 = new lt5(str3, length7, a, lt5Var);
                        boolean z = set3.contains(str3) || pccVar.l;
                        if (z) {
                            String Z13 = jsf.Z1(lt5Var2);
                            if (Z13 != null && Z13.length() > 0) {
                                try {
                                    appendable.append(Z13);
                                } catch (IOException e3) {
                                    nhc.n(e3);
                                    return;
                                }
                            }
                            lt5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = lt5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            lt5Var.f = arrayList2;
                        }
                        arrayList2.add(lt5Var2);
                        if (!z) {
                            this.b = lt5Var2;
                        }
                    }
                } else if (F == 2) {
                    occ occVar = (occ) kccVar;
                    boolean contains2 = set2.contains(occVar.f);
                    String str4 = occVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            mt5 mt5Var3 = (mt5) arrayList.get(size);
                            if (str4.equals(mt5Var3.a) && mt5Var3.d < 0) {
                                mt5Var = mt5Var3;
                                break;
                            }
                            size--;
                        }
                        if (mt5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (mt5Var.b == charSequence5.length() && (Z1 = jsf.Z1(mt5Var)) != null) {
                                try {
                                    appendable.append(Z1);
                                } catch (IOException e4) {
                                    nhc.n(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (mt5Var.d <= -1) {
                                mt5Var.d = length8;
                            }
                        }
                    } else {
                        lt5 lt5Var3 = this.b;
                        while (lt5Var3 != null && !str4.equals(lt5Var3.a) && lt5Var3.d <= -1) {
                            lt5Var3 = lt5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    kcc kccVar3 = kccVar;
                    if (this.c) {
                        try {
                            appendable.append(kccVar3.e);
                        } catch (IOException e5) {
                            nhc.n(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                xce.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = kccVar3.e;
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
                                    xce.a(appendable, ' ');
                                }
                                xce.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            xce.a(appendable, ' ');
                        }
                    }
                }
                kccVar.s();
            } else {
                vccVar.c.c(vccVar, vccVar.a);
            }
        }
    }
}
