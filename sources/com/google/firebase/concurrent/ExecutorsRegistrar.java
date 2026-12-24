package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final m96 a = new m96(new et2((byte) 1));
    public static final m96 b = new m96(new et2((byte) 2));
    public static final m96 c = new m96(new et2((byte) 3));
    public static final m96 d = new m96(new et2((byte) 4));

    public static tg3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new tg3(Executors.newFixedThreadPool(4, new g83("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kb9 kb9Var = new kb9(xe0.class, ScheduledExecutorService.class);
        kb9[] kb9VarArr = {new kb9(xe0.class, ExecutorService.class), new kb9(xe0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(kb9Var);
        for (int i = 0; i < 2; i++) {
            waf.a(kb9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, kb9VarArr);
        os2 os2Var = new os2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new xu3((byte) 11), hashSet3);
        kb9 kb9Var2 = new kb9(xl0.class, ScheduledExecutorService.class);
        kb9[] kb9VarArr2 = {new kb9(xl0.class, ExecutorService.class), new kb9(xl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(kb9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            waf.a(kb9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, kb9VarArr2);
        os2 os2Var2 = new os2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new xu3((byte) 12), hashSet6);
        kb9 kb9Var3 = new kb9(qa6.class, ScheduledExecutorService.class);
        kb9[] kb9VarArr3 = {new kb9(qa6.class, ExecutorService.class), new kb9(qa6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(kb9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            waf.a(kb9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, kb9VarArr3);
        os2 os2Var3 = new os2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new xu3((byte) 13), hashSet9);
        ns2 a2 = os2.a(new kb9(jlc.class, Executor.class));
        a2.f = new xu3((byte) 14);
        return Arrays.asList(os2Var, os2Var2, os2Var3, a2.b());
    }
}
