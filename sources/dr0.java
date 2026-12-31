// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class dr0 implements rjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ dr0(byte b) {
        this.a = b;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList p = ecf.p();
                int size = p.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = p.get(i);
                    i++;
                    int i2 = rs0.b;
                    aff M = aff.M(rs0.class);
                    M.H = (xbf) obj3;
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

    public /* synthetic */ dr0(Object obj, byte b) {
        this.a = b;
    }
}
