// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b12 implements o32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o32
    public final void E() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) obj;
                o32 o32Var = s12Var.b1;
                if (o32Var != null) {
                    o32Var.E();
                    break;
                } else {
                    Object obj2 = s12Var.n1;
                    if (obj2 instanceof o32) {
                        ((o32) obj2).E();
                        break;
                    } else if (obj2 instanceof x68) {
                        x68 x68Var = (x68) obj2;
                        try {
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                            intent.setType("*/*");
                            x68Var.startActivityForResult(intent, 21);
                            break;
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                }
                break;
            default:
                try {
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    intent2.setType("*/*");
                    e eVar = ((xb8) obj).n0.f;
                    if (eVar.getParentActivity() != null) {
                        eVar.getParentActivity().startActivityForResult(intent2, 21);
                        break;
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
                break;
        }
    }

    @Override // o32
    public final void Z() {
        switch (this.a) {
            case 0:
                ((s12) this.b).J0(true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o32
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        l5 accountInstance;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) obj;
                o32 o32Var = s12Var.b1;
                if (o32Var != null) {
                    o32Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
                    break;
                } else {
                    e eVar = s12Var.n1;
                    if (eVar instanceof o32) {
                        ((o32) eVar).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
                        break;
                    } else if (eVar instanceof x68) {
                        x68 x68Var = (x68) eVar;
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            gba gbaVar = new gba();
                            gbaVar.c = (String) arrayList.get(i2);
                            arrayList4.add(gbaVar);
                        }
                        x68Var.R1(arrayList4);
                        break;
                    }
                }
                break;
            default:
                xb8 xb8Var = (xb8) obj;
                e0d e0dVar = xb8Var.s1.a;
                if (e0dVar != null && !(e0dVar instanceof h0d)) {
                    accountInstance = xb8Var.getAccountInstance();
                    hba.U(i, xb8Var.f1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, e0dVar, str, null, arrayList, arrayList, null, null, null, null, z, false);
                    xb8Var.U(j2 <= 0);
                    break;
                }
                break;
        }
    }

    @Override // o32
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        switch (this.a) {
            case 0:
                s12 s12Var = (s12) this.b;
                o32 o32Var = s12Var.b1;
                if (o32Var == null) {
                    e eVar = s12Var.n1;
                    if (!(eVar instanceof wu1)) {
                        if (eVar instanceof x68) {
                            ((x68) eVar).R1(arrayList);
                            break;
                        }
                    } else {
                        ((wu1) eVar).o(arrayList, z, i, j);
                        break;
                    }
                } else {
                    o32Var.o(arrayList, z, i, j);
                    break;
                }
                break;
        }
    }

    private final void b() {
    }

    private final void a(ArrayList arrayList, boolean z, int i, long j) {
    }
}
