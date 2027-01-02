package org.telegram.tgnet;

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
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

    public static <T> ArrayList<T> ofSingle(T t) {
        ArrayList<T> arrayList = new ArrayList<>(1);
        if (t != null) {
            arrayList.add(t);
        }
        return arrayList;
    }
}
