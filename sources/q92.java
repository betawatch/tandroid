// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q92 extends ei8 {
    public final /* synthetic */ u92 a;

    public q92(u92 u92Var) {
        this.a = u92Var;
    }

    @Override // ei8, ki8
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // ei8, ki8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        u92 u92Var = this.a;
        long j = u92Var.G0;
        if (fileLocation != null) {
            if (u92Var.H0 != null) {
                s8d b2 = j == 0 ? null : u92Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    q9d q9dVar = b2.photo;
                    if (q9dVar != null) {
                        fileLocation2 = q9dVar.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    u92Var.e.getLocationInWindow(iArr);
                    li8 li8Var = new li8();
                    li8Var.b = iArr[0];
                    li8Var.c = iArr[1];
                    jd0 jd0Var = u92Var.e;
                    li8Var.d = jd0Var;
                    ImageReceiver imageReceiver = jd0Var.getImageReceiver();
                    li8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -u92Var.A0;
                    }
                    li8Var.f = j;
                    li8Var.e = imageReceiver.o();
                    li8Var.g = -1L;
                    li8Var.h = u92Var.e.getImageReceiver().y();
                    li8Var.k = u92Var.d.getScaleX();
                    li8Var.p = true;
                    return li8Var;
                }
            } else {
                iqb O0 = u92Var.getMessagesController().O0(Long.valueOf(u92Var.A0));
                if (O0 != null) {
                    wsb wsbVar = O0.photo;
                    if (wsbVar != null) {
                        fileLocation2 = wsbVar.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    u92Var.e.getLocationInWindow(iArr2);
                    li8 li8Var2 = new li8();
                    li8Var2.b = iArr2[0];
                    li8Var2.c = iArr2[1];
                    jd0 jd0Var2 = u92Var.e;
                    li8Var2.d = jd0Var2;
                    ImageReceiver imageReceiver2 = jd0Var2.getImageReceiver();
                    li8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    li8Var2.f = j;
                    li8Var2.e = imageReceiver2.o();
                    li8Var2.g = -1L;
                    li8Var2.h = u92Var.e.getImageReceiver().y();
                    li8Var2.k = u92Var.d.getScaleX();
                    li8Var2.p = true;
                    return li8Var2;
                }
            }
        }
        return null;
    }

    @Override // ei8, ki8
    public final boolean N() {
        u92 u92Var = this.a;
        long j = u92Var.G0;
        if (j == 0) {
            return true;
        }
        ale aleVar = new ale();
        aleVar.bot = u92Var.getMessagesController().s1(j);
        aleVar.id = new x4c((byte) 1);
        u92Var.getConnectionsManager().sendRequest(aleVar, new hg(this, (byte) 12));
        return false;
    }

    @Override // ei8, ki8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ei8, ki8
    public final int x() {
        return 1;
    }
}
