// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt2 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kt2(pt2 pt2Var, TLRPC.FileLocation fileLocation, qzb qzbVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        this.c = pt2Var;
        this.d = fileLocation;
        this.f = qzbVar;
        this.h = tLObject;
        this.e = fileLocation2;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((pt2) obj5).m0((TLRPC.FileLocation) obj4, (qzb) obj2, (TLObject) obj, (TLRPC.FileLocation) obj3, this.b);
                break;
            default:
                ut6 ut6Var = (ut6) obj5;
                boolean[] zArr = (boolean[]) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                Context context = (Context) obj2;
                e eVar = (e) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ut6Var.l2(context, 0, eVar, null, true, (TLObject) arrayList.get(i), ((jpd) arrayList.get(i)).set, null, this.b, false);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kt2(ut6 ut6Var, boolean[] zArr, ArrayList arrayList, Context context, e eVar, int i) {
        this.c = ut6Var;
        this.d = zArr;
        this.e = arrayList;
        this.f = context;
        this.h = eVar;
        this.b = i;
    }
}
