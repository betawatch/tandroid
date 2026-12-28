// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bb2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb2 b;

    public /* synthetic */ bb2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                if (emb.d(hqb.b, tLObject)) {
                    nm.h3(new cb2(nb2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: eb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        nb2 nb2Var2 = nb2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = nb2Var2.j0;
                                nb2Var2.h0 = false;
                                if (tLObject2 != null && nb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        nb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    vad vadVar = (vad) tLObject2;
                                    for (int i2 = 0; i2 < vadVar.chats.size(); i2++) {
                                        lb lbVar = new lb(nb2Var2.getParentActivity(), new fb2(nb2Var2, b4), false, 0);
                                        tub tubVar = vadVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != vadVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        lbVar.a(tubVar, z);
                                        arrayList.add(lbVar);
                                        nb2Var2.y.addView(lbVar, nqh.o(-1, 72));
                                    }
                                    nb2Var2.q0();
                                    break;
                                }
                                break;
                            default:
                                if (emb.d(hqb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < nb2Var2.b0.usernames.size(); i3++) {
                                        g1d g1dVar = nb2Var2.b0.usernames.get(i3);
                                        if (g1dVar != null && g1dVar.active && !g1dVar.editable) {
                                            g1dVar.active = false;
                                        }
                                    }
                                }
                                nb2Var2.x0 = false;
                                nm.h3(new cb2(nb2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: eb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        nb2 nb2Var2 = nb2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = nb2Var2.j0;
                                nb2Var2.h0 = false;
                                if (tLObject2 != null && nb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        nb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    vad vadVar = (vad) tLObject2;
                                    for (int i2 = 0; i2 < vadVar.chats.size(); i2++) {
                                        lb lbVar = new lb(nb2Var2.getParentActivity(), new fb2(nb2Var2, b4), false, 0);
                                        tub tubVar = vadVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != vadVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        lbVar.a(tubVar, z);
                                        arrayList.add(lbVar);
                                        nb2Var2.y.addView(lbVar, nqh.o(-1, 72));
                                    }
                                    nb2Var2.q0();
                                    break;
                                }
                                break;
                            default:
                                if (emb.d(hqb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < nb2Var2.b0.usernames.size(); i3++) {
                                        g1d g1dVar = nb2Var2.b0.usernames.get(i3);
                                        if (g1dVar != null && g1dVar.active && !g1dVar.editable) {
                                            g1dVar.active = false;
                                        }
                                    }
                                }
                                nb2Var2.x0 = false;
                                nm.h3(new cb2(nb2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                nm.h3(new az1(nb2Var, tL_error, (byte) 26));
                break;
        }
    }
}
