package org.telegram.tgnet;

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class VectorLegacy {
    private VectorLegacy() {
    }

    public static ArrayList<Long> deserialize_IntAsLong(InputSerializedData inputSerializedData, boolean z) {
        ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
        ArrayList<Long> arrayList = new ArrayList<>(deserializeInt.size());
        int size = deserializeInt.size();
        int i = 0;
        while (i < size) {
            Integer num = deserializeInt.get(i);
            i++;
            arrayList.add(Long.valueOf(num.intValue()));
        }
        return arrayList;
    }

    public static ArrayList<ukc> deserialize_IntUserIdAsPeer(InputSerializedData inputSerializedData, boolean z) {
        ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
        ArrayList<ukc> arrayList = new ArrayList<>(deserializeInt.size());
        int size = deserializeInt.size();
        int i = 0;
        while (i < size) {
            Integer num = deserializeInt.get(i);
            i++;
            int intValue = num.intValue();
            llc llcVar = new llc();
            llcVar.user_id = intValue;
            arrayList.add(llcVar);
        }
        return arrayList;
    }

    public static ArrayList<ukc> deserialize_LongUserIdAsPeer(InputSerializedData inputSerializedData, boolean z) {
        ArrayList<Long> deserializeLong = Vector.deserializeLong(inputSerializedData, z);
        ArrayList<ukc> arrayList = new ArrayList<>(deserializeLong.size());
        int size = deserializeLong.size();
        int i = 0;
        while (i < size) {
            Long l = deserializeLong.get(i);
            i++;
            long longValue = l.longValue();
            llc llcVar = new llc();
            llcVar.user_id = longValue;
            arrayList.add(llcVar);
        }
        return arrayList;
    }

    public static void serialize_PeerAsIntUserId(OutputSerializedData outputSerializedData, ArrayList<ukc> arrayList) {
        outputSerializedData.writeInt32(Vector.constructor);
        int size = arrayList.size();
        outputSerializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            outputSerializedData.writeInt32((int) arrayList.get(i).user_id);
        }
    }

    public static void serialize_PeerAsLongUserId(OutputSerializedData outputSerializedData, ArrayList<ukc> arrayList) {
        outputSerializedData.writeInt32(Vector.constructor);
        int size = arrayList.size();
        outputSerializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            outputSerializedData.writeInt64(arrayList.get(i).user_id);
        }
    }
}
