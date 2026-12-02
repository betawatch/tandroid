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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ko6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public hl5 b = new hl5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public ko6(xff xffVar, tk2 tk2Var) {
    }

    public static Map a(bzb bzbVar) {
        ry ryVar = bzbVar.m;
        int i = ryVar.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < ryVar.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = ryVar.c[i2];
            String str2 = ryVar.b[i2];
            if (str == null) {
                str = "";
            }
            qy qyVar = new qy();
            if (str2 == null) {
                te6.i("Object must not be null");
                return null;
            }
            qyVar.a = str2.trim();
            if (str2.length() == 0) {
                te6.i("String must not be empty");
                return null;
            }
            qyVar.b = str;
            qyVar.c = ryVar;
            i2++;
            hashMap.put(qyVar.a.toLowerCase(Locale.US), qyVar.b);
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
    
        rmb.h(r0);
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
    
        bxd.a(r17, '\n');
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
    
        r12 = xff.z0(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kx5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        wyb wybVar;
        String z0;
        int length;
        hzb hzbVar = new hzb(new wk1(str), new o28(0));
        while (true) {
            if (hzbVar.e) {
                StringBuilder sb = hzbVar.g;
                int length2 = sb.length();
                il5 il5Var = null;
                wyb wybVar2 = hzbVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    hzbVar.f = null;
                    wybVar2.e = sb2;
                    wybVar = wybVar2;
                } else {
                    String str2 = hzbVar.f;
                    if (str2 != null) {
                        wybVar2.e = str2;
                        hzbVar.f = null;
                        wybVar = wybVar2;
                    } else {
                        hzbVar.e = false;
                        wybVar = hzbVar.d;
                    }
                }
                int i = wybVar.b;
                if (6 == i) {
                    return;
                }
                int F = zo8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    bzb bzbVar = (bzb) wybVar;
                    boolean contains = set2.contains(bzbVar.f);
                    String str3 = bzbVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        il5 il5Var2 = new il5(charSequence.length(), str3, a(bzbVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                bxd.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || bzbVar.l) {
                            String z02 = xff.z0(il5Var2);
                            if (z02 != null && z02.length() > 0) {
                                try {
                                    appendable.append(z02);
                                } catch (IOException e2) {
                                    rmb.h(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (il5Var2.d <= -1) {
                                il5Var2.d = length4;
                            }
                        }
                        arrayList.add(il5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            bxd.a(appendable, '\n');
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
                                bxd.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                bxd.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(bzbVar);
                        hl5 hl5Var = this.b;
                        hl5 hl5Var2 = new hl5(str3, length7, a, hl5Var);
                        boolean z = set3.contains(str3) || bzbVar.l;
                        if (z) {
                            String z03 = xff.z0(hl5Var2);
                            if (z03 != null && z03.length() > 0) {
                                try {
                                    appendable.append(z03);
                                } catch (IOException e3) {
                                    rmb.h(e3);
                                    return;
                                }
                            }
                            hl5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = hl5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            hl5Var.f = arrayList2;
                        }
                        arrayList2.add(hl5Var2);
                        if (!z) {
                            this.b = hl5Var2;
                        }
                    }
                } else if (F == 2) {
                    azb azbVar = (azb) wybVar;
                    boolean contains2 = set2.contains(azbVar.f);
                    String str4 = azbVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            il5 il5Var3 = (il5) arrayList.get(size);
                            if (str4.equals(il5Var3.a) && il5Var3.d < 0) {
                                il5Var = il5Var3;
                                break;
                            }
                            size--;
                        }
                        if (il5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (il5Var.b == charSequence5.length() && (z0 = xff.z0(il5Var)) != null) {
                                try {
                                    appendable.append(z0);
                                } catch (IOException e4) {
                                    rmb.h(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (il5Var.d <= -1) {
                                il5Var.d = length8;
                            }
                        }
                    } else {
                        hl5 hl5Var3 = this.b;
                        while (hl5Var3 != null && !str4.equals(hl5Var3.a) && hl5Var3.d <= -1) {
                            hl5Var3 = hl5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    wyb wybVar3 = wybVar;
                    if (this.c) {
                        try {
                            appendable.append(wybVar3.e);
                        } catch (IOException e5) {
                            rmb.h(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                bxd.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = wybVar3.e;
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
                                    bxd.a(appendable, ' ');
                                }
                                bxd.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            bxd.a(appendable, ' ');
                        }
                    }
                }
                wybVar.s();
            } else {
                hzbVar.c.c(hzbVar, hzbVar.a);
            }
        }
    }
}
