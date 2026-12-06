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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final u66 a = new u66(new qs2((byte) 1));
    public static final u66 b = new u66(new qs2((byte) 2));
    public static final u66 c = new u66(new qs2((byte) 3));
    public static final u66 d = new u66(new qs2((byte) 4));

    public static gg3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new gg3(Executors.newFixedThreadPool(4, new t73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        l79 l79Var = new l79(re0.class, ScheduledExecutorService.class);
        l79[] l79VarArr = {new l79(re0.class, ExecutorService.class), new l79(re0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(l79Var);
        for (int i = 0; i < 2; i++) {
            v4f.a(l79VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, l79VarArr);
        as2 as2Var = new as2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new du3((byte) 12), hashSet3);
        l79 l79Var2 = new l79(sl0.class, ScheduledExecutorService.class);
        l79[] l79VarArr2 = {new l79(sl0.class, ExecutorService.class), new l79(sl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(l79Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            v4f.a(l79VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, l79VarArr2);
        as2 as2Var2 = new as2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new du3((byte) 13), hashSet6);
        l79 l79Var3 = new l79(y76.class, ScheduledExecutorService.class);
        l79[] l79VarArr3 = {new l79(y76.class, ExecutorService.class), new l79(y76.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(l79Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            v4f.a(l79VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, l79VarArr3);
        as2 as2Var3 = new as2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new du3((byte) 14), hashSet9);
        zr2 a2 = as2.a(new l79(jgc.class, Executor.class));
        a2.f = new du3((byte) 15);
        return Arrays.asList(as2Var, as2Var2, as2Var3, a2.b());
    }
}
