// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lr0 implements nbf {
    public final /* synthetic */ byte a;

    public /* synthetic */ lr0(byte b) {
        this.a = b;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList p = x3f.p();
                int size = p.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = p.get(i);
                    i++;
                    int i2 = ct0.b;
                    v6f M = v6f.M(ct0.class);
                    M.H = (p3f) obj3;
                    arrayList.add(M);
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

    public /* synthetic */ lr0(Object obj, byte b) {
        this.a = b;
    }
}
