// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class uwc implements sxf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public uwc() {
        this.a = -1L;
        this.f = new twc(this);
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
                ((swc) obj).b();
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
            swc swcVar = (swc) obj;
            long j = this.a;
            if (j >= 0) {
                swcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) swcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((wwc) this.e) != null) {
                swcVar.d((twc) this.f);
            }
            View view2 = (View) swcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // sxf
    public final oy zza() {
        x5f x5fVar = (x5f) this.c;
        long j = this.a;
        oof oofVar = (oof) this.d;
        boolean z = this.b;
        fx5 fx5Var = (fx5) this.e;
        vyf vyfVar = (vyf) this.f;
        boolean z2 = false;
        ko2 ko2Var = new ko2((byte) 20, z2);
        b0e b0eVar = new b0e((byte) 13);
        b0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        b0eVar.c = oofVar;
        b0eVar.d = Boolean.valueOf(z);
        ko2Var.b = new dnf(b0eVar);
        x5f.x.getClass();
        Bitmap bitmap = fx5Var.a;
        raf.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        zob zobVar = new zob((byte) 23, z2);
        zobVar.b = pmf.b;
        zobVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ko2Var.c = new smf(zobVar);
        ko2Var.d = x5fVar.e.a();
        if (vyfVar != null) {
            ArrayList arrayList = vyfVar.d;
            qsd qsdVar = gtd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            sjf.a(length, array);
            ko2Var.f = gtd.m(length, array);
            ArrayList arrayList2 = vyfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    tyf tyfVar = (tyf) obj;
                    yja yjaVar = new yja((byte) 21, z2);
                    yjaVar.b = Integer.valueOf(tyfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    yjaVar.c = Integer.valueOf(tyfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    yjaVar.d = Integer.valueOf(tyfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    yjaVar.e = Integer.valueOf(tyfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    nvf nvfVar = new nvf(yjaVar);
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
                    objArr[i] = nvfVar;
                    i = i3;
                }
                ko2Var.e = gtd.m(i, objArr);
            }
        }
        qac qacVar = new qac((byte) 4);
        qacVar.d = xnf.b;
        qacVar.g = new luf(ko2Var);
        return new oy(qacVar, 0);
    }

    public /* synthetic */ uwc(x5f x5fVar, long j, oof oofVar, boolean z, fx5 fx5Var, vyf vyfVar) {
        this.c = x5fVar;
        this.a = j;
        this.d = oofVar;
        this.b = z;
        this.e = fx5Var;
        this.f = vyfVar;
    }
}
