// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class btc implements wtf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public btc() {
        this.a = -1L;
        this.f = new atc(this);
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
                ((zsc) obj).b();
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
            zsc zscVar = (zsc) obj;
            long j = this.a;
            if (j >= 0) {
                zscVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) zscVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((dtc) this.e) != null) {
                zscVar.d((atc) this.f);
            }
            View view2 = (View) zscVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // wtf
    public final oy zza() {
        b2f b2fVar = (b2f) this.c;
        long j = this.a;
        skf skfVar = (skf) this.d;
        boolean z = this.b;
        qw5 qw5Var = (qw5) this.e;
        zuf zufVar = (zuf) this.f;
        byte b = 21;
        boolean z2 = false;
        mo2 mo2Var = new mo2(b, z2);
        pxd pxdVar = new pxd((byte) 12);
        pxdVar.b = Long.valueOf(j & Long.MAX_VALUE);
        pxdVar.c = skfVar;
        pxdVar.d = Boolean.valueOf(z);
        mo2Var.b = new hjf(pxdVar);
        b2f.x.getClass();
        Bitmap bitmap = qw5Var.a;
        z6f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        bza bzaVar = new bza((byte) 25, z2);
        bzaVar.b = tif.b;
        bzaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        mo2Var.c = new wif(bzaVar);
        mo2Var.d = b2fVar.e.a();
        if (zufVar != null) {
            ArrayList arrayList = zufVar.d;
            uod uodVar = kpd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            zff.a(length, array);
            mo2Var.f = kpd.m(length, array);
            ArrayList arrayList2 = zufVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    xuf xufVar = (xuf) obj;
                    wha whaVar = new wha(b, z2);
                    whaVar.b = Integer.valueOf(xufVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    whaVar.c = Integer.valueOf(xufVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    whaVar.d = Integer.valueOf(xufVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    whaVar.e = Integer.valueOf(xufVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    rrf rrfVar = new rrf(whaVar);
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
                    objArr[i] = rrfVar;
                    i = i3;
                }
                mo2Var.e = kpd.m(i, objArr);
            }
        }
        eh4 eh4Var = new eh4();
        eh4Var.c = bkf.b;
        eh4Var.f = new pqf(mo2Var);
        return new oy(eh4Var, 0);
    }

    public /* synthetic */ btc(b2f b2fVar, long j, skf skfVar, boolean z, qw5 qw5Var, zuf zufVar) {
        this.c = b2fVar;
        this.a = j;
        this.d = skfVar;
        this.b = z;
        this.e = qw5Var;
        this.f = zufVar;
    }
}
