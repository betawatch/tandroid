// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class aab implements xwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ aab(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // xwc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ndb ndbVar = this.b;
                fx0 fx0Var = new fx0((Object) ndbVar, obj3, (Object) arrayList, obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !ndbVar.V2.contains(starGift.slug) && (ndbVar.W2.contains(starGift.slug) || ndbVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(ndbVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    ndbVar.g2(arrayList2, 0, new z08((Object) new boolean[]{false}, (Object) fx0Var, (Object) new int[]{arrayList2.size()}, (byte) 10));
                    break;
                } else {
                    fx0Var.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
