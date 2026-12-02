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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final f66 a = new f66(new ls2((byte) 1));
    public static final f66 b = new f66(new ls2((byte) 2));
    public static final f66 c = new f66(new ls2((byte) 3));
    public static final f66 d = new f66(new ls2((byte) 4));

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
        t59 t59Var = new t59(le0.class, ScheduledExecutorService.class);
        t59[] t59VarArr = {new t59(le0.class, ExecutorService.class), new t59(le0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t59Var);
        for (int i = 0; i < 2; i++) {
            x2f.a(t59VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, t59VarArr);
        vr2 vr2Var = new vr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new xt3((byte) 12), hashSet3);
        t59 t59Var2 = new t59(ll0.class, ScheduledExecutorService.class);
        t59[] t59VarArr2 = {new t59(ll0.class, ExecutorService.class), new t59(ll0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(t59Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            x2f.a(t59VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, t59VarArr2);
        vr2 vr2Var2 = new vr2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new xt3((byte) 13), hashSet6);
        t59 t59Var3 = new t59(j76.class, ScheduledExecutorService.class);
        t59[] t59VarArr3 = {new t59(j76.class, ExecutorService.class), new t59(j76.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(t59Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            x2f.a(t59VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, t59VarArr3);
        vr2 vr2Var3 = new vr2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new xt3((byte) 14), hashSet9);
        ur2 a2 = vr2.a(new t59(nec.class, Executor.class));
        a2.f = new xt3((byte) 15);
        return Arrays.asList(vr2Var, vr2Var2, vr2Var3, a2.b());
    }
}
