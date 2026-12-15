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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final y86 a = new y86(new gt2((byte) 1));
    public static final y86 b = new y86(new gt2((byte) 2));
    public static final y86 c = new y86(new gt2((byte) 3));
    public static final y86 d = new y86(new gt2((byte) 4));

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
        n99 n99Var = new n99(xe0.class, ScheduledExecutorService.class);
        n99[] n99VarArr = {new n99(xe0.class, ExecutorService.class), new n99(xe0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(n99Var);
        for (int i = 0; i < 2; i++) {
            n7f.a(n99VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, n99VarArr);
        qs2 qs2Var = new qs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new wu3((byte) 12), hashSet3);
        n99 n99Var2 = new n99(yl0.class, ScheduledExecutorService.class);
        n99[] n99VarArr2 = {new n99(yl0.class, ExecutorService.class), new n99(yl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(n99Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            n7f.a(n99VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, n99VarArr2);
        qs2 qs2Var2 = new qs2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new wu3((byte) 13), hashSet6);
        n99 n99Var3 = new n99(ca6.class, ScheduledExecutorService.class);
        n99[] n99VarArr3 = {new n99(ca6.class, ExecutorService.class), new n99(ca6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(n99Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            n7f.a(n99VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, n99VarArr3);
        qs2 qs2Var3 = new qs2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new wu3((byte) 14), hashSet9);
        ps2 a2 = qs2.a(new n99(tic.class, Executor.class));
        a2.f = new wu3((byte) 15);
        return Arrays.asList(qs2Var, qs2Var2, qs2Var3, a2.b());
    }
}
