// default package

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gb7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gb7(rd7 rd7Var, long j, int i, int i2, long j2, boolean z, sn1 sn1Var) {
        this.b = rd7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = sn1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj2;
                r2c r2cVar = (r2c) obj;
                long j = this.c;
                if (j != 0) {
                    rd7Var.getMessagesStorage().w1(j);
                }
                if (bvbVar == null) {
                    ald aldVar = (ald) tLObject;
                    int i = aldVar.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        rd7Var.W(j2, 0, this.d, this.e, this.g, r2cVar, 0L);
                    }
                    rd7Var.b4(aldVar.pts, -1, aldVar.pts_count);
                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                    messagesStorage.a.b(new jf7(messagesStorage, j2, (byte) 4));
                    break;
                }
                break;
            case 1:
                rd7 rd7Var2 = (rd7) obj2;
                sn1 sn1Var = (sn1) obj;
                if (bvbVar != null) {
                    pm.h3(new ht6(sn1Var, (byte) 10));
                    break;
                } else {
                    ald aldVar2 = (ald) tLObject;
                    rd7Var2.b4(aldVar2.pts, -1, aldVar2.pts_count);
                    rd7Var2.getMessagesStorage().a.b(new ic7(rd7Var2, this.c, this.d, this.e, this.f, aldVar2, this.g, sn1Var));
                    break;
                }
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, bvbVar);
                break;
        }
    }

    public /* synthetic */ gb7(rd7 rd7Var, long j, long j2, int i, int i2, boolean z, r2c r2cVar) {
        this.b = rd7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = r2cVar;
    }

    public /* synthetic */ gb7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
