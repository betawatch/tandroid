// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ k97(rd7 rd7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                rd7 rd7Var = this.b;
                if (tLObject != null) {
                    dod dodVar = (dod) tLObject;
                    if (!dodVar.dialogs.isEmpty()) {
                        yrb yrbVar = (yrb) dodVar.dialogs.get(0);
                        lmd lmdVar = new lmd();
                        lmdVar.dialogs.addAll(dodVar.dialogs);
                        lmdVar.messages.addAll(dodVar.messages);
                        lmdVar.users.addAll(dodVar.users);
                        lmdVar.chats.addAll(dodVar.chats);
                        rd7Var.Y3(lmdVar, null, null, yrbVar.folder_id, 0, 1, rd7Var.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    rd7Var.getMessagesStorage().w1(j2);
                }
                rd7Var.Y0.e(j);
                break;
            default:
                rd7 rd7Var2 = this.b;
                if (bvbVar == null) {
                    bld bldVar = (bld) tLObject;
                    rd7Var2.a4(bldVar.pts, bldVar.pts_count, j2);
                }
                if (j != 0) {
                    rd7Var2.getMessagesStorage().w1(j);
                    break;
                }
                break;
        }
    }
}
