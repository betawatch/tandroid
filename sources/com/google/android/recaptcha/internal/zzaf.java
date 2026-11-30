package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzaf extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, ix2Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        k0f.b(obj);
        if (i == 0) {
            dy2 dy2Var = (dy2) this.zze;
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
                arrayList2.add(cxd.b(dy2Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            fw5[] fw5VarArr = (fw5[]) arrayList2.toArray(new fw5[0]);
            fw5[] fw5VarArr2 = (fw5[]) Arrays.copyOf(fw5VarArr, fw5VarArr.length);
            this.zza = 1;
            Object c = lud.c(fw5VarArr2, this);
            ey2 ey2Var = ey2.a;
            if (c == ey2Var) {
                return ey2Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new rg9(zzp);
    }
}
