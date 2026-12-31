// default package

import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class n75 implements Runnable {
    public volatile boolean a;
    public Runnable b;
    public final /* synthetic */ String c;
    public final /* synthetic */ wud d;
    public final /* synthetic */ String e;
    public final /* synthetic */ rjf f;
    public final /* synthetic */ c h;

    public n75(c cVar, String str, wud wudVar, String str2, rjf rjfVar) {
        this.h = cVar;
        this.c = str;
        this.d = wudVar;
        this.e = str2;
        this.f = rjfVar;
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
                wud wudVar = this.d;
                String str2 = wudVar.address;
                String str3 = this.e;
                this.b = walletEngine2.emulateSendNFT(str, str2, str3, new tv0(this, wudVar, str3, this.f, (byte) 6));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
