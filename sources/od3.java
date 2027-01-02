// default package

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class od3 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ od3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // omf
    public final void run() {
        switch (this.a) {
            case 0:
                td3 td3Var = (td3) this.c;
                long j = this.b;
                synchronized (td3Var) {
                    while (td3Var.h.d() < td3Var.h.c && td3Var.i.f() <= j) {
                        eue eueVar = td3Var.h;
                        ArrayDeque arrayDeque = eueVar.b;
                        d7i.q(!arrayDeque.isEmpty());
                        eueVar.a.add((x05) arrayDeque.remove());
                        td3Var.i.k();
                        long k = td3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        kng.d();
                    }
                    td3Var.c();
                }
                return;
            case 1:
                ce3 ce3Var = (ce3) this.c;
                long j2 = this.b;
                ji4 ji4Var = ce3Var.k;
                q05 q05Var = ce3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = ji4Var.k;
                ji4Var.h.h();
                if (ji4Var.o == null) {
                    d7i.q(!ji4Var.p);
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    yye yyeVar = (yye) concurrentLinkedQueue.remove();
                    ji4Var.i(q05Var, yyeVar.a, yyeVar.b, j2);
                    if (concurrentLinkedQueue.isEmpty() && ji4Var.t) {
                        ll2 ll2Var = ji4Var.w;
                        ll2Var.getClass();
                        ll2Var.C();
                        ji4Var.t = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                ji4 ji4Var2 = (ji4) this.c;
                long j3 = this.b;
                du4 du4Var = ji4Var2.m;
                eue eueVar2 = ji4Var2.l;
                d7i.q(ji4Var2.o != null);
                while (eueVar2.d() < eueVar2.c && du4Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = eueVar2.b;
                    d7i.q(!arrayDeque2.isEmpty());
                    eueVar2.a.add((x05) arrayDeque2.remove());
                    du4Var.k();
                    long k2 = ji4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    kng.d();
                    ji4Var2.u.j();
                }
                return;
        }
    }
}
