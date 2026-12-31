// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class ra1 extends View {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static void a(int i, bbb bbbVar) {
        rcb rcbVar;
        if (bbbVar != null) {
            try {
                String string = gg7.w1(i).d4.getString("story_privacy2", null);
                if (string == null) {
                    rcbVar = new rcb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    rcbVar = b(serializedData);
                    serializedData.cleanup();
                    if (rcbVar.f.isEmpty() && rcbVar.b.isEmpty()) {
                        rcbVar = new rcb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(rcbVar.c);
                        Iterator it = rcbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        if (!hashSet.isEmpty()) {
                            wi7 c0 = wi7.c0(i);
                            c0.a.b(new lw8((Object) c0, (Object) hashSet, i, (byte) 23));
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
                rcbVar = new rcb();
            }
            bbbVar.E0 = rcbVar;
            bbbVar.F0.clear();
            bbbVar.F0.addAll(bbbVar.E0.b);
            if (zhf.h(i).p()) {
                bbbVar.I0 = gg7.w1(i).d4.getInt("story_period", 86400);
            } else {
                bbbVar.I0 = 86400;
            }
        }
    }

    public static rcb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) != 481674261) {
            tk4.h("wrong Vector magic in TL_StoryPrivacy");
            return null;
        }
        int readInt322 = serializedData.readInt32(true);
        ArrayList arrayList = new ArrayList(readInt322);
        for (int i = 0; i < readInt322; i++) {
            arrayList.add(w7c.a(serializedData, serializedData.readInt32(true), true));
        }
        if (serializedData.readInt32(true) != 481674261) {
            tk4.h("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        int readInt323 = serializedData.readInt32(true);
        ArrayList arrayList2 = new ArrayList(readInt323);
        for (int i2 = 0; i2 < readInt323; i2++) {
            arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
        }
        if (serializedData.readInt32(true) != 481674261) {
            tk4.h("wrong Vector magic in TL_StoryPrivacy (3)");
            return null;
        }
        int readInt324 = serializedData.readInt32(true);
        HashMap hashMap = new HashMap();
        int i3 = 0;
        while (i3 < readInt324) {
            long readInt64 = serializedData.readInt64(z);
            if (serializedData.readInt32(z) != 481674261) {
                tk4.h("wrong Vector magic in TL_StoryPrivacy (4)");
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
        rcb rcbVar = new rcb(readInt32, arrayList, 0);
        ArrayList arrayList4 = rcbVar.c;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        HashMap hashMap2 = rcbVar.d;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        return rcbVar;
    }

    public static void c(SerializedData serializedData, rcb rcbVar) {
        int i = rcbVar.a;
        HashMap hashMap = rcbVar.d;
        ArrayList arrayList = rcbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(Vector.constructor);
        ArrayList arrayList2 = rcbVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((w7c) obj).serializeToStream(serializedData);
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
