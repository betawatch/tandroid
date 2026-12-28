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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final d96 a = new d96(new rs2((byte) 1));
    public static final d96 b = new d96(new rs2((byte) 2));
    public static final d96 c = new d96(new rs2((byte) 3));
    public static final d96 d = new d96(new rs2((byte) 4));

    public static lh3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new lh3(Executors.newFixedThreadPool(4, new n73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        z89 z89Var = new z89(mf0.class, ScheduledExecutorService.class);
        z89[] z89VarArr = {new z89(mf0.class, ExecutorService.class), new z89(mf0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(z89Var);
        for (int i = 0; i < 2; i++) {
            hvh.a(z89VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, z89VarArr);
        bs2 bs2Var = new bs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new as3((byte) 17), hashSet3);
        z89 z89Var2 = new z89(pm0.class, ScheduledExecutorService.class);
        z89[] z89VarArr2 = {new z89(pm0.class, ExecutorService.class), new z89(pm0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(z89Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            hvh.a(z89VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, z89VarArr2);
        bs2 bs2Var2 = new bs2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new as3((byte) 18), hashSet6);
        z89 z89Var3 = new z89(ha6.class, ScheduledExecutorService.class);
        z89[] z89VarArr3 = {new z89(ha6.class, ExecutorService.class), new z89(ha6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(z89Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            hvh.a(z89VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, z89VarArr3);
        bs2 bs2Var3 = new bs2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new as3((byte) 19), hashSet9);
        as2 a2 = bs2.a(new z89(o3f.class, Executor.class));
        a2.f = new as3((byte) 20);
        return Arrays.asList(bs2Var, bs2Var2, bs2Var3, a2.b());
    }
}
