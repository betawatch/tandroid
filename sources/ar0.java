// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ar0 implements qjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ ar0(byte b) {
        this.a = b;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList p = fcf.p();
                int size = p.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = p.get(i);
                    i++;
                    int i2 = os0.b;
                    zef M = zef.M(os0.class);
                    M.H = (ybf) obj3;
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

    public /* synthetic */ ar0(Object obj, byte b) {
        this.a = b;
    }
}
