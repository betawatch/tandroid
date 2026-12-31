// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ava implements tjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    public /* synthetic */ ava(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override // tjf
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.y2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                zxa zxaVar = this.b;
                qv0 qv0Var = new qv0((Object) zxaVar, obj3, (Object) arrayList, obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    fwc fwcVar = (fwc) obj4;
                    if ((fwcVar instanceof nxc) && !zxaVar.V2.contains(fwcVar.slug) && (zxaVar.W2.contains(fwcVar.slug) || zxaVar.C2((nxc) fwcVar) || (!TextUtils.isEmpty(fwcVar.gift_address) && c.F(zxaVar.a).D().c(fwcVar.gift_address)))) {
                        arrayList2.add((nxc) fwcVar);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    zxaVar.h2(arrayList2, 0, new av6((Object) new boolean[]{false}, (Object) qv0Var, (Object) new int[]{arrayList2.size()}, (byte) 13));
                    break;
                } else {
                    qv0Var.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
