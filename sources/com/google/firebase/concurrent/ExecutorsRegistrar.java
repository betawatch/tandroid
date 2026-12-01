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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final l56 a = new l56(new yr2((byte) 1));
    public static final l56 b = new l56(new yr2((byte) 2));
    public static final l56 c = new l56(new yr2((byte) 3));
    public static final l56 d = new l56(new yr2((byte) 4));

    public static hf3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new hf3(Executors.newFixedThreadPool(4, new w63("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        a59 a59Var = new a59(yd0.class, ScheduledExecutorService.class);
        a59[] a59VarArr = {new a59(yd0.class, ExecutorService.class), new a59(yd0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(a59Var);
        for (int i = 0; i < 2; i++) {
            y1f.a(a59VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, a59VarArr);
        ir2 ir2Var = new ir2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new et3((byte) 12), hashSet3);
        a59 a59Var2 = new a59(zk0.class, ScheduledExecutorService.class);
        a59[] a59VarArr2 = {new a59(zk0.class, ExecutorService.class), new a59(zk0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(a59Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            y1f.a(a59VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, a59VarArr2);
        ir2 ir2Var2 = new ir2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new et3((byte) 13), hashSet6);
        a59 a59Var3 = new a59(p66.class, ScheduledExecutorService.class);
        a59[] a59VarArr3 = {new a59(p66.class, ExecutorService.class), new a59(p66.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(a59Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            y1f.a(a59VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, a59VarArr3);
        ir2 ir2Var3 = new ir2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new et3((byte) 14), hashSet9);
        hr2 a2 = ir2.a(new a59(qdc.class, Executor.class));
        a2.f = new et3((byte) 15);
        return Arrays.asList(ir2Var, ir2Var2, ir2Var3, a2.b());
    }
}
