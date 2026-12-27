// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u9b implements zfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ u9b(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // zfe
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                hdb hdbVar = this.b;
                bx0 bx0Var = new bx0((Object) hdbVar, obj3, (Object) arrayList, obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !hdbVar.V2.contains(starGift.slug) && (hdbVar.W2.contains(starGift.slug) || hdbVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(hdbVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    hdbVar.g2(arrayList2, 0, new xm7((Object) new boolean[]{false}, (Object) bx0Var, (Object) new int[]{arrayList2.size()}, (byte) 11));
                    break;
                } else {
                    bx0Var.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
