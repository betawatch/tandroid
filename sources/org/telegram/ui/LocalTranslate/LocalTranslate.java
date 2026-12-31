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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class LocalTranslate {
    public static int a = -1;
    public static Thread c;
    public static long d;
    public static long e;
    public static String f;
    public static boolean g;
    public static id1 j;
    public static long l;
    public static final LinkedList b = new LinkedList();
    public static final LinkedHashSet h = new LinkedHashSet();
    public static final ArrayList i = new ArrayList();
    public static final hp3 k = new hp3((byte) 23);

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (str == null || "core".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(95);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        String[] strArr = cf6.a;
        for (int i2 = 0; i2 < 82; i2++) {
            if (strArr[i2].equals(str)) {
                linkedHashSet.add(str);
                return;
            }
        }
    }

    public static void b(rjf rjfVar, String str) {
        if (TextUtils.isEmpty(str)) {
            rjfVar.a(null, Float.valueOf(0.0f));
        } else {
            t26.c(str, new sv3(str, rjfVar, (byte) 22), new ne6(rjfVar), false);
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
            sb.append(paf.A0(paf.H0(str, null, null)));
        }
        return rf6.a0(null, null, linkedHashSet.size() > 1 ? 2131744125 : 2131744126, sb.toString());
    }

    public static void d(String str, String str2, Runnable runnable, Runnable runnable2) {
        String i2 = i(str);
        String i3 = i(str2);
        if (i2 == null || i3 == null) {
            runnable2.run();
            return;
        }
        String[] o = cf6.o(i2, i3);
        if (cf6.b(o)) {
            runnable.run();
            return;
        }
        if (cf6.e()) {
            LinkedHashSet linkedHashSet = h;
            boolean isEmpty = linkedHashSet.isEmpty();
            linkedHashSet.addAll(Arrays.asList(cf6.l(o)));
            i.add(new te6(o, runnable, runnable2));
            if (isEmpty) {
                cf6.a(k);
            }
            cf6.g(o, new un0((byte) 17));
            n();
            return;
        }
        runnable2.run();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - l >= 3000) {
            l = currentTimeMillis;
            e T = LaunchActivity.T();
            if (T != null) {
                boolean b2 = cf6.b(cf6.s(i2));
                boolean b3 = cf6.b(cf6.u(i3));
                if (T instanceof ute) {
                    ute uteVar = (ute) T;
                    if (b2) {
                        i2 = null;
                    }
                    uteVar.h = i2;
                    uteVar.k0();
                    if (b3) {
                        return;
                    }
                    T.presentFragment(new hcf(i3));
                    return;
                }
                ute uteVar2 = new ute();
                if (!b2) {
                    uteVar2.h = i2;
                    uteVar2.k0();
                }
                if (b3) {
                    T.presentFragment(uteVar2);
                } else {
                    T.presentFragment(uteVar2, false, true);
                    pm.i3(new b36(uteVar2, i3, (byte) 23), 50L);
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
        return h() && gg7.g1().getBoolean("translate_on_device", false);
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
        String[] strArr = cf6.a;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String replace = str.toLowerCase(Locale.ROOT).replace('_', '-');
        HashMap hashMap = cf6.b;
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
        String[] strArr2 = cf6.a;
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
    public static String k(re6 re6Var) {
        String str;
        byte[] nativeStreamNext;
        String str2 = re6Var.a;
        if (str2 != null && (str = re6Var.b) != null) {
            if (str2.equals(str)) {
                return re6Var.c;
            }
            String str3 = re6Var.a;
            String str4 = re6Var.b;
            String s = of4.s(str3, ">", str4);
            long j2 = 0;
            if (!s.equals(f) || e == 0) {
                if (cf6.b(cf6.o(str3, str4))) {
                    long j3 = e;
                    if (j3 != 0) {
                        nativeFree(j3);
                        e = 0L;
                        f = null;
                    }
                    if (d == 0) {
                        long nativeCoreLoad = nativeCoreLoad(cf6.h("core").getAbsolutePath());
                        d = nativeCoreLoad;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long nativeLoad = nativeLoad(d, cf6.h(str3).getAbsolutePath(), cf6.h(str3 + "_in").getAbsolutePath(), cf6.h(str4).getAbsolutePath(), cf6.h(str4 + "_out").getAbsolutePath());
                    e = nativeLoad;
                    if (nativeLoad != 0) {
                        f = s;
                        StringBuilder p = qp8.p("LocalTranslate: ", s, " loaded in ");
                        p.append(System.currentTimeMillis() - currentTimeMillis);
                        p.append(" ms");
                        qe4.b(p.toString());
                    }
                }
            }
            try {
                long nativeStreamNew = nativeStreamNew(e, re6Var.c.getBytes(StandardCharsets.UTF_8), true, 4, re6Var.d);
                String str5 = "";
                if (nativeStreamNew != 0) {
                    while (!re6Var.f && (nativeStreamNext = nativeStreamNext(nativeStreamNew)) != null) {
                        try {
                            str5 = new String(nativeStreamNext, StandardCharsets.UTF_8);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (currentTimeMillis2 - j2 >= 70) {
                                pm.h3(new me6(re6Var, str5, (byte) 0));
                                j2 = currentTimeMillis2;
                            }
                        } catch (Throwable th) {
                            nativeStreamFree(nativeStreamNew);
                            throw th;
                        }
                    }
                    nativeStreamFree(nativeStreamNew);
                    if (!re6Var.f) {
                        return str5;
                    }
                } else if (TextUtils.isEmpty(re6Var.c.trim())) {
                    return "";
                }
            } catch (Throwable th2) {
                qe4.g(th2, true);
            }
        }
        return null;
    }

    public static zv5 l(String str, String str2, String str3, boolean z, pe6 pe6Var) {
        cf6.q();
        re6 re6Var = new re6(i(str), i(str2), str3, pe6Var);
        LinkedList linkedList = b;
        synchronized (linkedList) {
            if (z) {
                linkedList.addFirst(re6Var);
            } else {
                linkedList.addLast(re6Var);
            }
            if (c == null) {
                Thread thread = new Thread(new hp3((byte) 25), "LocalTranslate");
                c = thread;
                thread.setPriority(5);
                c.start();
            }
            linkedList.notifyAll();
        }
        return new zv5(re6Var, (byte) 13);
    }

    public static b36 m(TLRPC.TL_textWithEntities tL_textWithEntities, String str, String str2, boolean z, se6 se6Var) {
        ArrayList arrayList = new ArrayList();
        String n = ye6.n(tL_textWithEntities.text, tL_textWithEntities.entities, arrayList);
        String i2 = i(str);
        String i3 = i(str2);
        qe6 qe6Var = new qe6(tL_textWithEntities, arrayList, i2, i3, se6Var);
        return new b36(qe6Var, l(i2, i3, n, z, new oe6(qe6Var, se6Var)), (byte) 24);
    }

    public static void n() {
        LinkedHashSet linkedHashSet = h;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
        if (cf6.d(strArr)) {
            id1 id1Var = j;
            if (id1Var == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                hp3 hp3Var = new hp3((byte) 24);
                Dialog visibleDialog = T.getVisibleDialog();
                if ((visibleDialog instanceof sy0) && visibleDialog.isShowing()) {
                    sy0 sy0Var = (sy0) visibleDialog;
                    if (sy0Var.H != null) {
                        id1 id1Var2 = new id1(sy0Var.getContext(), sy0Var.H, T.getResourceProvider(), null, hp3Var);
                        id1Var2.b = false;
                        j = id1Var2;
                        id1Var = id1Var2;
                    }
                }
                id1 id1Var3 = new id1(T, null, hp3Var);
                j = id1Var3;
                id1Var = id1Var3;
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
                    for (String str2 : ((te6) obj).a) {
                        a(linkedHashSet2, str2);
                    }
                }
            }
            String c2 = c(linkedHashSet2);
            id1Var.g = c2;
            w31 w31Var = (w31) id1Var.i;
            if (w31Var != null) {
                w31Var.setMultilineTitle(c2);
            }
            long[] p = cf6.p(strArr);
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
