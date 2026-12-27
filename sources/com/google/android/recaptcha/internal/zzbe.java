package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzbe extends uyb implements j15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbo zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbe(zzbo zzboVar, o13 o13Var) {
        super(2, o13Var);
        this.zzc = zzboVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzbe(this.zzc, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbe) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v29, types: [fce, java.lang.Object] */
    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        zzcd zzcdVar;
        ap9 ap9Var;
        try {
            if (this.zzb != 0) {
                ap9Var = (ap9) this.zza;
                c4h.b(obj);
            } else {
                c4h.b(obj);
                ap9Var = new ap9();
                zzbd zzbdVar = new zzbd(this.zzc, ap9Var, null);
                this.zza = ap9Var;
                this.zzb = 1;
                Object a = y7h.a(60000L, zzbdVar, this);
                k23 k23Var = k23.a;
                if (a == k23Var) {
                    return k23Var;
                }
            }
            this = fce.a;
            return this;
        } catch (Exception e) {
            zzbo zzboVar = this.zzc;
            eu2 zzf = zzboVar.zzf();
            Throwable th = (Throwable) ap9Var.a;
            if (th == null) {
                th = e;
            }
            ((fu2) zzf).P(th);
            zzboVar.zzc = zzbp.zza;
            zzce zzceVar = zzce.zzb;
            Throwable th2 = (Throwable) ap9Var.a;
            if (th2 == null) {
                th2 = e;
            }
            if (th2 instanceof StandardIntegrityException) {
                int errorCode = ((StandardIntegrityException) th2).getErrorCode();
                if (errorCode == -100) {
                    zzcdVar = zzcd.zzaV;
                } else if (errorCode == -12) {
                    zzcdVar = zzcd.zzaO;
                } else if (errorCode == -3) {
                    zzcdVar = zzcd.zzaI;
                } else if (errorCode == -2) {
                    zzcdVar = zzcd.zzaH;
                } else if (errorCode != -1) {
                    switch (errorCode) {
                        case -19:
                            zzcdVar = zzcd.zzaU;
                            break;
                        case -18:
                            zzcdVar = zzcd.zzaT;
                            break;
                        case -17:
                            zzcdVar = zzcd.zzaS;
                            break;
                        case -16:
                            zzcdVar = zzcd.zzaR;
                            break;
                        case -15:
                            zzcdVar = zzcd.zzaQ;
                            break;
                        case -14:
                            zzcdVar = zzcd.zzaP;
                            break;
                        default:
                            switch (errorCode) {
                                case -9:
                                    zzcdVar = zzcd.zzaN;
                                    break;
                                case -8:
                                    zzcdVar = zzcd.zzaM;
                                    break;
                                case -7:
                                    zzcdVar = zzcd.zzaL;
                                    break;
                                case -6:
                                    zzcdVar = zzcd.zzaK;
                                    break;
                                case -5:
                                    zzcdVar = zzcd.zzaJ;
                                    break;
                                default:
                                    zzcdVar = zzcd.zza;
                                    break;
                            }
                    }
                } else {
                    zzcdVar = zzcd.zzaG;
                }
            } else {
                zzcdVar = zzcd.zza;
            }
            throw new zzcg(zzceVar, zzcdVar, e.getMessage(), null, 8, null);
        }
    }
}
