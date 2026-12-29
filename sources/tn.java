// default package

import java.util.Map;
import java.util.function.ToIntFunction;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn implements ToIntFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ tn(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return ((un) obj).d;
            case 1:
                return ((un) obj).e;
            case 2:
                return ((em0) obj).a;
            case 3:
                return ((dc7) obj).j1();
            case 4:
                return -((TLRPC.TL_forumTopic) obj).top_message;
            case 5:
                return ((d15) obj).e.bid_date;
            case 6:
                return ((String) ((Map.Entry) obj).getKey()).hashCode();
            case 7:
                yo5 yo5Var = (yo5) obj;
                return yo5Var.d - yo5Var.b;
            case 8:
                return Integer.parseInt((String) obj);
            case 9:
                return ((TLRPC.Message) obj).id;
            case 10:
                return ((TLRPC.Message) obj).id;
            case 11:
                cic cicVar = (cic) obj;
                int i = cicVar.date;
                return (i <= 0 || cicVar.reaction != null) ? TLObject.FLAG_31 : -i;
            case 12:
                cic cicVar2 = (cic) obj;
                int i2 = cicVar2.date;
                return (i2 <= 0 || cicVar2.reaction != null) ? TLObject.FLAG_31 : -i2;
            case 13:
                return -((ruc) obj).date;
            case 14:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 15:
                return ((TL_stars.StarGift) obj).birthday ? -1 : 0;
            case 16:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 17:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 18:
                return ((TL_stars.StarGift) obj).birthday ? -1 : 0;
            case 19:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 20:
                return ((TL_stories.StoryItem) obj).date;
            case 21:
                return -((TL_stories.StoryItem) h50.g(1, ((flc) obj).stories)).date;
            default:
                return ((Integer) ((Object[]) obj)[1]).intValue();
        }
    }
}
