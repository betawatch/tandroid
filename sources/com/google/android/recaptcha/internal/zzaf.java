package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzaf extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, v13Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            q23 q23Var = (q23) this.zze;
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
                arrayList2.add(the.b(q23Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            e86[] e86VarArr = (e86[]) arrayList2.toArray(new e86[0]);
            e86[] e86VarArr2 = (e86[]) Arrays.copyOf(e86VarArr, e86VarArr.length);
            this.zza = 1;
            Object c = ufe.c(e86VarArr2, this);
            r23 r23Var = r23.a;
            if (c == r23Var) {
                return r23Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new uu9(zzp);
    }
}
