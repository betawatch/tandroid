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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final r36 a = new r36(new gq2((byte) 1));
    public static final r36 b = new r36(new gq2((byte) 2));
    public static final r36 c = new r36(new gq2((byte) 3));
    public static final r36 d = new r36(new gq2((byte) 4));

    public static re3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new re3(Executors.newFixedThreadPool(4, new u43("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        y19 y19Var = new y19(ff0.class, ScheduledExecutorService.class);
        y19[] y19VarArr = {new y19(ff0.class, ExecutorService.class), new y19(ff0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(y19Var);
        for (int i = 0; i < 2; i++) {
            g7i.a(y19VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, y19VarArr);
        qp2 qp2Var = new qp2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new cp3((byte) 16), hashSet3);
        y19 y19Var2 = new y19(gm0.class, ScheduledExecutorService.class);
        y19[] y19VarArr2 = {new y19(gm0.class, ExecutorService.class), new y19(gm0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(y19Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            g7i.a(y19VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, y19VarArr2);
        qp2 qp2Var2 = new qp2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new cp3((byte) 17), hashSet6);
        y19 y19Var3 = new y19(v46.class, ScheduledExecutorService.class);
        y19[] y19VarArr3 = {new y19(v46.class, ExecutorService.class), new y19(v46.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(y19Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            g7i.a(y19VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, y19VarArr3);
        qp2 qp2Var3 = new qp2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new cp3((byte) 18), hashSet9);
        pp2 a2 = qp2.a(new y19(kff.class, Executor.class));
        a2.f = new cp3((byte) 19);
        return Arrays.asList(qp2Var, qp2Var2, qp2Var3, a2.b());
    }
}
