// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sgi {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pdg pdgVar = (pdg) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", pdgVar.a);
            bundle.putLong("event_timestamp", pdgVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
