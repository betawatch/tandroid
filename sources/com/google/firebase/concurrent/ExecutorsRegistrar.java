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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final nf6 a = new nf6(new ov2((byte) 1));
    public static final nf6 b = new nf6(new ov2((byte) 2));
    public static final nf6 c = new nf6(new ov2((byte) 3));
    public static final nf6 d = new nf6(new ov2((byte) 4));

    public static pk3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new pk3(Executors.newFixedThreadPool(4, new sa3("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ei9 ei9Var = new ei9(ig0.class, ScheduledExecutorService.class);
        ei9[] ei9VarArr = {new ei9(ig0.class, ExecutorService.class), new ei9(ig0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(ei9Var);
        for (int i = 0; i < 2; i++) {
            clf.a(ei9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, ei9VarArr);
        yu2 yu2Var = new yu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new hv3((byte) 16), hashSet3);
        ei9 ei9Var2 = new ei9(pn0.class, ScheduledExecutorService.class);
        ei9[] ei9VarArr2 = {new ei9(pn0.class, ExecutorService.class), new ei9(pn0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(ei9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            clf.a(ei9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, ei9VarArr2);
        yu2 yu2Var2 = new yu2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new hv3((byte) 17), hashSet6);
        ei9 ei9Var3 = new ei9(rg6.class, ScheduledExecutorService.class);
        ei9[] ei9VarArr3 = {new ei9(rg6.class, ExecutorService.class), new ei9(rg6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(ei9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            clf.a(ei9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, ei9VarArr3);
        yu2 yu2Var3 = new yu2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new hv3((byte) 18), hashSet9);
        xu2 a2 = yu2.a(new ei9(stc.class, Executor.class));
        a2.f = new hv3((byte) 19);
        return Arrays.asList(yu2Var, yu2Var2, yu2Var3, a2.b());
    }
}
