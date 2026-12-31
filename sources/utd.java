// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class utd extends TLObject {
    public int date;
    public ztd intermediate_state;
    public int pts;
    public int seq;
    public ztd state;
    public ArrayList<fyb> topics;
    public ArrayList<fac> new_messages = new ArrayList<>();
    public ArrayList<cxb> new_encrypted_messages = new ArrayList<>();
    public ArrayList<a2d> other_updates = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();
}
