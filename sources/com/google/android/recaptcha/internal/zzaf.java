package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzaf extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, fy2Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        w0f.b(obj);
        if (i == 0) {
            az2 az2Var = (az2) this.zze;
            ArrayList arrayList = new ArrayList();
            zzaj zzajVar = this.zzb;
            String str = this.zzc;
            zzajVar.zzn().put(str, arrayList);
            ArrayList arrayList2 = new ArrayList();
            list = zzajVar.zza;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzar) obj2).zzi()) {
                    arrayList3.add(obj2);
                }
            }
            int size = arrayList3.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add(vxd.b(az2Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            ax5[] ax5VarArr = (ax5[]) arrayList2.toArray(new ax5[0]);
            ax5[] ax5VarArr2 = (ax5[]) Arrays.copyOf(ax5VarArr, ax5VarArr.length);
            this.zza = 1;
            Object c = uvd.c(ax5VarArr2, this);
            bz2 bz2Var = bz2.a;
            if (c == bz2Var) {
                return bz2Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new bh9(zzp);
    }
}
