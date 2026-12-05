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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final p66 a = new p66(new ms2((byte) 1));
    public static final p66 b = new p66(new ms2((byte) 2));
    public static final p66 c = new p66(new ms2((byte) 3));
    public static final p66 d = new p66(new ms2((byte) 4));

    public static ag3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new ag3(Executors.newFixedThreadPool(4, new p73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        c79 c79Var = new c79(me0.class, ScheduledExecutorService.class);
        c79[] c79VarArr = {new c79(me0.class, ExecutorService.class), new c79(me0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(c79Var);
        for (int i = 0; i < 2; i++) {
            r4f.a(c79VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, c79VarArr);
        wr2 wr2Var = new wr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new zt3((byte) 12), hashSet3);
        c79 c79Var2 = new c79(ml0.class, ScheduledExecutorService.class);
        c79[] c79VarArr2 = {new c79(ml0.class, ExecutorService.class), new c79(ml0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(c79Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            r4f.a(c79VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, c79VarArr2);
        wr2 wr2Var2 = new wr2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new zt3((byte) 13), hashSet6);
        c79 c79Var3 = new c79(t76.class, ScheduledExecutorService.class);
        c79[] c79VarArr3 = {new c79(t76.class, ExecutorService.class), new c79(t76.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(c79Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            r4f.a(c79VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, c79VarArr3);
        wr2 wr2Var3 = new wr2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new zt3((byte) 14), hashSet9);
        vr2 a2 = wr2.a(new c79(cgc.class, Executor.class));
        a2.f = new zt3((byte) 15);
        return Arrays.asList(wr2Var, wr2Var2, wr2Var3, a2.b());
    }
}
