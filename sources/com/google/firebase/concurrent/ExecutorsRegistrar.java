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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final k36 a = new k36(new er2((byte) 1));
    public static final k36 b = new k36(new er2((byte) 2));
    public static final k36 c = new k36(new er2((byte) 3));
    public static final k36 d = new k36(new er2((byte) 4));

    public static ke3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new ke3(Executors.newFixedThreadPool(4, new z53("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        q29 q29Var = new q29(od0.class, ScheduledExecutorService.class);
        q29[] q29VarArr = {new q29(od0.class, ExecutorService.class), new q29(od0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(q29Var);
        for (int i = 0; i < 2; i++) {
            bze.a(q29VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, q29VarArr);
        oq2 oq2Var = new oq2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new bv3((byte) 10), hashSet3);
        q29 q29Var2 = new q29(ok0.class, ScheduledExecutorService.class);
        q29[] q29VarArr2 = {new q29(ok0.class, ExecutorService.class), new q29(ok0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(q29Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            bze.a(q29VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, q29VarArr2);
        oq2 oq2Var2 = new oq2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new bv3((byte) 11), hashSet6);
        q29 q29Var3 = new q29(o46.class, ScheduledExecutorService.class);
        q29[] q29VarArr3 = {new q29(o46.class, ExecutorService.class), new q29(o46.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(q29Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            bze.a(q29VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, q29VarArr3);
        oq2 oq2Var3 = new oq2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new bv3((byte) 12), hashSet9);
        nq2 a2 = oq2.a(new q29(ebc.class, Executor.class));
        a2.f = new bv3((byte) 13);
        return Arrays.asList(oq2Var, oq2Var2, oq2Var3, a2.b());
    }
}
