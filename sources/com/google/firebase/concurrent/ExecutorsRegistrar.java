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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final ee6 a = new ee6(new lu2((byte) 1));
    public static final ee6 b = new ee6(new lu2((byte) 2));
    public static final ee6 c = new ee6(new lu2((byte) 3));
    public static final ee6 d = new ee6(new lu2((byte) 4));

    public static lj3 a() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        detectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return new lj3(Executors.newFixedThreadPool(4, new o93("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kg9 kg9Var = new kg9(if0.class, ScheduledExecutorService.class);
        kg9[] kg9VarArr = {new kg9(if0.class, ExecutorService.class), new kg9(if0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(kg9Var);
        for (int i = 0; i < 2; i++) {
            pif.a(kg9VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, kg9VarArr);
        vt2 vt2Var = new vt2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new au3((byte) 16), hashSet3);
        kg9 kg9Var2 = new kg9(om0.class, ScheduledExecutorService.class);
        kg9[] kg9VarArr2 = {new kg9(om0.class, ExecutorService.class), new kg9(om0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(kg9Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            pif.a(kg9VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, kg9VarArr2);
        vt2 vt2Var2 = new vt2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new au3((byte) 17), hashSet6);
        kg9 kg9Var3 = new kg9(if6.class, ScheduledExecutorService.class);
        kg9[] kg9VarArr3 = {new kg9(if6.class, ExecutorService.class), new kg9(if6.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(kg9Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            pif.a(kg9VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, kg9VarArr3);
        vt2 vt2Var3 = new vt2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new au3((byte) 18), hashSet9);
        ut2 a2 = vt2.a(new kg9(krc.class, Executor.class));
        a2.f = new au3((byte) 19);
        return Arrays.asList(vt2Var, vt2Var2, vt2Var3, a2.b());
    }
}
