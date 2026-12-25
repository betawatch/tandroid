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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final kf6 a = new kf6(new mv2((byte) 1));
    public static final kf6 b = new kf6(new mv2((byte) 2));
    public static final kf6 c = new kf6(new mv2((byte) 3));
    public static final kf6 d = new kf6(new mv2((byte) 4));

    public static nk3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new nk3(Executors.newFixedThreadPool(4, new qa3("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        eh9 eh9Var = new eh9(ig0.class, ScheduledExecutorService.class);
        eh9[] eh9VarArr = {new eh9(ig0.class, ExecutorService.class), new eh9(ig0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(eh9Var);
        for (int i = 0; i < 2; i++) {
            vjf.a(eh9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, eh9VarArr);
        wu2 wu2Var = new wu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new fv3((byte) 17), hashSet3);
        eh9 eh9Var2 = new eh9(on0.class, ScheduledExecutorService.class);
        eh9[] eh9VarArr2 = {new eh9(on0.class, ExecutorService.class), new eh9(on0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(eh9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            vjf.a(eh9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, eh9VarArr2);
        wu2 wu2Var2 = new wu2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new fv3((byte) 18), hashSet6);
        eh9 eh9Var3 = new eh9(og6.class, ScheduledExecutorService.class);
        eh9[] eh9VarArr3 = {new eh9(og6.class, ExecutorService.class), new eh9(og6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(eh9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            vjf.a(eh9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, eh9VarArr3);
        wu2 wu2Var3 = new wu2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new fv3((byte) 19), hashSet9);
        vu2 a2 = wu2.a(new eh9(jsc.class, Executor.class));
        a2.f = new fv3((byte) 20);
        return Arrays.asList(wu2Var, wu2Var2, wu2Var3, a2.b());
    }
}
