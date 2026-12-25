// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u4d implements t5g {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public u4d() {
        this.a = -1L;
        this.f = new t4d(this);
        this.c = new ArrayList();
    }

    public final void a() {
        if (this.b) {
            ArrayList arrayList = (ArrayList) this.c;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((s4d) obj).b();
            }
            this.b = false;
        }
    }

    public final void b() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s4d s4dVar = (s4d) obj;
            long j = this.a;
            if (j >= 0) {
                s4dVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) s4dVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((w4d) this.e) != null) {
                s4dVar.d((t4d) this.f);
            }
            View view2 = (View) s4dVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // t5g
    public final tz zza() {
        aef aefVar = (aef) this.c;
        long j = this.a;
        rwf rwfVar = (rwf) this.d;
        boolean z = this.b;
        t26 t26Var = (t26) this.e;
        w6g w6gVar = (w6g) this.f;
        boolean z2 = false;
        pq2 pq2Var = new pq2((byte) 23, z2);
        x3e x3eVar = new x3e((byte) 16);
        x3eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        x3eVar.c = rwfVar;
        x3eVar.d = Boolean.valueOf(z);
        pq2Var.b = new fvf(x3eVar);
        aef.x.getClass();
        Bitmap bitmap = t26Var.a;
        rjf.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        t7b t7bVar = new t7b((byte) 26, z2);
        t7bVar.b = ruf.b;
        t7bVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        pq2Var.c = new uuf(t7bVar);
        pq2Var.d = aefVar.e.a();
        if (w6gVar != null) {
            ArrayList arrayList = w6gVar.d;
            v0e v0eVar = l1e.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            msf.a(length, array);
            pq2Var.f = l1e.m(length, array);
            ArrayList arrayList2 = w6gVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    u6g u6gVar = (u6g) obj;
                    qqa qqaVar = new qqa((byte) 22, z2);
                    qqaVar.b = Integer.valueOf(u6gVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    qqaVar.c = Integer.valueOf(u6gVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    qqaVar.d = Integer.valueOf(u6gVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    qqaVar.e = Integer.valueOf(u6gVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    o3g o3gVar = new o3g(qqaVar);
                    int i3 = i + 1;
                    int length2 = objArr.length;
                    if (length2 < i3) {
                        int i4 = length2 + (length2 >> 1) + 1;
                        if (i4 < i3) {
                            i4 = Integer.highestOneBit(i) << 1;
                        }
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    objArr[i] = o3gVar;
                    i = i3;
                }
                pq2Var.e = l1e.m(i, objArr);
            }
        }
        ehc ehcVar = new ehc((byte) 4);
        ehcVar.d = awf.b;
        ehcVar.g = new m2g(pq2Var);
        return new tz(ehcVar, 0);
    }

    public /* synthetic */ u4d(aef aefVar, long j, rwf rwfVar, boolean z, t26 t26Var, w6g w6gVar) {
        this.c = aefVar;
        this.a = j;
        this.d = rwfVar;
        this.b = z;
        this.e = t26Var;
        this.f = w6gVar;
    }
}
