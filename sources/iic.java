// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class iic extends TLObject {
    public long hash;
    public ArrayList<TL_ephemeral.EphemeralMessage> messages = new ArrayList<>();
}
