// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fpd extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<zvc> messages = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    public static fpd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fpd) TLObject.TLdeserialize("messages.SponsoredMessages", i != -1700475233 ? i != -2464403 ? i != 406407439 ? null : new hpd() : new ipd() : new gpd(), inputSerializedData, i, z);
    }
}
