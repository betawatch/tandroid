// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ioc implements yof {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public ioc() {
        this.a = -1L;
        this.f = new hoc(this);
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
                ((goc) obj).b();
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
            goc gocVar = (goc) obj;
            long j = this.a;
            if (j >= 0) {
                gocVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) gocVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((koc) this.e) != null) {
                gocVar.d((hoc) this.f);
            }
            View view2 = (View) gocVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // yof
    public final px zza() {
        fxe fxeVar = (fxe) this.c;
        long j = this.a;
        vff vffVar = (vff) this.d;
        boolean z = this.b;
        it5 it5Var = (it5) this.e;
        bqf bqfVar = (bqf) this.f;
        byte b = 21;
        boolean z2 = false;
        dn2 dn2Var = new dn2(b, z2);
        nxd nxdVar = new nxd((byte) 10);
        nxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        nxdVar.c = vffVar;
        nxdVar.d = Boolean.valueOf(z);
        dn2Var.b = new jef(nxdVar);
        fxe.l.getClass();
        Bitmap bitmap = it5Var.a;
        x1f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qob qobVar = new qob(b, z2);
        qobVar.b = wdf.b;
        qobVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        dn2Var.c = new zdf(qobVar);
        dn2Var.d = fxeVar.e.a();
        if (bqfVar != null) {
            ArrayList arrayList = bqfVar.d;
            wjd wjdVar = mkd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            waf.a(length, array);
            dn2Var.f = mkd.m(length, array);
            ArrayList arrayList2 = bqfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    zpf zpfVar = (zpf) obj;
                    e4d e4dVar = new e4d((byte) 20, z2);
                    e4dVar.b = Integer.valueOf(zpfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    e4dVar.c = Integer.valueOf(zpfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    e4dVar.d = Integer.valueOf(zpfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    e4dVar.e = Integer.valueOf(zpfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    tmf tmfVar = new tmf(e4dVar);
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
                    objArr[i] = tmfVar;
                    i = i3;
                }
                dn2Var.e = mkd.m(i, objArr);
            }
        }
        df4 df4Var = new df4();
        df4Var.c = eff.b;
        df4Var.f = new rlf(dn2Var);
        return new px(df4Var, 0);
    }

    public /* synthetic */ ioc(fxe fxeVar, long j, vff vffVar, boolean z, it5 it5Var, bqf bqfVar) {
        this.c = fxeVar;
        this.a = j;
        this.d = vffVar;
        this.b = z;
        this.e = it5Var;
        this.f = bqfVar;
    }
}
