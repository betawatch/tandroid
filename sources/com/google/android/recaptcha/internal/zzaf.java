package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzaf extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, dy2Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        l3f.b(obj);
        if (i == 0) {
            yy2 yy2Var = (yy2) this.zze;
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
                arrayList2.add(j0e.b(yy2Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            hy5[] hy5VarArr = (hy5[]) arrayList2.toArray(new hy5[0]);
            hy5[] hy5VarArr2 = (hy5[]) Arrays.copyOf(hy5VarArr, hy5VarArr.length);
            this.zza = 1;
            Object c = eyd.c(hy5VarArr2, this);
            zy2 zy2Var = zy2.a;
            if (c == zy2Var) {
                return zy2Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new cj9(zzp);
    }
}
