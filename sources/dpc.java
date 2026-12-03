// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dpc implements ypf {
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

    @Override // ypf
    public final dy zza() {
        dye dyeVar = (dye) this.c;
        long j = this.a;
        vgf vgfVar = (vgf) this.d;
        boolean z = this.b;
        du5 du5Var = (du5) this.e;
        brf brfVar = (brf) this.f;
        boolean z2 = false;
        rn2 rn2Var = new rn2((byte) 21, z2);
        nyd nydVar = new nyd((byte) 10);
        nydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        nydVar.c = vgfVar;
        nydVar.d = Boolean.valueOf(z);
        rn2Var.b = new jff(nydVar);
        dye.x.getClass();
        Bitmap bitmap = du5Var.a;
        v2f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qib qibVar = new qib((byte) 23, z2);
        qibVar.b = wef.b;
        qibVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        rn2Var.c = new zef(qibVar);
        rn2Var.d = dyeVar.e.a();
        if (brfVar != null) {
            ArrayList arrayList = brfVar.d;
            wkd wkdVar = mld.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            wbf.a(length, array);
            rn2Var.f = mld.m(length, array);
            ArrayList arrayList2 = brfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    zqf zqfVar = (zqf) obj;
                    d5d d5dVar = new d5d((byte) 20, z2);
                    d5dVar.b = Integer.valueOf(zqfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d5dVar.c = Integer.valueOf(zqfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d5dVar.d = Integer.valueOf(zqfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d5dVar.e = Integer.valueOf(zqfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    tnf tnfVar = new tnf(d5dVar);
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
                    objArr[i] = tnfVar;
                    i = i3;
                }
                rn2Var.e = mld.m(i, objArr);
            }
        }
        zf4 zf4Var = new zf4();
        zf4Var.c = egf.b;
        zf4Var.f = new rmf(rn2Var);
        return new dy(zf4Var, 0);
    }

    public /* synthetic */ dpc(dye dyeVar, long j, vgf vgfVar, boolean z, du5 du5Var, brf brfVar) {
        this.c = dyeVar;
        this.a = j;
        this.d = vgfVar;
        this.b = z;
        this.e = du5Var;
        this.f = brfVar;
    }
}
