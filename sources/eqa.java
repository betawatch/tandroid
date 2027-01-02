// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class eqa implements sjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ eqa(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // sjf
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.y2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                bta btaVar = this.b;
                mv0 mv0Var = new mv0((Object) btaVar, obj3, (Object) arrayList, obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    cwc cwcVar = (cwc) obj4;
                    if ((cwcVar instanceof kxc) && !btaVar.V2.contains(cwcVar.slug) && (btaVar.W2.contains(cwcVar.slug) || btaVar.C2((kxc) cwcVar) || (!TextUtils.isEmpty(cwcVar.gift_address) && c.F(btaVar.a).D().c(cwcVar.gift_address)))) {
                        arrayList2.add((kxc) cwcVar);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    btaVar.h2(arrayList2, 0, new rq6((Object) new boolean[]{false}, (Object) mv0Var, (Object) new int[]{arrayList2.size()}, (byte) 13));
                    break;
                } else {
                    mv0Var.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
