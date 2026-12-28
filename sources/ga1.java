// default package

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;
    public final /* synthetic */ ze c;
    public final /* synthetic */ HashSet d;
    public final /* synthetic */ j4c e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ ga1(za1 za1Var, ze zeVar, HashSet hashSet, j4c j4cVar, boolean z, byte b) {
        this.a = b;
        this.b = za1Var;
        this.c = zeVar;
        this.d = hashSet;
        this.e = j4cVar;
        this.f = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final za1 za1Var = this.b;
                za1Var.getClass();
                final byte b = 0;
                final ze zeVar = this.c;
                final HashSet hashSet = this.d;
                final j4c j4cVar = this.e;
                final boolean z = this.f;
                nm.h3(new Runnable() { // from class: ja1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b) {
                            case 0:
                                za1Var.q0(zeVar, tLObject, hashSet, j4cVar, z, tL_error);
                                break;
                            default:
                                za1Var.p0(zeVar, tLObject, hashSet, j4cVar, z, tL_error);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final za1 za1Var2 = this.b;
                final ze zeVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final j4c j4cVar2 = this.e;
                final boolean z2 = this.f;
                nm.h3(new Runnable() { // from class: ja1
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                za1Var2.q0(zeVar2, tLObject, hashSet2, j4cVar2, z2, tL_error);
                                break;
                            default:
                                za1Var2.p0(zeVar2, tLObject, hashSet2, j4cVar2, z2, tL_error);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
