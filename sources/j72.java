// default package

import android.content.Intent;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j72 implements b32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;
    public final /* synthetic */ fq7 c;

    public /* synthetic */ j72(fq7 fq7Var, f12 f12Var, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.b = f12Var;
    }

    @Override // b32
    public final void D() {
        byte b = this.a;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    ((k72) fq7Var).d.n1.startActivityForResult(intent, 21);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                try {
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    intent2.setType("*/*");
                    ((ch9) fq7Var).startActivityForResult(intent2, 21);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
        }
    }

    @Override // b32
    public final void Z() {
        byte b = this.a;
    }

    @Override // b32
    public final void h(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        byte b = this.a;
        f12 f12Var = this.b;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                ni9 ni9Var = ((k72) fq7Var).N;
                if (!arrayList.isEmpty()) {
                    ni9Var.h2((String) arrayList.get(0));
                } else if (!arrayList3.isEmpty()) {
                    n57 n57Var = (n57) arrayList3.get(0);
                    ni9Var.getClass();
                    if (n57Var != null && n57Var.I0() != null) {
                        dsb I0 = n57Var.I0();
                        a9c a9cVar = n57Var.k;
                        ni9Var.g2(I0, a9cVar != null ? a9cVar.attachPath : null);
                    }
                }
                f12Var.V(true);
                break;
            default:
                ch9 ch9Var = (ch9) fq7Var;
                if (!arrayList.isEmpty()) {
                    ch9Var.T.h2((String) arrayList.get(0));
                } else if (!arrayList3.isEmpty()) {
                    ni9 ni9Var2 = ch9Var.T;
                    n57 n57Var2 = (n57) arrayList3.get(0);
                    ni9Var2.getClass();
                    if (n57Var2 != null && n57Var2.I0() != null) {
                        dsb I02 = n57Var2.I0();
                        a9c a9cVar2 = n57Var2.k;
                        ni9Var2.g2(I02, a9cVar2 != null ? a9cVar2.attachPath : null);
                    }
                }
                f12Var.V(true);
                break;
        }
    }

    @Override // b32
    public final void i(ArrayList arrayList, boolean z, int i, long j) {
        byte b = this.a;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void a(ArrayList arrayList, boolean z, int i, long j) {
    }

    private final void b(ArrayList arrayList, boolean z, int i, long j) {
    }
}
