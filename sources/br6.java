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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class br6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public tn5 b = new tn5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public br6(cjf cjfVar, pl2 pl2Var) {
    }

    public static Map a(e2c e2cVar) {
        oz ozVar = e2cVar.m;
        int i = ozVar.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < ozVar.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = ozVar.c[i2];
            String str2 = ozVar.b[i2];
            if (str == null) {
                str = "";
            }
            nz nzVar = new nz();
            if (str2 == null) {
                ih6.i("Object must not be null");
                return null;
            }
            nzVar.a = str2.trim();
            if (str2.length() == 0) {
                ih6.i("String must not be empty");
                return null;
            }
            nzVar.b = str;
            nzVar.c = ozVar;
            i2++;
            hashMap.put(nzVar.a.toLowerCase(Locale.US), nzVar.b);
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
    
        xpb.f(r0);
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
    
        g0e.a(r17, '\n');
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
    
        r12 = cjf.y0(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [xz5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        z1c z1cVar;
        String y0;
        int length;
        k2c k2cVar = new k2c(new rl1(str), new p58(0));
        while (true) {
            if (k2cVar.e) {
                StringBuilder sb = k2cVar.g;
                int length2 = sb.length();
                un5 un5Var = null;
                z1c z1cVar2 = k2cVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    k2cVar.f = null;
                    z1cVar2.e = sb2;
                    z1cVar = z1cVar2;
                } else {
                    String str2 = k2cVar.f;
                    if (str2 != null) {
                        z1cVar2.e = str2;
                        k2cVar.f = null;
                        z1cVar = z1cVar2;
                    } else {
                        k2cVar.e = false;
                        z1cVar = k2cVar.d;
                    }
                }
                int i = z1cVar.b;
                if (6 == i) {
                    return;
                }
                int F = zr8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    e2c e2cVar = (e2c) z1cVar;
                    boolean contains = set2.contains(e2cVar.f);
                    String str3 = e2cVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        un5 un5Var2 = new un5(charSequence.length(), str3, a(e2cVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                g0e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || e2cVar.l) {
                            String y02 = cjf.y0(un5Var2);
                            if (y02 != null && y02.length() > 0) {
                                try {
                                    appendable.append(y02);
                                } catch (IOException e2) {
                                    xpb.f(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (un5Var2.d <= -1) {
                                un5Var2.d = length4;
                            }
                        }
                        arrayList.add(un5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            g0e.a(appendable, '\n');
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
                                g0e.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                g0e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(e2cVar);
                        tn5 tn5Var = this.b;
                        tn5 tn5Var2 = new tn5(str3, length7, a, tn5Var);
                        boolean z = set3.contains(str3) || e2cVar.l;
                        if (z) {
                            String y03 = cjf.y0(tn5Var2);
                            if (y03 != null && y03.length() > 0) {
                                try {
                                    appendable.append(y03);
                                } catch (IOException e3) {
                                    xpb.f(e3);
                                    return;
                                }
                            }
                            tn5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = tn5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            tn5Var.f = arrayList2;
                        }
                        arrayList2.add(tn5Var2);
                        if (!z) {
                            this.b = tn5Var2;
                        }
                    }
                } else if (F == 2) {
                    d2c d2cVar = (d2c) z1cVar;
                    boolean contains2 = set2.contains(d2cVar.f);
                    String str4 = d2cVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            un5 un5Var3 = (un5) arrayList.get(size);
                            if (str4.equals(un5Var3.a) && un5Var3.d < 0) {
                                un5Var = un5Var3;
                                break;
                            }
                            size--;
                        }
                        if (un5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (un5Var.b == charSequence5.length() && (y0 = cjf.y0(un5Var)) != null) {
                                try {
                                    appendable.append(y0);
                                } catch (IOException e4) {
                                    xpb.f(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (un5Var.d <= -1) {
                                un5Var.d = length8;
                            }
                        }
                    } else {
                        tn5 tn5Var3 = this.b;
                        while (tn5Var3 != null && !str4.equals(tn5Var3.a) && tn5Var3.d <= -1) {
                            tn5Var3 = tn5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    z1c z1cVar3 = z1cVar;
                    if (this.c) {
                        try {
                            appendable.append(z1cVar3.e);
                        } catch (IOException e5) {
                            xpb.f(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                g0e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = z1cVar3.e;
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
                                    g0e.a(appendable, ' ');
                                }
                                g0e.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            g0e.a(appendable, ' ');
                        }
                    }
                }
                z1cVar.s();
            } else {
                k2cVar.c.c(k2cVar, k2cVar.a);
            }
        }
    }
}
