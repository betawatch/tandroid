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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final a96 a = new a96(new gt2((byte) 1));
    public static final a96 b = new a96(new gt2((byte) 2));
    public static final a96 c = new a96(new gt2((byte) 3));
    public static final a96 d = new a96(new gt2((byte) 4));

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
        p99 p99Var = new p99(xe0.class, ScheduledExecutorService.class);
        p99[] p99VarArr = {new p99(xe0.class, ExecutorService.class), new p99(xe0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(p99Var);
        for (int i = 0; i < 2; i++) {
            p7f.a(p99VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, p99VarArr);
        qs2 qs2Var = new qs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new wu3((byte) 12), hashSet3);
        p99 p99Var2 = new p99(yl0.class, ScheduledExecutorService.class);
        p99[] p99VarArr2 = {new p99(yl0.class, ExecutorService.class), new p99(yl0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(p99Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            p7f.a(p99VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, p99VarArr2);
        qs2 qs2Var2 = new qs2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new wu3((byte) 13), hashSet6);
        p99 p99Var3 = new p99(ea6.class, ScheduledExecutorService.class);
        p99[] p99VarArr3 = {new p99(ea6.class, ExecutorService.class), new p99(ea6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(p99Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            p7f.a(p99VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, p99VarArr3);
        qs2 qs2Var3 = new qs2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new wu3((byte) 14), hashSet9);
        ps2 a2 = qs2.a(new p99(vic.class, Executor.class));
        a2.f = new wu3((byte) 15);
        return Arrays.asList(qs2Var, qs2Var2, qs2Var3, a2.b());
    }
}
