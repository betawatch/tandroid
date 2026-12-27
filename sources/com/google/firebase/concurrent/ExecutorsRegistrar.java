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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final df6 a = new df6(new fv2((byte) 1));
    public static final df6 b = new df6(new fv2((byte) 2));
    public static final df6 c = new df6(new fv2((byte) 3));
    public static final df6 d = new df6(new fv2((byte) 4));

    public static fk3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new fk3(Executors.newFixedThreadPool(4, new ia3("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zg9 zg9Var = new zg9(fg0.class, ScheduledExecutorService.class);
        zg9[] zg9VarArr = {new zg9(fg0.class, ExecutorService.class), new zg9(fg0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(zg9Var);
        for (int i = 0; i < 2; i++) {
            w2h.a(zg9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, zg9VarArr);
        pu2 pu2Var = new pu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new av3((byte) 17), hashSet3);
        zg9 zg9Var2 = new zg9(ln0.class, ScheduledExecutorService.class);
        zg9[] zg9VarArr2 = {new zg9(ln0.class, ExecutorService.class), new zg9(ln0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(zg9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            w2h.a(zg9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, zg9VarArr2);
        pu2 pu2Var2 = new pu2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new av3((byte) 18), hashSet6);
        zg9 zg9Var3 = new zg9(hg6.class, ScheduledExecutorService.class);
        zg9[] zg9VarArr3 = {new zg9(hg6.class, ExecutorService.class), new zg9(hg6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(zg9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            w2h.a(zg9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, zg9VarArr3);
        pu2 pu2Var3 = new pu2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new av3((byte) 19), hashSet9);
        ou2 a2 = pu2.a(new zg9(kbe.class, Executor.class));
        a2.f = new av3((byte) 20);
        return Arrays.asList(pu2Var, pu2Var2, pu2Var3, a2.b());
    }
}
