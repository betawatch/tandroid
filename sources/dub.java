// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class dub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dub(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = voIPService;
        this.d = tLObject;
        this.b = i;
        this.e = str;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        int i = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                hub hubVar = (hub) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                to6 to6Var = (to6) obj2;
                to6 to6Var2 = (to6) obj;
                ArrayList arrayList2 = hubVar.o;
                to6 to6Var3 = hubVar.i;
                to6 to6Var4 = hubVar.h;
                ArrayList arrayList3 = hubVar.g;
                if (i == hubVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    to6Var4.b();
                    for (int i2 = 0; i2 < to6Var.m(); i2++) {
                        to6Var4.k(to6Var.j(i2), (TLRPC.User) to6Var.n(i2));
                    }
                    to6Var3.b();
                    for (int i3 = 0; i3 < to6Var2.m(); i3++) {
                        to6Var3.k(to6Var2.j(i3), (TLRPC.Chat) to6Var2.n(i3));
                    }
                    hubVar.e = true;
                    hubVar.f = false;
                    if (hubVar.d == 0 && !arrayList3.isEmpty()) {
                        hubVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        eub eubVar = (eub) arrayList4.get(i4);
                        hubVar.c(eubVar.a, eubVar.b);
                    }
                    break;
                }
                break;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                break;
            default:
                ad0 ad0Var = (ad0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                ad0Var.q(user);
                ((mf0) obj).g(user, ad0Var);
                break;
        }
    }

    public /* synthetic */ dub(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
