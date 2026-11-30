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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final n46 a = new n46(new fr2((byte) 1));
    public static final n46 b = new n46(new fr2((byte) 2));
    public static final n46 c = new n46(new fr2((byte) 3));
    public static final n46 d = new n46(new fr2((byte) 4));

    public static ne3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new ne3(Executors.newFixedThreadPool(4, new b63("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        y39 y39Var = new y39(od0.class, ScheduledExecutorService.class);
        y39[] y39VarArr = {new y39(od0.class, ExecutorService.class), new y39(od0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(y39Var);
        for (int i = 0; i < 2; i++) {
            v0f.a(y39VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, y39VarArr);
        pq2 pq2Var = new pq2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new js3((byte) 12), hashSet3);
        y39 y39Var2 = new y39(ok0.class, ScheduledExecutorService.class);
        y39[] y39VarArr2 = {new y39(ok0.class, ExecutorService.class), new y39(ok0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(y39Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            v0f.a(y39VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, y39VarArr2);
        pq2 pq2Var2 = new pq2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new js3((byte) 13), hashSet6);
        y39 y39Var3 = new y39(r56.class, ScheduledExecutorService.class);
        y39[] y39VarArr3 = {new y39(r56.class, ExecutorService.class), new y39(r56.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(y39Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            v0f.a(y39VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, y39VarArr3);
        pq2 pq2Var3 = new pq2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new js3((byte) 14), hashSet9);
        oq2 a2 = pq2.a(new y39(lcc.class, Executor.class));
        a2.f = new js3((byte) 15);
        return Arrays.asList(pq2Var, pq2Var2, pq2Var3, a2.b());
    }
}
