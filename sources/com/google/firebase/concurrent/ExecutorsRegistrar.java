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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final h96 a = new h96(new ss2((byte) 1));
    public static final h96 b = new h96(new ss2((byte) 2));
    public static final h96 c = new h96(new ss2((byte) 3));
    public static final h96 d = new h96(new ss2((byte) 4));

    public static mh3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new mh3(Executors.newFixedThreadPool(4, new o73("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        sa9 sa9Var = new sa9(mf0.class, ScheduledExecutorService.class);
        sa9[] sa9VarArr = {new sa9(mf0.class, ExecutorService.class), new sa9(mf0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(sa9Var);
        for (int i = 0; i < 2; i++) {
            xyh.a(sa9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, sa9VarArr);
        cs2 cs2Var = new cs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new bs3((byte) 16), hashSet3);
        sa9 sa9Var2 = new sa9(pm0.class, ScheduledExecutorService.class);
        sa9[] sa9VarArr2 = {new sa9(pm0.class, ExecutorService.class), new sa9(pm0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(sa9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            xyh.a(sa9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, sa9VarArr2);
        cs2 cs2Var2 = new cs2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new bs3((byte) 17), hashSet6);
        sa9 sa9Var3 = new sa9(la6.class, ScheduledExecutorService.class);
        sa9[] sa9VarArr3 = {new sa9(la6.class, ExecutorService.class), new sa9(la6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(sa9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            xyh.a(sa9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, sa9VarArr3);
        cs2 cs2Var3 = new cs2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new bs3((byte) 18), hashSet9);
        bs2 a2 = cs2.a(new sa9(g7f.class, Executor.class));
        a2.f = new bs3((byte) 19);
        return Arrays.asList(cs2Var, cs2Var2, cs2Var3, a2.b());
    }
}
