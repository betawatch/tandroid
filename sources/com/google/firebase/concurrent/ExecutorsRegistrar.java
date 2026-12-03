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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final g66 a = new g66(new ms2((byte) 1));
    public static final g66 b = new g66(new ms2((byte) 2));
    public static final g66 c = new g66(new ms2((byte) 3));
    public static final g66 d = new g66(new ms2((byte) 4));

    public static bg3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new bg3(Executors.newFixedThreadPool(4, new q73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        t59 t59Var = new t59(me0.class, ScheduledExecutorService.class);
        t59[] t59VarArr = {new t59(me0.class, ExecutorService.class), new t59(me0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t59Var);
        for (int i = 0; i < 2; i++) {
            w2f.a(t59VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, t59VarArr);
        wr2 wr2Var = new wr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new yt3((byte) 12), hashSet3);
        t59 t59Var2 = new t59(ml0.class, ScheduledExecutorService.class);
        t59[] t59VarArr2 = {new t59(ml0.class, ExecutorService.class), new t59(ml0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(t59Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            w2f.a(t59VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, t59VarArr2);
        wr2 wr2Var2 = new wr2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new yt3((byte) 13), hashSet6);
        t59 t59Var3 = new t59(k76.class, ScheduledExecutorService.class);
        t59[] t59VarArr3 = {new t59(k76.class, ExecutorService.class), new t59(k76.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(t59Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            w2f.a(t59VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, t59VarArr3);
        wr2 wr2Var3 = new wr2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new yt3((byte) 14), hashSet9);
        vr2 a2 = wr2.a(new t59(nec.class, Executor.class));
        a2.f = new yt3((byte) 15);
        return Arrays.asList(wr2Var, wr2Var2, wr2Var3, a2.b());
    }
}
