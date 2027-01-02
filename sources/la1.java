// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class la1 extends View {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static void a(int i, s5b s5bVar) {
        h7b h7bVar;
        if (s5bVar != null) {
            try {
                String string = rd7.w1(i).d4.getString("story_privacy2", null);
                if (string == null) {
                    h7bVar = new h7b();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    h7bVar = b(serializedData);
                    serializedData.cleanup();
                    if (h7bVar.f.isEmpty() && h7bVar.b.isEmpty()) {
                        h7bVar = new h7b();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(h7bVar.c);
                        Iterator it = h7bVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        if (!hashSet.isEmpty()) {
                            hg7 c0 = hg7.c0(i);
                            c0.a.b(new ft8((Object) c0, (Object) hashSet, i, (byte) 23));
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
                h7bVar = new h7b();
            }
            s5bVar.E0 = h7bVar;
            s5bVar.F0.clear();
            s5bVar.F0.addAll(s5bVar.E0.b);
            if (yhf.h(i).p()) {
                s5bVar.I0 = rd7.w1(i).d4.getInt("story_period", 86400);
            } else {
                s5bVar.I0 = 86400;
            }
        }
    }

    public static h7b b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) != 481674261) {
            zi4.h("wrong Vector magic in TL_StoryPrivacy");
            return null;
        }
        int readInt322 = serializedData.readInt32(true);
        ArrayList arrayList = new ArrayList(readInt322);
        for (int i = 0; i < readInt322; i++) {
            arrayList.add(g6c.a(serializedData, serializedData.readInt32(true), true));
        }
        if (serializedData.readInt32(true) != 481674261) {
            zi4.h("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        int readInt323 = serializedData.readInt32(true);
        ArrayList arrayList2 = new ArrayList(readInt323);
        for (int i2 = 0; i2 < readInt323; i2++) {
            arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
        }
        if (serializedData.readInt32(true) != 481674261) {
            zi4.h("wrong Vector magic in TL_StoryPrivacy (3)");
            return null;
        }
        int readInt324 = serializedData.readInt32(true);
        HashMap hashMap = new HashMap();
        int i3 = 0;
        while (i3 < readInt324) {
            long readInt64 = serializedData.readInt64(z);
            if (serializedData.readInt32(z) != 481674261) {
                zi4.h("wrong Vector magic in TL_StoryPrivacy (4)");
                return null;
            }
            int readInt325 = serializedData.readInt32(z);
            ArrayList arrayList3 = new ArrayList(readInt325);
            int i4 = 0;
            while (i4 < readInt325) {
                arrayList3.add(Long.valueOf(serializedData.readInt64(z)));
                i4++;
                z = true;
            }
            hashMap.put(Long.valueOf(readInt64), arrayList3);
            i3++;
            z = true;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(arrayList2);
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll((ArrayList) it.next());
        }
        h7b h7bVar = new h7b(readInt32, arrayList, 0);
        ArrayList arrayList4 = h7bVar.c;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        HashMap hashMap2 = h7bVar.d;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        return h7bVar;
    }

    public static void c(OutputSerializedData outputSerializedData, h7b h7bVar) {
        int i = h7bVar.a;
        HashMap hashMap = h7bVar.d;
        ArrayList arrayList = h7bVar.c;
        outputSerializedData.writeInt32(i);
        outputSerializedData.writeInt32(Vector.constructor);
        ArrayList arrayList2 = h7bVar.e;
        outputSerializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((g6c) obj).serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(Vector.constructor);
        outputSerializedData.writeInt32(arrayList.size());
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            outputSerializedData.writeInt64(((Long) obj2).longValue());
        }
        outputSerializedData.writeInt32(Vector.constructor);
        outputSerializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            outputSerializedData.writeInt64(((Long) entry.getKey()).longValue());
            outputSerializedData.writeInt32(Vector.constructor);
            outputSerializedData.writeInt32(((ArrayList) entry.getValue()).size());
            ArrayList arrayList3 = (ArrayList) entry.getValue();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                outputSerializedData.writeInt64(((Long) obj3).longValue());
            }
        }
    }
}
