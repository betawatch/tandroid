// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e20 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l30 b;

    public /* synthetic */ e20(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                k97 k97Var = (k97) obj;
                if (k97Var != null && l30Var.l2 != null && (F0 = k97Var.F0()) != null) {
                    if (F0.id == 0) {
                        wd wdVar = new wd(3, null, l30Var.getContext());
                        wdVar.t(180L);
                        File file = new File(k97Var.k.attachPath);
                        if (file.exists()) {
                            df4.H(l30Var.a).h0(new yt(l30Var, wdVar, F0, (byte) 4), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        lh7 lh7Var = l30Var.l2;
                        if (lh7Var != null) {
                            lh7Var.c.add(0, lh7Var.d(F0));
                            lh7Var.e();
                        }
                        l30Var.m2.clear();
                        l30Var.m2.addAll(l30Var.l2.c);
                        l30Var.p1.f();
                        ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_account_saveMusic, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) l30Var.b;
                nvb nvbVar = l30Var.H0;
                new h41(frameLayout, nvbVar).o(g41.G, nvbVar).j();
                break;
        }
    }
}
