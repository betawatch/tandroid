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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class py6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public ou5 b = new ou5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public py6(ntf ntfVar, f6g f6gVar) {
    }

    public static Map a(ldc ldcVar) {
        w00 w00Var = ldcVar.m;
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
                to6.k("Object must not be null");
                return null;
            }
            v00Var.a = str2.trim();
            if (str2.length() == 0) {
                to6.k("String must not be empty");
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
    
        qac.k(r0);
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
    
        gee.a(r17, '\n');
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
    
        r12 = ntf.L1(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [g76] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        gdc gdcVar;
        String L1;
        int length;
        rdc rdcVar = new rdc(new mn1(str), new zd8(0));
        while (true) {
            if (rdcVar.e) {
                StringBuilder sb = rdcVar.g;
                int length2 = sb.length();
                pu5 pu5Var = null;
                gdc gdcVar2 = rdcVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    rdcVar.f = null;
                    gdcVar2.e = sb2;
                    gdcVar = gdcVar2;
                } else {
                    String str2 = rdcVar.f;
                    if (str2 != null) {
                        gdcVar2.e = str2;
                        rdcVar.f = null;
                        gdcVar = gdcVar2;
                    } else {
                        rdcVar.e = false;
                        gdcVar = rdcVar.d;
                    }
                }
                int i = gdcVar.b;
                if (6 == i) {
                    return;
                }
                int F = k09.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    ldc ldcVar = (ldc) gdcVar;
                    boolean contains = set2.contains(ldcVar.f);
                    String str3 = ldcVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        pu5 pu5Var2 = new pu5(charSequence.length(), str3, a(ldcVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                gee.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || ldcVar.l) {
                            String L12 = ntf.L1(pu5Var2);
                            if (L12 != null && L12.length() > 0) {
                                try {
                                    appendable.append(L12);
                                } catch (IOException e2) {
                                    qac.k(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (pu5Var2.d <= -1) {
                                pu5Var2.d = length4;
                            }
                        }
                        arrayList.add(pu5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            gee.a(appendable, '\n');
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
                                gee.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                gee.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(ldcVar);
                        ou5 ou5Var = this.b;
                        ou5 ou5Var2 = new ou5(str3, length7, a, ou5Var);
                        boolean z = set3.contains(str3) || ldcVar.l;
                        if (z) {
                            String L13 = ntf.L1(ou5Var2);
                            if (L13 != null && L13.length() > 0) {
                                try {
                                    appendable.append(L13);
                                } catch (IOException e3) {
                                    qac.k(e3);
                                    return;
                                }
                            }
                            ou5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = ou5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            ou5Var.f = arrayList2;
                        }
                        arrayList2.add(ou5Var2);
                        if (!z) {
                            this.b = ou5Var2;
                        }
                    }
                } else if (F == 2) {
                    kdc kdcVar = (kdc) gdcVar;
                    boolean contains2 = set2.contains(kdcVar.f);
                    String str4 = kdcVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            pu5 pu5Var3 = (pu5) arrayList.get(size);
                            if (str4.equals(pu5Var3.a) && pu5Var3.d < 0) {
                                pu5Var = pu5Var3;
                                break;
                            }
                            size--;
                        }
                        if (pu5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (pu5Var.b == charSequence5.length() && (L1 = ntf.L1(pu5Var)) != null) {
                                try {
                                    appendable.append(L1);
                                } catch (IOException e4) {
                                    qac.k(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (pu5Var.d <= -1) {
                                pu5Var.d = length8;
                            }
                        }
                    } else {
                        ou5 ou5Var3 = this.b;
                        while (ou5Var3 != null && !str4.equals(ou5Var3.a) && ou5Var3.d <= -1) {
                            ou5Var3 = ou5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    gdc gdcVar3 = gdcVar;
                    if (this.c) {
                        try {
                            appendable.append(gdcVar3.e);
                        } catch (IOException e5) {
                            qac.k(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                gee.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = gdcVar3.e;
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
                                    gee.a(appendable, ' ');
                                }
                                gee.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            gee.a(appendable, ' ');
                        }
                    }
                }
                gdcVar.s();
            } else {
                rdcVar.c.c(rdcVar, rdcVar.a);
            }
        }
    }
}
