package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzaf extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, v03Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        wjf.b(obj);
        if (i == 0) {
            q13 q13Var = (q13) this.zze;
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
                arrayList2.add(lge.b(q13Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            z66[] z66VarArr = (z66[]) arrayList2.toArray(new z66[0]);
            z66[] z66VarArr2 = (z66[]) Arrays.copyOf(z66VarArr, z66VarArr.length);
            this.zza = 1;
            Object c = gee.c(z66VarArr2, this);
            r13 r13Var = r13.a;
            if (c == r13Var) {
                return r13Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new du9(zzp);
    }
}
