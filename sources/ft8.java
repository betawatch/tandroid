// default package

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft8 implements hc6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz0 b;

    public /* synthetic */ ft8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override // hc6
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                lt8 lt8Var = (lt8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(lt8Var.t2);
                zv0 zv0Var = new zv0(lt8Var, (byte) 10);
                e eVar = lt8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new it8(lt8Var, zv0Var, lt8Var.getContext(), lt8Var.H0, arrayList).show();
                break;
            default:
                ncc nccVar = (ncc) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(nccVar.b);
                    break;
                }
                break;
        }
    }
}
