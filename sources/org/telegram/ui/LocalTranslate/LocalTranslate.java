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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class LocalTranslate {
    public static int a = -1;
    public static Thread c;
    public static long d;
    public static long e;
    public static String f;
    public static boolean g;
    public static xd1 j;
    public static long l;
    public static final LinkedList b = new LinkedList();
    public static final LinkedHashSet h = new LinkedHashSet();
    public static final ArrayList i = new ArrayList();
    public static final xq3 k = new xq3((byte) 23);

    public static void a(LinkedHashSet linkedHashSet, String str) {
        if (str == null || "core".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(95);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        String[] strArr = qi6.a;
        for (int i2 = 0; i2 < 82; i2++) {
            if (strArr[i2].equals(str)) {
                linkedHashSet.add(str);
                return;
            }
        }
    }

    public static void b(nbf nbfVar, String str) {
        if (TextUtils.isEmpty(str)) {
            nbfVar.a(null, Float.valueOf(0.0f));
        } else {
            e66.c(str, new jx3(str, nbfVar, (byte) 22), new bi6(nbfVar), false);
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
            sb.append(h2f.B0(h2f.H0(str, null, null)));
        }
        return fj6.a0(null, null, linkedHashSet.size() > 1 ? 2131744127 : 2131744128, sb.toString());
    }

    public static void d(String str, String str2, Runnable runnable, Runnable runnable2) {
        String i2 = i(str);
        String i3 = i(str2);
        if (i2 == null || i3 == null) {
            runnable2.run();
            return;
        }
        String[] o = qi6.o(i2, i3);
        if (qi6.b(o)) {
            runnable.run();
            return;
        }
        if (qi6.e()) {
            LinkedHashSet linkedHashSet = h;
            boolean isEmpty = linkedHashSet.isEmpty();
            linkedHashSet.addAll(Arrays.asList(qi6.l(o)));
            i.add(new hi6(o, runnable, runnable2));
            if (isEmpty) {
                qi6.a(k);
            }
            qi6.g(o, new ao0((byte) 17));
            n();
            return;
        }
        runnable2.run();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - l >= 3000) {
            l = currentTimeMillis;
            e T = LaunchActivity.T();
            if (T != null) {
                boolean b2 = qi6.b(qi6.s(i2));
                boolean b3 = qi6.b(qi6.u(i3));
                if (T instanceof ske) {
                    ske skeVar = (ske) T;
                    if (b2) {
                        i2 = null;
                    }
                    skeVar.h = i2;
                    skeVar.l0();
                    if (b3) {
                        return;
                    }
                    T.presentFragment(new a4f(i3));
                    return;
                }
                ske skeVar2 = new ske();
                if (!b2) {
                    skeVar2.h = i2;
                    skeVar2.l0();
                }
                if (b3) {
                    T.presentFragment(skeVar2);
                } else {
                    T.presentFragment(skeVar2, false, true);
                    nm.i3(new m66(skeVar2, i3, (byte) 23), 50L);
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
        return h() && mk7.g1().getBoolean("translate_on_device", false);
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
        String[] strArr = qi6.a;
        if (str == null || str.isEmpty()) {
            return null;
        }
        String replace = str.toLowerCase(Locale.ROOT).replace('_', '-');
        HashMap hashMap = qi6.b;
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
        String[] strArr2 = qi6.a;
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
    public static String k(fi6 fi6Var) {
        String str;
        byte[] nativeStreamNext;
        String str2 = fi6Var.a;
        if (str2 != null && (str = fi6Var.b) != null) {
            if (str2.equals(str)) {
                return fi6Var.c;
            }
            String str3 = fi6Var.a;
            String str4 = fi6Var.b;
            String r = sh4.r(str3, ">", str4);
            long j2 = 0;
            if (!r.equals(f) || e == 0) {
                if (qi6.b(qi6.o(str3, str4))) {
                    long j3 = e;
                    if (j3 != 0) {
                        nativeFree(j3);
                        e = 0L;
                        f = null;
                    }
                    if (d == 0) {
                        long nativeCoreLoad = nativeCoreLoad(qi6.h("core").getAbsolutePath());
                        d = nativeCoreLoad;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    long nativeLoad = nativeLoad(d, qi6.h(str3).getAbsolutePath(), qi6.h(str3 + "_in").getAbsolutePath(), qi6.h(str4).getAbsolutePath(), qi6.h(str4 + "_out").getAbsolutePath());
                    e = nativeLoad;
                    if (nativeLoad != 0) {
                        f = r;
                        StringBuilder p = nu8.p("LocalTranslate: ", r, " loaded in ");
                        p.append(System.currentTimeMillis() - currentTimeMillis);
                        p.append(" ms");
                        ug4.b(p.toString());
                    }
                }
            }
            try {
                long nativeStreamNew = nativeStreamNew(e, fi6Var.c.getBytes(StandardCharsets.UTF_8), true, 4, fi6Var.d);
                String str5 = "";
                if (nativeStreamNew != 0) {
                    while (!fi6Var.f && (nativeStreamNext = nativeStreamNext(nativeStreamNew)) != null) {
                        try {
                            str5 = new String(nativeStreamNext, StandardCharsets.UTF_8);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (currentTimeMillis2 - j2 >= 70) {
                                nm.h3(new ai6(fi6Var, str5, (byte) 0));
                                j2 = currentTimeMillis2;
                            }
                        } catch (Throwable th) {
                            nativeStreamFree(nativeStreamNew);
                            throw th;
                        }
                    }
                    nativeStreamFree(nativeStreamNew);
                    if (!fi6Var.f) {
                        return str5;
                    }
                } else if (TextUtils.isEmpty(fi6Var.c.trim())) {
                    return "";
                }
            } catch (Throwable th2) {
                ug4.g(th2, true);
            }
        }
        return null;
    }

    public static yy5 l(String str, String str2, String str3, boolean z, di6 di6Var) {
        qi6.q();
        fi6 fi6Var = new fi6(i(str), i(str2), str3, di6Var);
        LinkedList linkedList = b;
        synchronized (linkedList) {
            if (z) {
                linkedList.addFirst(fi6Var);
            } else {
                linkedList.addLast(fi6Var);
            }
            if (c == null) {
                Thread thread = new Thread(new xq3((byte) 25), "LocalTranslate");
                c = thread;
                thread.setPriority(5);
                c.start();
            }
            linkedList.notifyAll();
        }
        return new yy5(fi6Var, (byte) 16);
    }

    public static m66 m(TLRPC.TL_textWithEntities tL_textWithEntities, String str, String str2, boolean z, gi6 gi6Var) {
        ArrayList arrayList = new ArrayList();
        String n = mi6.n(tL_textWithEntities.text, tL_textWithEntities.entities, arrayList);
        String i2 = i(str);
        String i3 = i(str2);
        ei6 ei6Var = new ei6(tL_textWithEntities, arrayList, i2, i3, gi6Var);
        return new m66(ei6Var, l(i2, i3, n, z, new ci6(ei6Var, gi6Var)), (byte) 24);
    }

    public static void n() {
        LinkedHashSet linkedHashSet = h;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
        if (qi6.d(strArr)) {
            xd1 xd1Var = j;
            if (xd1Var == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                xq3 xq3Var = new xq3((byte) 24);
                Dialog visibleDialog = T.getVisibleDialog();
                if ((visibleDialog instanceof dz0) && visibleDialog.isShowing()) {
                    dz0 dz0Var = (dz0) visibleDialog;
                    if (dz0Var.H != null) {
                        xd1 xd1Var2 = new xd1(dz0Var.getContext(), dz0Var.H, T.getResourceProvider(), null, xq3Var);
                        xd1Var2.b = false;
                        j = xd1Var2;
                        xd1Var = xd1Var2;
                    }
                }
                xd1 xd1Var3 = new xd1(T, null, xq3Var);
                j = xd1Var3;
                xd1Var = xd1Var3;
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
                    for (String str2 : ((hi6) obj).a) {
                        a(linkedHashSet2, str2);
                    }
                }
            }
            String c2 = c(linkedHashSet2);
            xd1Var.g = c2;
            i41 i41Var = (i41) xd1Var.i;
            if (i41Var != null) {
                i41Var.setMultilineTitle(c2);
            }
            long[] p = qi6.p(strArr);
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
