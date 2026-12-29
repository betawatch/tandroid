// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob2 b;

    public /* synthetic */ cb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                if (mob.d(psb.b, tLObject)) {
                    nm.h3(new db2(ob2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: fb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ob2 ob2Var2 = ob2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = ob2Var2.j0;
                                ob2Var2.h0 = false;
                                if (tLObject2 != null && ob2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ob2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    pdd pddVar = (pdd) tLObject2;
                                    for (int i2 = 0; i2 < pddVar.chats.size(); i2++) {
                                        lb lbVar = new lb(ob2Var2.getParentActivity(), new gb2(ob2Var2, b4), false, 0);
                                        bxb bxbVar = pddVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != pddVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        lbVar.a(bxbVar, z);
                                        arrayList.add(lbVar);
                                        ob2Var2.y.addView(lbVar, euh.o(-1, 72));
                                    }
                                    ob2Var2.q0();
                                    break;
                                }
                                break;
                            default:
                                if (mob.d(psb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < ob2Var2.b0.usernames.size(); i3++) {
                                        a4d a4dVar = ob2Var2.b0.usernames.get(i3);
                                        if (a4dVar != null && a4dVar.active && !a4dVar.editable) {
                                            a4dVar.active = false;
                                        }
                                    }
                                }
                                ob2Var2.x0 = false;
                                nm.h3(new db2(ob2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: fb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ob2 ob2Var2 = ob2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = ob2Var2.j0;
                                ob2Var2.h0 = false;
                                if (tLObject2 != null && ob2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ob2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    pdd pddVar = (pdd) tLObject2;
                                    for (int i2 = 0; i2 < pddVar.chats.size(); i2++) {
                                        lb lbVar = new lb(ob2Var2.getParentActivity(), new gb2(ob2Var2, b4), false, 0);
                                        bxb bxbVar = pddVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != pddVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        lbVar.a(bxbVar, z);
                                        arrayList.add(lbVar);
                                        ob2Var2.y.addView(lbVar, euh.o(-1, 72));
                                    }
                                    ob2Var2.q0();
                                    break;
                                }
                                break;
                            default:
                                if (mob.d(psb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < ob2Var2.b0.usernames.size(); i3++) {
                                        a4d a4dVar = ob2Var2.b0.usernames.get(i3);
                                        if (a4dVar != null && a4dVar.active && !a4dVar.editable) {
                                            a4dVar.active = false;
                                        }
                                    }
                                }
                                ob2Var2.x0 = false;
                                nm.h3(new db2(ob2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                nm.h3(new bz1(ob2Var, tL_error, (byte) 26));
                break;
        }
    }
}
