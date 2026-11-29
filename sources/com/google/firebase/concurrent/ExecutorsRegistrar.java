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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final f46 a = new f46(new bs2((byte) 1));
    public static final f46 b = new f46(new bs2((byte) 2));
    public static final f46 c = new f46(new bs2((byte) 3));
    public static final f46 d = new f46(new bs2((byte) 4));

    public static kf3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new kf3(Executors.newFixedThreadPool(4, new x63("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        z29 z29Var = new z29(oe0.class, ScheduledExecutorService.class);
        z29[] z29VarArr = {new z29(oe0.class, ExecutorService.class), new z29(oe0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(z29Var);
        for (int i = 0; i < 2; i++) {
            nze.a(z29VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, z29VarArr);
        lr2 lr2Var = new lr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new et3((byte) 12), hashSet3);
        z29 z29Var2 = new z29(ol0.class, ScheduledExecutorService.class);
        z29[] z29VarArr2 = {new z29(ol0.class, ExecutorService.class), new z29(ol0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(z29Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            nze.a(z29VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, z29VarArr2);
        lr2 lr2Var2 = new lr2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new et3((byte) 13), hashSet6);
        z29 z29Var3 = new z29(j56.class, ScheduledExecutorService.class);
        z29[] z29VarArr3 = {new z29(j56.class, ExecutorService.class), new z29(j56.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(z29Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            nze.a(z29VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, z29VarArr3);
        lr2 lr2Var3 = new lr2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new et3((byte) 14), hashSet9);
        kr2 a2 = lr2.a(new z29(pbc.class, Executor.class));
        a2.f = new et3((byte) 15);
        return Arrays.asList(lr2Var, lr2Var2, lr2Var3, a2.b());
    }
}
