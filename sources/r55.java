// default package

import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class r55 implements Runnable {
    public volatile boolean a;
    public Runnable b;
    public final /* synthetic */ String c;
    public final /* synthetic */ bvd d;
    public final /* synthetic */ String e;
    public final /* synthetic */ qjf f;
    public final /* synthetic */ c h;

    public r55(c cVar, String str, bvd bvdVar, String str2, qjf qjfVar) {
        this.h = cVar;
        this.c = str;
        this.d = bvdVar;
        this.e = str2;
        this.f = qjfVar;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        try {
            try {
                if (this.a) {
                    return;
                }
                WalletEngine2 walletEngine2 = this.h.b;
                String str = this.c;
                bvd bvdVar = this.d;
                String str2 = bvdVar.address;
                String str3 = this.e;
                this.b = walletEngine2.emulateSendNFT(str, str2, str3, new pv0(this, bvdVar, str3, this.f, (byte) 6));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
