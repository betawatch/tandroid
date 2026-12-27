// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd2 b;

    public /* synthetic */ cd2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(new dd2(pd2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: fd2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        pd2 pd2Var2 = pd2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = pd2Var2.j0;
                                pd2Var2.h0 = false;
                                if (tLObject2 != null && pd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        pd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    zjc zjcVar = (zjc) tLObject2;
                                    for (int i2 = 0; i2 < zjcVar.chats.size(); i2++) {
                                        nb nbVar = new nb(pd2Var2.getParentActivity(), new gd2(pd2Var2, b4), false, 0);
                                        TLRPC.Chat chat = zjcVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != zjcVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        pd2Var2.y.addView(nbVar, hyg.o(-1, 72));
                                    }
                                    pd2Var2.q0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < pd2Var2.b0.usernames.size(); i3++) {
                                        uec uecVar = pd2Var2.b0.usernames.get(i3);
                                        if (uecVar != null && uecVar.active && !uecVar.editable) {
                                            uecVar.active = false;
                                        }
                                    }
                                }
                                pd2Var2.x0 = false;
                                an.h3(new dd2(pd2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: fd2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        pd2 pd2Var2 = pd2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = pd2Var2.j0;
                                pd2Var2.h0 = false;
                                if (tLObject2 != null && pd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        pd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    zjc zjcVar = (zjc) tLObject2;
                                    for (int i2 = 0; i2 < zjcVar.chats.size(); i2++) {
                                        nb nbVar = new nb(pd2Var2.getParentActivity(), new gd2(pd2Var2, b4), false, 0);
                                        TLRPC.Chat chat = zjcVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != zjcVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        pd2Var2.y.addView(nbVar, hyg.o(-1, 72));
                                    }
                                    pd2Var2.q0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < pd2Var2.b0.usernames.size(); i3++) {
                                        uec uecVar = pd2Var2.b0.usernames.get(i3);
                                        if (uecVar != null && uecVar.active && !uecVar.editable) {
                                            uecVar.active = false;
                                        }
                                    }
                                }
                                pd2Var2.x0 = false;
                                an.h3(new dd2(pd2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                an.h3(new u02(pd2Var, tL_error, (byte) 26));
                break;
        }
    }
}
