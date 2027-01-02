// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o02 implements b32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b32
    public final void D() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f12 f12Var = (f12) obj;
                b32 b32Var = f12Var.b1;
                if (b32Var != null) {
                    b32Var.D();
                    break;
                } else {
                    Object obj2 = f12Var.n1;
                    if (obj2 instanceof b32) {
                        ((b32) obj2).D();
                        break;
                    } else if (obj2 instanceof i48) {
                        i48 i48Var = (i48) obj2;
                        try {
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                            intent.setType("*/*");
                            i48Var.startActivityForResult(intent, 21);
                            break;
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                }
                break;
            default:
                try {
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    intent2.setType("*/*");
                    e eVar = ((f98) obj).n0.f;
                    if (eVar.getParentActivity() != null) {
                        eVar.getParentActivity().startActivityForResult(intent2, 21);
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
                break;
        }
    }

    @Override // b32
    public final void Z() {
        switch (this.a) {
            case 0:
                ((f12) this.b).J0(true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b32
    public final void h(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        l5 accountInstance;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f12 f12Var = (f12) obj;
                b32 b32Var = f12Var.b1;
                if (b32Var != null) {
                    b32Var.h(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
                    break;
                } else {
                    e eVar = f12Var.n1;
                    if (eVar instanceof b32) {
                        ((b32) eVar).h(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
                        break;
                    } else if (eVar instanceof i48) {
                        i48 i48Var = (i48) eVar;
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            t6a t6aVar = new t6a();
                            t6aVar.c = (String) arrayList.get(i2);
                            arrayList4.add(t6aVar);
                        }
                        i48Var.R1(arrayList4);
                        break;
                    }
                }
                break;
            default:
                f98 f98Var = (f98) obj;
                i0d i0dVar = f98Var.s1.a;
                if (i0dVar != null && !(i0dVar instanceof m0d)) {
                    accountInstance = f98Var.getAccountInstance();
                    u6a.U(i, f98Var.f1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, i0dVar, str, null, arrayList, arrayList, null, null, null, null, z, false);
                    f98Var.U(j2 <= 0);
                    break;
                }
                break;
        }
    }

    @Override // b32
    public final void i(ArrayList arrayList, boolean z, int i, long j) {
        switch (this.a) {
            case 0:
                f12 f12Var = (f12) this.b;
                b32 b32Var = f12Var.b1;
                if (b32Var == null) {
                    e eVar = f12Var.n1;
                    if (!(eVar instanceof ku1)) {
                        if (eVar instanceof i48) {
                            ((i48) eVar).R1(arrayList);
                            break;
                        }
                    } else {
                        ((ku1) eVar).i(arrayList, z, i, j);
                        break;
                    }
                } else {
                    b32Var.i(arrayList, z, i, j);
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
