// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ fx6(dy6 dy6Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = dy6Var;
        this.c = z;
        this.f = tL_messages_stickerSet;
        this.b = i;
        this.h = str;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Serializable serializable = this.h;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                dy6 dy6Var = (dy6) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        bm.g3(new lv6(dy6Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 1000L);
                        if (tL_messages_stickerSet == null) {
                        }
                    }
                }
                if (tL_messages_stickerSet == null) {
                    if (!z) {
                        dy6Var.J1(str, null, i);
                        break;
                    }
                } else {
                    if (!z) {
                        dy6Var.J1(str, tL_messages_stickerSet, i);
                    }
                    bm.f3(new fn6((Object) dy6Var, (Object) str, (Object) tL_messages_stickerSet, (byte) 2));
                    break;
                }
                break;
            case 1:
                ((k77) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                break;
            default:
                bm.f3(new psb(nwb.p1((hwb) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 7));
                break;
        }
    }

    public /* synthetic */ fx6(k77 k77Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = k77Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public /* synthetic */ fx6(hwb hwbVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = hwbVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
