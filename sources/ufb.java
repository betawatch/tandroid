// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class ufb extends View {
    public static final /* synthetic */ int a = 0;

    public static void a(int i, wdb wdbVar) {
        qfb qfbVar;
        if (wdbVar != null) {
            try {
                String string = zg7.s1(i).Y3.getString("story_privacy2", null);
                if (string == null) {
                    qfbVar = new qfb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    qfbVar = b(serializedData);
                    serializedData.cleanup();
                    if (qfbVar.f.isEmpty() && qfbVar.b.isEmpty()) {
                        qfbVar = new qfb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(qfbVar.c);
                        Iterator it = qfbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        if (!hashSet.isEmpty()) {
                            pj7 a0 = pj7.a0(i);
                            a0.a.c(new q49((Object) a0, (Object) hashSet, i, (byte) 21));
                        }
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
                qfbVar = new qfb();
            }
            wdbVar.E0 = qfbVar;
            wdbVar.F0.clear();
            wdbVar.F0.addAll(wdbVar.E0.b);
            if (ygc.h(i).p()) {
                wdbVar.I0 = zg7.s1(i).Y3.getInt("story_period", 86400);
            } else {
                wdbVar.I0 = 86400;
            }
        }
    }

    public static qfb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) != 481674261) {
            el4.i("wrong Vector magic in TL_StoryPrivacy");
            return null;
        }
        int readInt322 = serializedData.readInt32(true);
        ArrayList arrayList = new ArrayList(readInt322);
        for (int i = 0; i < readInt322; i++) {
            arrayList.add(TLRPC.InputUser.TLdeserialize(serializedData, serializedData.readInt32(true), true));
        }
        if (serializedData.readInt32(true) != 481674261) {
            el4.i("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        int readInt323 = serializedData.readInt32(true);
        ArrayList arrayList2 = new ArrayList(readInt323);
        for (int i2 = 0; i2 < readInt323; i2++) {
            arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
        }
        if (serializedData.readInt32(true) != 481674261) {
            el4.i("wrong Vector magic in TL_StoryPrivacy (3)");
            return null;
        }
        int readInt324 = serializedData.readInt32(true);
        HashMap hashMap = new HashMap();
        int i3 = 0;
        while (i3 < readInt324) {
            long readInt64 = serializedData.readInt64(z);
            if (serializedData.readInt32(z) != 481674261) {
                el4.i("wrong Vector magic in TL_StoryPrivacy (4)");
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
        qfb qfbVar = new qfb(readInt32, arrayList, 0);
        ArrayList arrayList4 = qfbVar.c;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        HashMap hashMap2 = qfbVar.d;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        return qfbVar;
    }

    public static void c(SerializedData serializedData, qfb qfbVar) {
        int i = qfbVar.a;
        HashMap hashMap = qfbVar.d;
        ArrayList arrayList = qfbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(Vector.constructor);
        ArrayList arrayList2 = qfbVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((TLRPC.InputUser) obj).serializeToStream(serializedData);
        }
        serializedData.writeInt32(Vector.constructor);
        serializedData.writeInt32(arrayList.size());
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            serializedData.writeInt64(((Long) obj2).longValue());
        }
        serializedData.writeInt32(Vector.constructor);
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            serializedData.writeInt32(Vector.constructor);
            serializedData.writeInt32(((ArrayList) entry.getValue()).size());
            ArrayList arrayList3 = (ArrayList) entry.getValue();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                serializedData.writeInt64(((Long) obj3).longValue());
            }
        }
    }
}
