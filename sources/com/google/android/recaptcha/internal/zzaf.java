package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzaf extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(zzaj zzajVar, String str, zzhk zzhkVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, x13Var);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        zzxx zzp;
        List list;
        int i = this.zza;
        jmf.b(obj);
        if (i == 0) {
            s23 s23Var = (s23) this.zze;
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
                arrayList2.add(bje.b(s23Var, new zzae(this.zzd, (zzar) arrayList3.get(i2), str, arrayList, null)));
            }
            h86[] h86VarArr = (h86[]) arrayList2.toArray(new h86[0]);
            h86[] h86VarArr2 = (h86[]) Arrays.copyOf(h86VarArr, h86VarArr.length);
            this.zza = 1;
            Object c = wge.c(h86VarArr2, this);
            t23 t23Var = t23.a;
            if (c == t23Var) {
                return t23Var;
            }
        }
        zzp = this.zzb.zzp(this.zzc);
        return new uv9(zzp);
    }
}
