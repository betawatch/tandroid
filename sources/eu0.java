// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class eu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ eu0(nu0 nu0Var, long j, byte b) {
        this.a = b;
        this.b = nu0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final nu0 nu0Var = this.b;
                final long j = this.c;
                pm.h3(new Runnable() { // from class: gu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        nu0 nu0Var2 = nu0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof wrd;
                                HashMap hashMap = nu0Var2.c;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (wrd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                nu0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                jq7.f(nu0Var2.a).k(jq7.I3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof wrd;
                                HashMap hashMap2 = nu0Var2.e;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (wrd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                nu0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                jq7.f(nu0Var2.a).k(jq7.I3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final nu0 nu0Var2 = this.b;
                final long j2 = this.c;
                pm.h3(new Runnable() { // from class: gu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        nu0 nu0Var22 = nu0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof wrd;
                                HashMap hashMap = nu0Var22.c;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (wrd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                nu0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                jq7.f(nu0Var22.a).k(jq7.I3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof wrd;
                                HashMap hashMap2 = nu0Var22.e;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (wrd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                nu0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                jq7.f(nu0Var22.a).k(jq7.I3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
