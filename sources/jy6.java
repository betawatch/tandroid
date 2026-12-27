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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jy6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public hu5 b = new hu5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public jy6(nch nchVar, gph gphVar) {
    }

    public static Map a(mwd mwdVar) {
        u00 u00Var = mwdVar.m;
        int i = u00Var.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < u00Var.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = u00Var.c[i2];
            String str2 = u00Var.b[i2];
            if (str == null) {
                str = "";
            }
            t00 t00Var = new t00();
            if (str2 == null) {
                no6.j("Object must not be null");
                return null;
            }
            t00Var.a = str2.trim();
            if (str2.length() == 0) {
                no6.j("String must not be empty");
                return null;
            }
            t00Var.b = str;
            t00Var.c = u00Var;
            i2++;
            hashMap.put(t00Var.a.toLowerCase(Locale.US), t00Var.b);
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
    
        mvd.j(r0);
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
    
        cyf.a(r17, '\n');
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
    
        r12 = nch.F1(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [z66] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        hwd hwdVar;
        String F1;
        int length;
        swd swdVar = new swd(new hn1(str), new ud8(0));
        while (true) {
            if (swdVar.e) {
                StringBuilder sb = swdVar.g;
                int length2 = sb.length();
                iu5 iu5Var = null;
                hwd hwdVar2 = swdVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    swdVar.f = null;
                    hwdVar2.e = sb2;
                    hwdVar = hwdVar2;
                } else {
                    String str2 = swdVar.f;
                    if (str2 != null) {
                        hwdVar2.e = str2;
                        swdVar.f = null;
                        hwdVar = hwdVar2;
                    } else {
                        swdVar.e = false;
                        hwdVar = swdVar.d;
                    }
                }
                int i = hwdVar.b;
                if (6 == i) {
                    return;
                }
                int F = g09.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    mwd mwdVar = (mwd) hwdVar;
                    boolean contains = set2.contains(mwdVar.f);
                    String str3 = mwdVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        iu5 iu5Var2 = new iu5(charSequence.length(), str3, a(mwdVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                cyf.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || mwdVar.l) {
                            String F12 = nch.F1(iu5Var2);
                            if (F12 != null && F12.length() > 0) {
                                try {
                                    appendable.append(F12);
                                } catch (IOException e2) {
                                    mvd.j(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (iu5Var2.d <= -1) {
                                iu5Var2.d = length4;
                            }
                        }
                        arrayList.add(iu5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            cyf.a(appendable, '\n');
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
                                cyf.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                cyf.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(mwdVar);
                        hu5 hu5Var = this.b;
                        hu5 hu5Var2 = new hu5(str3, length7, a, hu5Var);
                        boolean z = set3.contains(str3) || mwdVar.l;
                        if (z) {
                            String F13 = nch.F1(hu5Var2);
                            if (F13 != null && F13.length() > 0) {
                                try {
                                    appendable.append(F13);
                                } catch (IOException e3) {
                                    mvd.j(e3);
                                    return;
                                }
                            }
                            hu5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = hu5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            hu5Var.f = arrayList2;
                        }
                        arrayList2.add(hu5Var2);
                        if (!z) {
                            this.b = hu5Var2;
                        }
                    }
                } else if (F == 2) {
                    lwd lwdVar = (lwd) hwdVar;
                    boolean contains2 = set2.contains(lwdVar.f);
                    String str4 = lwdVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            iu5 iu5Var3 = (iu5) arrayList.get(size);
                            if (str4.equals(iu5Var3.a) && iu5Var3.d < 0) {
                                iu5Var = iu5Var3;
                                break;
                            }
                            size--;
                        }
                        if (iu5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (iu5Var.b == charSequence5.length() && (F1 = nch.F1(iu5Var)) != null) {
                                try {
                                    appendable.append(F1);
                                } catch (IOException e4) {
                                    mvd.j(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (iu5Var.d <= -1) {
                                iu5Var.d = length8;
                            }
                        }
                    } else {
                        hu5 hu5Var3 = this.b;
                        while (hu5Var3 != null && !str4.equals(hu5Var3.a) && hu5Var3.d <= -1) {
                            hu5Var3 = hu5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    hwd hwdVar3 = hwdVar;
                    if (this.c) {
                        try {
                            appendable.append(hwdVar3.e);
                        } catch (IOException e5) {
                            mvd.j(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                cyf.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = hwdVar3.e;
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
                                    cyf.a(appendable, ' ');
                                }
                                cyf.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            cyf.a(appendable, ' ');
                        }
                    }
                }
                hwdVar.s();
            } else {
                swdVar.c.c(swdVar, swdVar.a);
            }
        }
    }
}
