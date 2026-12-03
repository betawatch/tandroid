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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dp6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public bm5 b = new bm5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public dp6(wgf wgfVar, gl2 gl2Var) {
    }

    public static Map a(tzb tzbVar) {
        ez ezVar = tzbVar.m;
        int i = ezVar.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < ezVar.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = ezVar.c[i2];
            String str2 = ezVar.b[i2];
            if (str == null) {
                str = "";
            }
            dz dzVar = new dz();
            if (str2 == null) {
                nf6.i("Object must not be null");
                return null;
            }
            dzVar.a = str2.trim();
            if (str2.length() == 0) {
                nf6.i("String must not be empty");
                return null;
            }
            dzVar.b = str;
            dzVar.c = ezVar;
            i2++;
            hashMap.put(dzVar.a.toLowerCase(Locale.US), dzVar.b);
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
    
        jnb.h(r0);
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
    
        ayd.a(r17, '\n');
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
    
        r12 = wgf.B0(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ey5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        ozb ozbVar;
        String B0;
        int length;
        zzb zzbVar = new zzb(new jl1(str), new d38(0));
        while (true) {
            if (zzbVar.e) {
                StringBuilder sb = zzbVar.g;
                int length2 = sb.length();
                cm5 cm5Var = null;
                ozb ozbVar2 = zzbVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    zzbVar.f = null;
                    ozbVar2.e = sb2;
                    ozbVar = ozbVar2;
                } else {
                    String str2 = zzbVar.f;
                    if (str2 != null) {
                        ozbVar2.e = str2;
                        zzbVar.f = null;
                        ozbVar = ozbVar2;
                    } else {
                        zzbVar.e = false;
                        ozbVar = zzbVar.d;
                    }
                }
                int i = ozbVar.b;
                if (6 == i) {
                    return;
                }
                int F = np8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    tzb tzbVar = (tzb) ozbVar;
                    boolean contains = set2.contains(tzbVar.f);
                    String str3 = tzbVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        cm5 cm5Var2 = new cm5(charSequence.length(), str3, a(tzbVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                ayd.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || tzbVar.l) {
                            String B02 = wgf.B0(cm5Var2);
                            if (B02 != null && B02.length() > 0) {
                                try {
                                    appendable.append(B02);
                                } catch (IOException e2) {
                                    jnb.h(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (cm5Var2.d <= -1) {
                                cm5Var2.d = length4;
                            }
                        }
                        arrayList.add(cm5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            ayd.a(appendable, '\n');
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
                                ayd.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                ayd.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(tzbVar);
                        bm5 bm5Var = this.b;
                        bm5 bm5Var2 = new bm5(str3, length7, a, bm5Var);
                        boolean z = set3.contains(str3) || tzbVar.l;
                        if (z) {
                            String B03 = wgf.B0(bm5Var2);
                            if (B03 != null && B03.length() > 0) {
                                try {
                                    appendable.append(B03);
                                } catch (IOException e3) {
                                    jnb.h(e3);
                                    return;
                                }
                            }
                            bm5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = bm5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            bm5Var.f = arrayList2;
                        }
                        arrayList2.add(bm5Var2);
                        if (!z) {
                            this.b = bm5Var2;
                        }
                    }
                } else if (F == 2) {
                    szb szbVar = (szb) ozbVar;
                    boolean contains2 = set2.contains(szbVar.f);
                    String str4 = szbVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            cm5 cm5Var3 = (cm5) arrayList.get(size);
                            if (str4.equals(cm5Var3.a) && cm5Var3.d < 0) {
                                cm5Var = cm5Var3;
                                break;
                            }
                            size--;
                        }
                        if (cm5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (cm5Var.b == charSequence5.length() && (B0 = wgf.B0(cm5Var)) != null) {
                                try {
                                    appendable.append(B0);
                                } catch (IOException e4) {
                                    jnb.h(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (cm5Var.d <= -1) {
                                cm5Var.d = length8;
                            }
                        }
                    } else {
                        bm5 bm5Var3 = this.b;
                        while (bm5Var3 != null && !str4.equals(bm5Var3.a) && bm5Var3.d <= -1) {
                            bm5Var3 = bm5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    ozb ozbVar3 = ozbVar;
                    if (this.c) {
                        try {
                            appendable.append(ozbVar3.e);
                        } catch (IOException e5) {
                            jnb.h(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                ayd.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = ozbVar3.e;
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
                                    ayd.a(appendable, ' ');
                                }
                                ayd.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            ayd.a(appendable, ' ');
                        }
                    }
                }
                ozbVar.s();
            } else {
                zzbVar.c.c(zzbVar, zzbVar.a);
            }
        }
    }
}
