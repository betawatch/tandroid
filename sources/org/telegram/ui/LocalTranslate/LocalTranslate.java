package org.telegram.ui.LocalTranslate;

import android.app.Dialog;
import android.text.TextUtils;
import java.lang.Character;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Locale;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class LocalTranslate {
    public static int a = -1;
    public static Thread c;
    public static long d;
    public static long e;
    public static String f;
    public static boolean g;
    public static cd1 j;
    public static long l;
    public static final LinkedList b = new LinkedList();
    public static final LinkedHashSet h = new LinkedHashSet();
    public static final ArrayList i = new ArrayList();
    public static final yn3 k = new yn3((byte) 23);

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (str == null || "core".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(95);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        String[] strArr = xc6.a;
        for (int i2 = 0; i2 < 82; i2++) {
            if (strArr[i2].equals(str)) {
                linkedHashSet.add(str);
                return;
            }
        }
    }

    public static void b(qjf qjfVar, String str) {
        if (TextUtils.isEmpty(str)) {
            qjfVar.a(null, Float.valueOf(0.0f));
        } else {
            q06.c(str, new ju3(str, qjfVar, (byte) 22), new lc6(qjfVar), false);
        }
    }

    public static String c(LinkedHashSet linkedHashSet) {
        StringBuilder sb = new StringBuilder();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(qaf.B0(qaf.H0(str, null, null)));
        }
        return md6.a0(null, null, linkedHashSet.size() > 1 ? 2131744090 : 2131744091, sb.toString());
    }

    public static void d(String str, String str2, Runnable runnable, Runnable runnable2) {
        String i2 = i(str);
        String i3 = i(str2);
        if (i2 == null || i3 == null) {
            runnable2.run();
            return;
        }
        String[] o = xc6.o(i2, i3);
        if (xc6.b(o)) {
            runnable.run();
            return;
        }
        if (xc6.e()) {
            LinkedHashSet linkedHashSet = h;
            boolean isEmpty = linkedHashSet.isEmpty();
            linkedHashSet.addAll(Arrays.asList(xc6.l(o)));
            i.add(new qc6(o, runnable, runnable2));
            if (isEmpty) {
                xc6.a(k);
            }
            xc6.g(o, new rn0((byte) 17));
            n();
            return;
        }
        runnable2.run();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - l >= 3000) {
            l = currentTimeMillis;
            e T = LaunchActivity.T();
            if (T != null) {
                boolean b2 = xc6.b(xc6.s(i2));
                boolean b3 = xc6.b(xc6.u(i3));
                if (T instanceof yte) {
                    yte yteVar = (yte) T;
                    if (b2) {
                        i2 = null;
                    }
                    yteVar.h = i2;
                    yteVar.j0();
                    if (b3) {
                        return;
                    }
                    T.presentFragment(new icf(i3));
                    return;
                }
                yte yteVar2 = new yte();
                if (!b2) {
                    yteVar2.h = i2;
                    yteVar2.j0();
                }
                if (b3) {
                    T.presentFragment(yteVar2);
                } else {
                    T.presentFragment(yteVar2, false, true);
                    pm.i3(new y06(yteVar2, i3, (byte) 23), 50L);
                }
            }
        }
    }

    public static void e() {
        long j2 = e;
        if (j2 != 0) {
            nativeFree(j2);
        }
        long j3 = d;
        if (j3 != 0) {
            nativeCoreFree(j3);
        }
        d = 0L;
        e = 0L;
        f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r4 != java.lang.Character.UnicodeBlock.KATAKANA) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(int i2, String str) {
        if (i2 <= 0 || i2 > str.length()) {
            return false;
        }
        int i3 = i2 - 1;
        char charAt = str.charAt(i3);
        boolean isWhitespace = Character.isWhitespace(charAt);
        if (!isWhitespace) {
            if (i2 < str.length()) {
                Character.UnicodeBlock of = Character.UnicodeBlock.of(charAt);
                if (!Character.isIdeographic(charAt)) {
                    if (of != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) {
                        if (of != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                            if (of != Character.UnicodeBlock.HIRAGANA) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str.lastIndexOf(60, i3) > str.lastIndexOf(62, i3)) {
            return false;
        }
        if (isWhitespace) {
            return true;
        }
        char charAt2 = str.charAt(i2);
        return !("，。、；：？！）」』】〉》〕〗〙〛”’・ー…‥〜～％,.;:?!)]}>%".indexOf(charAt2) >= 0 || Character.isWhitespace(charAt2));
    }

    public static boolean g() {
        return h() && rd7.g1().getBoolean("translate_on_device", false);
    }

    public static boolean h() {
        int i2 = a;
        if (i2 < 0) {
            try {
                i2 = nativeVersion();
                a = i2;
            } catch (Throwable unused) {
                a = 0;
                i2 = 0;
            }
        }
        return i2 > 0;
    }

    public static String i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArr = xc6.a;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String replace = str.toLowerCase(Locale.ROOT).replace('_', '-');
        HashMap hashMap = xc6.b;
        String str2 = (String) hashMap.get(replace);
        if (str2 != null) {
            return str2;
        }
        int indexOf = replace.indexOf(45);
        if (indexOf > 0) {
            replace = replace.substring(0, indexOf);
        }
        String str3 = (String) hashMap.get(replace);
        if (str3 != null) {
            replace = str3;
        }
        String[] strArr2 = xc6.a;
        for (int i2 = 0; i2 < 82; i2++) {
            if (strArr2[i2].equals(replace)) {
                return replace;
            }
        }
        return null;
    }

    public static void j() {
        LinkedList linkedList = b;
        synchronized (linkedList) {
            g = true;
            if (c == null) {
                e();
                g = false;
            } else {
                linkedList.notifyAll();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x005b, code lost:
    
        if (r7 != 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String k(oc6 oc6Var) {
        String str;
        byte[] nativeStreamNext;
        String str2 = oc6Var.a;
        if (str2 != null && (str = oc6Var.b) != null) {
            if (str2.equals(str)) {
                return oc6Var.c;
            }
            String str3 = oc6Var.a;
            String str4 = oc6Var.b;
            String s = vd4.s(str3, ">", str4);
            long j2 = 0;
            if (!s.equals(f) || e == 0) {
                if (xc6.b(xc6.o(str3, str4))) {
                    long j3 = e;
                    if (j3 != 0) {
                        nativeFree(j3);
                        e = 0L;
                        f = null;
                    }
                    if (d == 0) {
                        long nativeCoreLoad = nativeCoreLoad(xc6.h("core").getAbsolutePath());
                        d = nativeCoreLoad;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long nativeLoad = nativeLoad(d, xc6.h(str3).getAbsolutePath(), xc6.h(str3 + "_in").getAbsolutePath(), xc6.h(str4).getAbsolutePath(), xc6.h(str4 + "_out").getAbsolutePath());
                    e = nativeLoad;
                    if (nativeLoad != 0) {
                        f = s;
                        StringBuilder p = qm8.p("LocalTranslate: ", s, " loaded in ");
                        p.append(System.currentTimeMillis() - currentTimeMillis);
                        p.append(" ms");
                        xc4.b(p.toString());
                    }
                }
            }
            try {
                long nativeStreamNew = nativeStreamNew(e, oc6Var.c.getBytes(StandardCharsets.UTF_8), true, 4, oc6Var.d);
                String str5 = "";
                if (nativeStreamNew != 0) {
                    while (!oc6Var.f && (nativeStreamNext = nativeStreamNext(nativeStreamNew)) != null) {
                        try {
                            str5 = new String(nativeStreamNext, StandardCharsets.UTF_8);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (currentTimeMillis2 - j2 >= 70) {
                                pm.h3(new kc6(oc6Var, str5, (byte) 0));
                                j2 = currentTimeMillis2;
                            }
                        } catch (Throwable th) {
                            nativeStreamFree(nativeStreamNew);
                            throw th;
                        }
                    }
                    nativeStreamFree(nativeStreamNew);
                    if (!oc6Var.f) {
                        return str5;
                    }
                } else if (TextUtils.isEmpty(oc6Var.c.trim())) {
                    return "";
                }
            } catch (Throwable th2) {
                xc4.g(th2, true);
            }
        }
        return null;
    }

    public static rw5 l(String str, String str2, String str3, boolean z, mc6 mc6Var) {
        xc6.q();
        oc6 oc6Var = new oc6(i(str), i(str2), str3, mc6Var);
        LinkedList linkedList = b;
        synchronized (linkedList) {
            if (z) {
                linkedList.addFirst(oc6Var);
            } else {
                linkedList.addLast(oc6Var);
            }
            if (c == null) {
                Thread thread = new Thread(new yn3((byte) 25), "LocalTranslate");
                c = thread;
                thread.setPriority(5);
                c.start();
            }
            linkedList.notifyAll();
        }
        return new rw5(oc6Var, (byte) 12);
    }

    public static y06 m(h1d h1dVar, String str, String str2, boolean z, pc6 pc6Var) {
        ArrayList arrayList = new ArrayList();
        String n = d3i.n(h1dVar.text, h1dVar.entities, arrayList);
        String i2 = i(str);
        String i3 = i(str2);
        nc6 nc6Var = new nc6(h1dVar, arrayList, i2, i3, pc6Var);
        return new y06(nc6Var, l(i2, i3, n, z, new cu3(nc6Var, pc6Var, false, (byte) 16)), (byte) 24);
    }

    public static void n() {
        LinkedHashSet linkedHashSet = h;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
        if (xc6.d(strArr)) {
            cd1 cd1Var = j;
            if (cd1Var == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                yn3 yn3Var = new yn3((byte) 24);
                Dialog visibleDialog = T.getVisibleDialog();
                if ((visibleDialog instanceof ny0) && visibleDialog.isShowing()) {
                    ny0 ny0Var = (ny0) visibleDialog;
                    if (ny0Var.H != null) {
                        cd1 cd1Var2 = new cd1(ny0Var.getContext(), ny0Var.H, T.getResourceProvider(), null, yn3Var);
                        cd1Var2.b = false;
                        j = cd1Var2;
                        cd1Var = cd1Var2;
                    }
                }
                cd1 cd1Var3 = new cd1(T, null, yn3Var);
                j = cd1Var3;
                cd1Var = cd1Var3;
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (String str : strArr) {
                a(linkedHashSet2, str);
            }
            if (linkedHashSet2.isEmpty()) {
                ArrayList arrayList = i;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    for (String str2 : ((qc6) obj).a) {
                        a(linkedHashSet2, str2);
                    }
                }
            }
            String c2 = c(linkedHashSet2);
            cd1Var.g = c2;
            q31 q31Var = (q31) cd1Var.i;
            if (q31Var != null) {
                q31Var.setMultilineTitle(c2);
            }
            long[] p = xc6.p(strArr);
            j.f(p[0], p[1], true);
        }
    }

    private static native void nativeCoreFree(long j2);

    private static native long nativeCoreLoad(String str);

    private static native void nativeFree(long j2);

    private static native long nativeLoad(long j2, String str, String str2, String str3, String str4);

    private static native void nativeStreamFree(long j2);

    private static native long nativeStreamNew(long j2, byte[] bArr, boolean z, int i2, int i3);

    private static native byte[] nativeStreamNext(long j2);

    private static native int nativeVersion();
}
