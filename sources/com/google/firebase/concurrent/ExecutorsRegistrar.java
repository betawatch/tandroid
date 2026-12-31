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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final w56 a = new w56(new cr2((byte) 1));
    public static final w56 b = new w56(new cr2((byte) 2));
    public static final w56 c = new w56(new cr2((byte) 3));
    public static final w56 d = new w56(new cr2((byte) 4));

    public static vf3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new vf3(Executors.newFixedThreadPool(4, new y53("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        k59 k59Var = new k59(gf0.class, ScheduledExecutorService.class);
        k59[] k59VarArr = {new k59(gf0.class, ExecutorService.class), new k59(gf0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(k59Var);
        for (int i = 0; i < 2; i++) {
            d7i.a(k59VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, k59VarArr);
        mq2 mq2Var = new mq2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new lq3((byte) 16), hashSet3);
        k59 k59Var2 = new k59(jm0.class, ScheduledExecutorService.class);
        k59[] k59VarArr2 = {new k59(jm0.class, ExecutorService.class), new k59(jm0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(k59Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            d7i.a(k59VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, k59VarArr2);
        mq2 mq2Var2 = new mq2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new lq3((byte) 17), hashSet6);
        k59 k59Var3 = new k59(a76.class, ScheduledExecutorService.class);
        k59[] k59VarArr3 = {new k59(a76.class, ExecutorService.class), new k59(a76.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(k59Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            d7i.a(k59VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, k59VarArr3);
        mq2 mq2Var3 = new mq2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new lq3((byte) 18), hashSet9);
        lq2 a2 = mq2.a(new k59(lff.class, Executor.class));
        a2.f = new lq3((byte) 19);
        return Arrays.asList(mq2Var, mq2Var2, mq2Var3, a2.b());
    }
}
