// default package

import java.io.Serializable;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ub5 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uc5 b;
    public final /* synthetic */ lvc c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ub5(uc5 uc5Var, kg2 kg2Var, lvc lvcVar, String str, byte[] bArr, JSONArray jSONArray, j2d j2dVar) {
        this.b = uc5Var;
        this.f = kg2Var;
        this.c = lvcVar;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = j2dVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        uc5 uc5Var = this.b;
        switch (b) {
            case 0:
                ca5 ca5Var = (ca5) this.f;
                pa5 pa5Var = (pa5) this.g;
                lvc lvcVar = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                qc5 qc5Var = (qc5) this.h;
                cmd cmdVar = (cmd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uc5Var.getClass();
                if (tL_error == null && cmdVar != null) {
                    Utilities.e.b(new lp0((Object) uc5Var, (Object) pa5Var, (Object) lvcVar, (Serializable) str, (Object) bArr, (Object) qc5Var, (Object) cmdVar, (Object) ca5Var, (byte) 4));
                    break;
                } else {
                    ca5Var.a(uc5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                kg2 kg2Var = (kg2) this.f;
                lvc lvcVar2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                j2d j2dVar = (j2d) this.h;
                pa5 pa5Var2 = (pa5) obj;
                String str3 = (String) obj2;
                uc5Var.getClass();
                if (str3 == null && pa5Var2 != null) {
                    pa5 b2 = pa5Var2.b();
                    Utilities.e.b(new lp0((Object) uc5Var, (Object) b2, (Object) lvcVar2, (Serializable) str2, (Object) bArr2, (Object) jSONArray, (Object) j2dVar, (Object) new kg2(b2, kg2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    kg2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ ub5(uc5 uc5Var, ca5 ca5Var, pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, qc5 qc5Var) {
        this.b = uc5Var;
        this.f = ca5Var;
        this.g = pa5Var;
        this.c = lvcVar;
        this.d = str;
        this.e = bArr;
        this.h = qc5Var;
    }
}
