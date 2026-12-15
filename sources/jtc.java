// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jtc implements guf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public jtc() {
        this.a = -1L;
        this.f = new itc(this);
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
                ((htc) obj).b();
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
            htc htcVar = (htc) obj;
            long j = this.a;
            if (j >= 0) {
                htcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) htcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((ltc) this.e) != null) {
                htcVar.d((itc) this.f);
            }
            View view2 = (View) htcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // guf
    public final oy zza() {
        l2f l2fVar = (l2f) this.c;
        long j = this.a;
        clf clfVar = (clf) this.d;
        boolean z = this.b;
        sw5 sw5Var = (sw5) this.e;
        jvf jvfVar = (jvf) this.f;
        byte b = 21;
        boolean z2 = false;
        mo2 mo2Var = new mo2(b, z2);
        zxd zxdVar = new zxd((byte) 12);
        zxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        zxdVar.c = clfVar;
        zxdVar.d = Boolean.valueOf(z);
        mo2Var.b = new rjf(zxdVar);
        l2f.x.getClass();
        Bitmap bitmap = sw5Var.a;
        j7f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qgc qgcVar = new qgc(b, z2);
        qgcVar.b = djf.b;
        qgcVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        mo2Var.c = new gjf(qgcVar);
        mo2Var.d = l2fVar.e.a();
        if (jvfVar != null) {
            ArrayList arrayList = jvfVar.d;
            epd epdVar = upd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            jgf.a(length, array);
            mo2Var.f = upd.m(length, array);
            ArrayList arrayList2 = jvfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    hvf hvfVar = (hvf) obj;
                    zha zhaVar = new zha(b, z2);
                    zhaVar.b = Integer.valueOf(hvfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zhaVar.c = Integer.valueOf(hvfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zhaVar.d = Integer.valueOf(hvfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zhaVar.e = Integer.valueOf(hvfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    bsf bsfVar = new bsf(zhaVar);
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
                    objArr[i] = bsfVar;
                    i = i3;
                }
                mo2Var.e = upd.m(i, objArr);
            }
        }
        gh4 gh4Var = new gh4();
        gh4Var.c = lkf.b;
        gh4Var.f = new zqf(mo2Var);
        return new oy(gh4Var, 0);
    }

    public /* synthetic */ jtc(l2f l2fVar, long j, clf clfVar, boolean z, sw5 sw5Var, jvf jvfVar) {
        this.c = l2fVar;
        this.a = j;
        this.d = clfVar;
        this.b = z;
        this.e = sw5Var;
        this.f = jvfVar;
    }
}
