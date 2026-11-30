// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class st6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ st6(qu6 qu6Var, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, int i, String str, boolean z2) {
        this.e = qu6Var;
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
                qu6 qu6Var = (qu6) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    if (tL_messages_stickerSet == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        hl.e3(new yr6(qu6Var, str, this.d, (byte) 0), (tL_messages_stickerSet != null || z) ? 0L : 1000L);
                        if (tL_messages_stickerSet == null) {
                        }
                    }
                }
                if (tL_messages_stickerSet == null) {
                    if (!z) {
                        qu6Var.J1(str, null, i);
                        break;
                    }
                } else {
                    if (!z) {
                        qu6Var.J1(str, tL_messages_stickerSet, i);
                    }
                    hl.d3(new ij6(qu6Var, str, tL_messages_stickerSet, (byte) 3));
                    break;
                }
                break;
            case 1:
                ((x37) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                break;
            default:
                hl.d3(new qbb(xrb.n1((srb) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 23));
                break;
        }
    }

    public /* synthetic */ st6(x37 x37Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = x37Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public /* synthetic */ st6(srb srbVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = srbVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
