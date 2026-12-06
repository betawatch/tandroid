// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class sq0 implements fkc {
    public final /* synthetic */ byte a;

    public /* synthetic */ sq0(byte b) {
        this.a = b;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList n = tcc.n();
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = n.get(i);
                    i++;
                    int i2 = ks0.b;
                    yfc L = yfc.L(ks0.class);
                    L.H = (lcc) obj3;
                    arrayList.add(L);
                }
                break;
            case 2:
                break;
            case 3:
                break;
            default:
                Boolean bool = (Boolean) obj;
                HashSet<Long> hashSet = (HashSet) obj2;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.convertToConferenceCall(bool.booleanValue(), hashSet);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sq0(Object obj, byte b) {
        this.a = b;
    }
}
