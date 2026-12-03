package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzaf extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, xy2Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            sz2 sz2Var = (sz2) this.zze;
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
                arrayList2.add(j1e.b(sz2Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            cz5[] cz5VarArr = (cz5[]) arrayList2.toArray(new cz5[0]);
            cz5[] cz5VarArr2 = (cz5[]) Arrays.copyOf(cz5VarArr, cz5VarArr.length);
            this.zza = 1;
            Object c = ezd.c(cz5VarArr2, this);
            tz2 tz2Var = tz2.a;
            if (c == tz2Var) {
                return tz2Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new sj9(zzp);
    }
}
