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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final b86 a = new b86(new vs2((byte) 1));
    public static final b86 b = new b86(new vs2((byte) 2));
    public static final b86 c = new b86(new vs2((byte) 3));
    public static final b86 d = new b86(new vs2((byte) 4));

    public static lg3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new lg3(Executors.newFixedThreadPool(4, new z73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        r89 r89Var = new r89(we0.class, ScheduledExecutorService.class);
        r89[] r89VarArr = {new r89(we0.class, ExecutorService.class), new r89(we0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r89Var);
        for (int i = 0; i < 2; i++) {
            q5f.a(r89VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, r89VarArr);
        fs2 fs2Var = new fs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new hu3((byte) 12), hashSet3);
        r89 r89Var2 = new r89(xl0.class, ScheduledExecutorService.class);
        r89[] r89VarArr2 = {new r89(xl0.class, ExecutorService.class), new r89(xl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(r89Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            q5f.a(r89VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, r89VarArr2);
        fs2 fs2Var2 = new fs2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new hu3((byte) 13), hashSet6);
        r89 r89Var3 = new r89(f96.class, ScheduledExecutorService.class);
        r89[] r89VarArr3 = {new r89(f96.class, ExecutorService.class), new r89(f96.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(r89Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            q5f.a(r89VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, r89VarArr3);
        fs2 fs2Var3 = new fs2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new hu3((byte) 14), hashSet9);
        es2 a2 = fs2.a(new r89(dhc.class, Executor.class));
        a2.f = new hu3((byte) 15);
        return Arrays.asList(fs2Var, fs2Var2, fs2Var3, a2.b());
    }
}
