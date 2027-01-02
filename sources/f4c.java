// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f4c extends e4c {
    @Override // e4c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        g6c a = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        b3c b3cVar = new b3c();
        b3cVar.user_id = a.user_id;
        b3cVar.access_hash = a.access_hash;
        this.peer = b3cVar;
        this.story_id = inputSerializedData.readInt32(z);
    }
}
