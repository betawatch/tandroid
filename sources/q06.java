// default package

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class q06 {
    public static final Pattern a = Pattern.compile("(?:\\b[a-zA-Z][a-zA-Z0-9+.\\-]*://|\\bwww\\.)\\S+|(?<![\\p{L}\\p{N}_])@[a-zA-Z0-9_]+");

    public static void a(String str, p06 p06Var, o06 o06Var) {
        b(str, p06Var, o06Var, false);
    }

    public static void b(String str, p06 p06Var, o06 o06Var, boolean z) {
        if (z) {
            try {
                ih7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, p06Var, o06Var, true);
                    return;
                } else {
                    o06Var.k(e);
                    xc4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                o06Var.k(e2);
                xc4.g(e2, true);
                return;
            } catch (Throwable th) {
                o06Var.k(null);
                xc4.g(th, false);
                return;
            }
        }
        d2i.a().d(str).addOnSuccessListener(new ix4((Object) p06Var, (byte) 24)).addOnFailureListener(new ix4((Object) o06Var, (byte) 25));
    }

    public static void c(String str, ju3 ju3Var, lc6 lc6Var, boolean z) {
        if (z) {
            try {
                ih7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    c(str, ju3Var, lc6Var, true);
                    return;
                } else {
                    lc6Var.k(e);
                    xc4.g(e, false);
                    return;
                }
            } catch (Throwable th) {
                lc6Var.k(th instanceof Exception ? th : null);
                xc4.g(th, false);
                return;
            }
        }
        d2i.a().e(str).addOnSuccessListener(new ix4((Object) ju3Var, (byte) 26)).addOnFailureListener(new ix4((Object) lc6Var, (byte) 27));
    }

    public static String d(String str, ArrayList arrayList) {
        int i;
        if (str == null || str.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str);
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wcc wccVar = (wcc) arrayList.get(i2);
                if ((wccVar instanceof ydc) || (wccVar instanceof ndc) || (wccVar instanceof jdc) || (wccVar instanceof qdc) || (wccVar instanceof cdc) || (wccVar instanceof ddc) || (wccVar instanceof ycc) || (wccVar instanceof fdc)) {
                    int min = Math.min(sb.length(), wccVar.offset + wccVar.length);
                    for (int max = Math.max(0, wccVar.offset); max < min; max++) {
                        sb.setCharAt(max, ' ');
                    }
                }
            }
        }
        String replaceAll = a.matcher(sb).replaceAll(" ");
        StringBuilder sb2 = new StringBuilder(replaceAll.length());
        int i3 = 0;
        boolean z = false;
        while (i3 < replaceAll.length()) {
            int codePointAt = replaceAll.codePointAt(i3);
            int charCount = Character.charCount(codePointAt);
            int type = Character.getType(codePointAt);
            boolean z2 = type == 6 || type == 8;
            boolean z3 = codePointAt == 39 || codePointAt == 8217 || codePointAt == 700 || codePointAt == 45 || codePointAt == 8204 || codePointAt == 8205;
            if (Character.isLetter(codePointAt) && codePointAt != 8505 && codePointAt != 700) {
                if (!z && sb2.length() > 0) {
                    sb2.append(' ');
                }
                sb2.appendCodePoint(codePointAt);
                z = true;
            } else if (z && (z2 || (z3 && (i = i3 + charCount) < replaceAll.length() && Character.isLetter(replaceAll.codePointAt(i))))) {
                sb2.appendCodePoint(codePointAt);
            } else {
                z = false;
            }
            i3 += charCount;
        }
        return sb2.toString();
    }
}
