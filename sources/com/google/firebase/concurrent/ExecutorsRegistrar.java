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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final v86 a = new v86(new gt2((byte) 1));
    public static final v86 b = new v86(new gt2((byte) 2));
    public static final v86 c = new v86(new gt2((byte) 3));
    public static final v86 d = new v86(new gt2((byte) 4));

    public static wg3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new wg3(Executors.newFixedThreadPool(4, new l83("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        j99 j99Var = new j99(xe0.class, ScheduledExecutorService.class);
        j99[] j99VarArr = {new j99(xe0.class, ExecutorService.class), new j99(xe0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(j99Var);
        for (int i = 0; i < 2; i++) {
            b7f.a(j99VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, j99VarArr);
        qs2 qs2Var = new qs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new tu3((byte) 12), hashSet3);
        j99 j99Var2 = new j99(yl0.class, ScheduledExecutorService.class);
        j99[] j99VarArr2 = {new j99(yl0.class, ExecutorService.class), new j99(yl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(j99Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            b7f.a(j99VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, j99VarArr2);
        qs2 qs2Var2 = new qs2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new tu3((byte) 13), hashSet6);
        j99 j99Var3 = new j99(z96.class, ScheduledExecutorService.class);
        j99[] j99VarArr3 = {new j99(z96.class, ExecutorService.class), new j99(z96.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(j99Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            b7f.a(j99VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, j99VarArr3);
        qs2 qs2Var3 = new qs2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new tu3((byte) 14), hashSet9);
        ps2 a2 = qs2.a(new j99(kic.class, Executor.class));
        a2.f = new tu3((byte) 15);
        return Arrays.asList(qs2Var, qs2Var2, qs2Var3, a2.b());
    }
}
