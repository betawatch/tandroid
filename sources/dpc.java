// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dpc implements xpf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public dpc() {
        this.a = -1L;
        this.f = new cpc(this);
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
                ((bpc) obj).b();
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
            bpc bpcVar = (bpc) obj;
            long j = this.a;
            if (j >= 0) {
                bpcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) bpcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((fpc) this.e) != null) {
                bpcVar.d((cpc) this.f);
            }
            View view2 = (View) bpcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // xpf
    public final ey zza() {
        cye cyeVar = (cye) this.c;
        long j = this.a;
        ugf ugfVar = (ugf) this.d;
        boolean z = this.b;
        eu5 eu5Var = (eu5) this.e;
        arf arfVar = (arf) this.f;
        boolean z2 = false;
        sn2 sn2Var = new sn2((byte) 21, z2);
        myd mydVar = new myd((byte) 10);
        mydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        mydVar.c = ugfVar;
        mydVar.d = Boolean.valueOf(z);
        sn2Var.b = new iff(mydVar);
        cye.x.getClass();
        Bitmap bitmap = eu5Var.a;
        u2f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qib qibVar = new qib((byte) 23, z2);
        qibVar.b = vef.b;
        qibVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        sn2Var.c = new yef(qibVar);
        sn2Var.d = cyeVar.e.a();
        if (arfVar != null) {
            ArrayList arrayList = arfVar.d;
            vkd vkdVar = lld.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            vbf.a(length, array);
            sn2Var.f = lld.m(length, array);
            ArrayList arrayList2 = arfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    yqf yqfVar = (yqf) obj;
                    d5d d5dVar = new d5d((byte) 20, z2);
                    d5dVar.b = Integer.valueOf(yqfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d5dVar.c = Integer.valueOf(yqfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d5dVar.d = Integer.valueOf(yqfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d5dVar.e = Integer.valueOf(yqfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    snf snfVar = new snf(d5dVar);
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
                    objArr[i] = snfVar;
                    i = i3;
                }
                sn2Var.e = lld.m(i, objArr);
            }
        }
        ag4 ag4Var = new ag4();
        ag4Var.c = dgf.b;
        ag4Var.f = new qmf(sn2Var);
        return new ey(ag4Var, 0);
    }

    public /* synthetic */ dpc(cye cyeVar, long j, ugf ugfVar, boolean z, eu5 eu5Var, arf arfVar) {
        this.c = cyeVar;
        this.a = j;
        this.d = ugfVar;
        this.b = z;
        this.e = eu5Var;
        this.f = arfVar;
    }
}
