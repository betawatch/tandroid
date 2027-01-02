// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nmc extends TLObject {
    public boolean checkedExpired;
    public int flags;
    public int max_read_id;
    public ylc peer;
    public ArrayList<i0d> stories = new ArrayList<>();

    public static nmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nmc) TLObject.TLdeserialize("PeerStories", i != -2045664768 ? i != -1707742823 ? null : new omc() : new pmc(), inputSerializedData, i, z);
    }
}
