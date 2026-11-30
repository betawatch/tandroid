package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzbe extends oib implements ft4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbo zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbe(zzbo zzboVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzc = zzboVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzbe(this.zzc, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbe) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v29, types: [java.lang.Object, xbc] */
    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        zzcd zzcdVar;
        xa9 xa9Var;
        try {
            if (this.zzb != 0) {
                xa9Var = (xa9) this.zza;
                k0f.b(obj);
            } else {
                k0f.b(obj);
                xa9Var = new xa9();
                zzbd zzbdVar = new zzbd(this.zzc, xa9Var, null);
                this.zza = xa9Var;
                this.zzb = 1;
                Object a = e3f.a(60000L, zzbdVar, this);
                ey2 ey2Var = ey2.a;
                if (a == ey2Var) {
                    return ey2Var;
                }
            }
            this = xbc.a;
            return this;
        } catch (Exception e) {
            zzbo zzboVar = this.zzc;
            dq2 zzf = zzboVar.zzf();
            Throwable th = (Throwable) xa9Var.a;
            if (th == null) {
                th = e;
            }
            ((eq2) zzf).P(th);
            zzboVar.zzc = zzbp.zza;
            zzce zzceVar = zzce.zzb;
            Throwable th2 = (Throwable) xa9Var.a;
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
