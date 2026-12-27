package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzaf extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, o13Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            j23 j23Var = (j23) this.zze;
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
                arrayList2.add(z0g.b(j23Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            x76[] x76VarArr = (x76[]) arrayList2.toArray(new x76[0]);
            x76[] x76VarArr2 = (x76[]) Arrays.copyOf(x76VarArr, x76VarArr.length);
            this.zza = 1;
            Object c = vyf.c(x76VarArr2, this);
            k23 k23Var = k23.a;
            if (c == k23Var) {
                return k23Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new qu9(zzp);
    }
}
