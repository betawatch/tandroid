package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzaf extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, p13Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            k23 k23Var = (k23) this.zze;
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
                arrayList2.add(i2g.b(k23Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            z76[] z76VarArr = (z76[]) arrayList2.toArray(new z76[0]);
            z76[] z76VarArr2 = (z76[]) Arrays.copyOf(z76VarArr, z76VarArr.length);
            this.zza = 1;
            Object c = j0g.c(z76VarArr2, this);
            l23 l23Var = l23.a;
            if (c == l23Var) {
                return l23Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new pv9(zzp);
    }
}
