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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final ff6 a = new ff6(new gv2((byte) 1));
    public static final ff6 b = new ff6(new gv2((byte) 2));
    public static final ff6 c = new ff6(new gv2((byte) 3));
    public static final ff6 d = new ff6(new gv2((byte) 4));

    public static gk3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new gk3(Executors.newFixedThreadPool(4, new ja3("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        yh9 yh9Var = new yh9(fg0.class, ScheduledExecutorService.class);
        yh9[] yh9VarArr = {new yh9(fg0.class, ExecutorService.class), new yh9(fg0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(yh9Var);
        for (int i = 0; i < 2; i++) {
            k4h.a(yh9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, yh9VarArr);
        qu2 qu2Var = new qu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new bv3((byte) 16), hashSet3);
        yh9 yh9Var2 = new yh9(ln0.class, ScheduledExecutorService.class);
        yh9[] yh9VarArr2 = {new yh9(ln0.class, ExecutorService.class), new yh9(ln0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(yh9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            k4h.a(yh9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, yh9VarArr2);
        qu2 qu2Var2 = new qu2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new bv3((byte) 17), hashSet6);
        yh9 yh9Var3 = new yh9(jg6.class, ScheduledExecutorService.class);
        yh9[] yh9VarArr3 = {new yh9(jg6.class, ExecutorService.class), new yh9(jg6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(yh9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            k4h.a(yh9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, yh9VarArr3);
        qu2 qu2Var3 = new qu2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new bv3((byte) 18), hashSet9);
        pu2 a2 = qu2.a(new yh9(wce.class, Executor.class));
        a2.f = new bv3((byte) 19);
        return Arrays.asList(qu2Var, qu2Var2, qu2Var3, a2.b());
    }
}
