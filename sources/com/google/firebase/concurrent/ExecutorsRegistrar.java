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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final e66 a = new e66(new ls2((byte) 1));
    public static final e66 b = new e66(new ls2((byte) 2));
    public static final e66 c = new e66(new ls2((byte) 3));
    public static final e66 d = new e66(new ls2((byte) 4));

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
        s59 s59Var = new s59(le0.class, ScheduledExecutorService.class);
        s59[] s59VarArr = {new s59(le0.class, ExecutorService.class), new s59(le0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(s59Var);
        for (int i = 0; i < 2; i++) {
            w2f.a(s59VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, s59VarArr);
        vr2 vr2Var = new vr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new xt3((byte) 12), hashSet3);
        s59 s59Var2 = new s59(ll0.class, ScheduledExecutorService.class);
        s59[] s59VarArr2 = {new s59(ll0.class, ExecutorService.class), new s59(ll0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(s59Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            w2f.a(s59VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, s59VarArr2);
        vr2 vr2Var2 = new vr2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new xt3((byte) 13), hashSet6);
        s59 s59Var3 = new s59(i76.class, ScheduledExecutorService.class);
        s59[] s59VarArr3 = {new s59(i76.class, ExecutorService.class), new s59(i76.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(s59Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            w2f.a(s59VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, s59VarArr3);
        vr2 vr2Var3 = new vr2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new xt3((byte) 14), hashSet9);
        ur2 a2 = vr2.a(new s59(mec.class, Executor.class));
        a2.f = new xt3((byte) 15);
        return Arrays.asList(vr2Var, vr2Var2, vr2Var3, a2.b());
    }
}
