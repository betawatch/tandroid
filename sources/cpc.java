// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cpc implements xpf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public cpc() {
        this.a = -1L;
        this.f = new bpc(this);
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
                ((apc) obj).b();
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
            apc apcVar = (apc) obj;
            long j = this.a;
            if (j >= 0) {
                apcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) apcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((epc) this.e) != null) {
                apcVar.d((bpc) this.f);
            }
            View view2 = (View) apcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // xpf
    public final dy zza() {
        cye cyeVar = (cye) this.c;
        long j = this.a;
        ugf ugfVar = (ugf) this.d;
        boolean z = this.b;
        cu5 cu5Var = (cu5) this.e;
        arf arfVar = (arf) this.f;
        boolean z2 = false;
        rn2 rn2Var = new rn2((byte) 21, z2);
        myd mydVar = new myd((byte) 10);
        mydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        mydVar.c = ugfVar;
        mydVar.d = Boolean.valueOf(z);
        rn2Var.b = new iff(mydVar);
        cye.x.getClass();
        Bitmap bitmap = cu5Var.a;
        u2f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        pib pibVar = new pib((byte) 23, z2);
        pibVar.b = vef.b;
        pibVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        rn2Var.c = new yef(pibVar);
        rn2Var.d = cyeVar.e.a();
        if (arfVar != null) {
            ArrayList arrayList = arfVar.d;
            vkd vkdVar = lld.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            vbf.a(length, array);
            rn2Var.f = lld.m(length, array);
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
                    c5d c5dVar = new c5d((byte) 20, z2);
                    c5dVar.b = Integer.valueOf(yqfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    c5dVar.c = Integer.valueOf(yqfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    c5dVar.d = Integer.valueOf(yqfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    c5dVar.e = Integer.valueOf(yqfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    snf snfVar = new snf(c5dVar);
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
                rn2Var.e = lld.m(i, objArr);
            }
        }
        yf4 yf4Var = new yf4();
        yf4Var.c = dgf.b;
        yf4Var.f = new qmf(rn2Var);
        return new dy(yf4Var, 0);
    }

    public /* synthetic */ cpc(cye cyeVar, long j, ugf ugfVar, boolean z, cu5 cu5Var, arf arfVar) {
        this.c = cyeVar;
        this.a = j;
        this.d = ugfVar;
        this.b = z;
        this.e = cu5Var;
        this.f = arfVar;
    }
}
