// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eoc implements xof {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public eoc() {
        this.a = -1L;
        this.f = new doc(this);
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
                ((coc) obj).b();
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
            coc cocVar = (coc) obj;
            long j = this.a;
            if (j >= 0) {
                cocVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) cocVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((goc) this.e) != null) {
                cocVar.d((doc) this.f);
            }
            View view2 = (View) cocVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // xof
    public final px zza() {
        exe exeVar = (exe) this.c;
        long j = this.a;
        uff uffVar = (uff) this.d;
        boolean z = this.b;
        jt5 jt5Var = (jt5) this.e;
        aqf aqfVar = (aqf) this.f;
        byte b = 21;
        boolean z2 = false;
        dn2 dn2Var = new dn2(b, z2);
        mxd mxdVar = new mxd((byte) 10);
        mxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        mxdVar.c = uffVar;
        mxdVar.d = Boolean.valueOf(z);
        dn2Var.b = new ief(mxdVar);
        exe.l.getClass();
        Bitmap bitmap = jt5Var.a;
        w1f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        pob pobVar = new pob(b, z2);
        pobVar.b = vdf.b;
        pobVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        dn2Var.c = new ydf(pobVar);
        dn2Var.d = exeVar.e.a();
        if (aqfVar != null) {
            ArrayList arrayList = aqfVar.d;
            vjd vjdVar = lkd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            vaf.a(length, array);
            dn2Var.f = lkd.m(length, array);
            ArrayList arrayList2 = aqfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ypf ypfVar = (ypf) obj;
                    d4d d4dVar = new d4d((byte) 20, z2);
                    d4dVar.b = Integer.valueOf(ypfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d4dVar.c = Integer.valueOf(ypfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d4dVar.d = Integer.valueOf(ypfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    d4dVar.e = Integer.valueOf(ypfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    smf smfVar = new smf(d4dVar);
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
                    objArr[i] = smfVar;
                    i = i3;
                }
                dn2Var.e = lkd.m(i, objArr);
            }
        }
        ef4 ef4Var = new ef4();
        ef4Var.c = dff.b;
        ef4Var.f = new qlf(dn2Var);
        return new px(ef4Var, 0);
    }

    public /* synthetic */ eoc(exe exeVar, long j, uff uffVar, boolean z, jt5 jt5Var, aqf aqfVar) {
        this.c = exeVar;
        this.a = j;
        this.d = uffVar;
        this.b = z;
        this.e = jt5Var;
        this.f = aqfVar;
    }
}
