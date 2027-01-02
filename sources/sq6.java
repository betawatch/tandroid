// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sq6(ut6 ut6Var, long j, long j2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.b = ut6Var;
        this.c = j;
        this.d = j2;
        this.e = arrayList;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ut6 ut6Var = (ut6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                long j = this.d;
                if (bvbVar == null) {
                    und undVar = (und) tLObject;
                    ut6.P1(undVar.messages);
                    if (!undVar.messages.isEmpty()) {
                        ut6Var.getMessagesController().O0(Long.valueOf(this.c));
                        uo5.T(undVar.messages);
                        ut6Var.n(undVar.messages, undVar.users, undVar.chats, false, false);
                        ut6Var.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                        ArrayList<a9c> arrayList2 = undVar.messages;
                        if (!arrayList2.isEmpty()) {
                            ut6Var.getMessagesStorage().a.b(new vd6((Object) ut6Var, (Object) arrayList2, j, (byte) 2));
                            break;
                        }
                    }
                }
                ut6Var.getMessagesStorage().k2(j, arrayList, false, -1, 0, false, null);
                break;
            case 1:
                ut6 ut6Var2 = (ut6) obj2;
                int[] iArr = (int[]) obj;
                ut6Var2.getClass();
                for (int i2 = 0; i2 < 9; i2++) {
                    if (iArr[i2] < 0) {
                        iArr[i2] = 0;
                    }
                }
                boolean z = tLObject instanceof Vector;
                long j2 = this.c;
                long j3 = this.d;
                if (z) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        zod zodVar = (zod) vector.objects.get(i3);
                        ihc ihcVar = zodVar.filter;
                        if (ihcVar instanceof ohc) {
                            i = 0;
                        } else if (ihcVar instanceof khc) {
                            i = 1;
                        } else if (ihcVar instanceof rhc) {
                            i = 2;
                        } else if (ihcVar instanceof shc) {
                            i = 3;
                        } else if (ihcVar instanceof mhc) {
                            i = 4;
                        } else if (ihcVar instanceof lhc) {
                            i = 5;
                        } else if (ihcVar instanceof phc) {
                            i = 6;
                        } else if (ihcVar instanceof thc) {
                            i = 7;
                        } else if (ihcVar instanceof qhc) {
                            i = 8;
                        }
                        int i4 = zodVar.count;
                        iArr[i] = i4;
                        long j4 = j2;
                        long j5 = j3;
                        ut6Var2.M1(i, i4, j4, j5);
                        j2 = j4;
                        j3 = j5;
                    }
                }
                pm.h3(new yq6(ut6Var2, j2, j3, iArr, (byte) 2));
                break;
            case 2:
                bta btaVar = (bta) obj2;
                xjf xjfVar = (xjf) obj;
                if (tLObject instanceof k8d) {
                    rd7.w1(btaVar.a).d4((k8d) tLObject, false);
                }
                pm.h3(new m65(btaVar, xjfVar, bvbVar, tLObject, this.c, this.d));
                break;
            default:
                pm.h3(new qw4(obj2, tLObject, (TLObject) obj, this.c, this.d, (byte) 1));
                break;
        }
    }

    public /* synthetic */ sq6(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = j2;
    }
}
