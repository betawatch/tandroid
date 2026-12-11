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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final z76 a = new z76(new us2((byte) 1));
    public static final z76 b = new z76(new us2((byte) 2));
    public static final z76 c = new z76(new us2((byte) 3));
    public static final z76 d = new z76(new us2((byte) 4));

    public static kg3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new kg3(Executors.newFixedThreadPool(4, new x73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        i89 i89Var = new i89(we0.class, ScheduledExecutorService.class);
        i89[] i89VarArr = {new i89(we0.class, ExecutorService.class), new i89(we0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(i89Var);
        for (int i = 0; i < 2; i++) {
            h5f.a(i89VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, i89VarArr);
        es2 es2Var = new es2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new fu3((byte) 12), hashSet3);
        i89 i89Var2 = new i89(yl0.class, ScheduledExecutorService.class);
        i89[] i89VarArr2 = {new i89(yl0.class, ExecutorService.class), new i89(yl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(i89Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            h5f.a(i89VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, i89VarArr2);
        es2 es2Var2 = new es2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new fu3((byte) 13), hashSet6);
        i89 i89Var3 = new i89(d96.class, ScheduledExecutorService.class);
        i89[] i89VarArr3 = {new i89(d96.class, ExecutorService.class), new i89(d96.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(i89Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            h5f.a(i89VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, i89VarArr3);
        es2 es2Var3 = new es2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new fu3((byte) 14), hashSet9);
        ds2 a2 = es2.a(new i89(rgc.class, Executor.class));
        a2.f = new fu3((byte) 15);
        return Arrays.asList(es2Var, es2Var2, es2Var3, a2.b());
    }
}
