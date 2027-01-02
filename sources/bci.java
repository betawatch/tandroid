// default package

import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bci {
    public static mlb a(mlb mlbVar) {
        if (mlbVar == null) {
            return null;
        }
        SerializedData serializedData = new SerializedData(mlbVar.getObjectSize());
        mlbVar.serializeToStream(serializedData);
        SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
        return mlb.a(serializedData2, serializedData2.readInt32(false), false);
    }
}
