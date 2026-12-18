// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lca implements pm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ lca(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // pm9
    public final void d(int i, View view) {
        vk9 vk9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                rca rcaVar = (rca) frameLayout;
                e eVar = rcaVar.K;
                kz0 kz0Var = rcaVar.c;
                ug7 E = kz0Var.E(i);
                if (E != null) {
                    if (!rcaVar.M.k()) {
                        if (view instanceof oca) {
                            jwa jwaVar = ((oca) view).a;
                            ug7 message = jwaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (jwaVar.K) {
                                if (message.l4() || ug7.W4(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? ep7.s1(ztc.w0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? ep7.s1(ztc.w0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (M0 != null) {
                                            z = M0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        PhotoViewer.q0().n1(arrayList, 0, 0L, 0L, 0L, new js8());
                                        break;
                                    } else {
                                        cm.t2(message, rcaVar.J, eVar);
                                    }
                                }
                            } else if (jwaVar.J) {
                                kj4.H(k5.a(ztc.w0).a).g(F0);
                                jwaVar.f(true);
                            } else {
                                E.P = true;
                                kj4.H(k5.a(ztc.w0).a).Z(F0, E, 0, 0);
                                jwaVar.f(true);
                                bw3.q(i2).y();
                            }
                            rcaVar.d(true);
                        }
                        if (view instanceof fwa) {
                            ((fwa) view).a();
                            break;
                        }
                    } else {
                        rcaVar.M.g(E, view, 0);
                        ho4 ho4Var = rcaVar.N;
                        int f1 = E.f1();
                        ho4Var.a = ug7.B0(E.k);
                        ho4Var.b = f1;
                        kz0Var.g(i);
                        if (!rcaVar.M.k()) {
                            kz0Var.m(0, ((rca) kz0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                iia iiaVar = (iia) frameLayout;
                try {
                    if (!(view instanceof rha)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof mha)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                iiaVar.g(i, (mha) view);
                                if (i2 != 1 && i2 != 11) {
                                    iiaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            iiaVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                iiaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        rha rhaVar = (rha) view;
                        if (rhaVar.r || (((vk9Var = rhaVar.x) != null && vk9Var.a) || i2 == 13 || i2 == 14)) {
                            iiaVar.j();
                            iiaVar.p(rhaVar, rhaVar.x);
                        } else if (!rhaVar.S || (document = rhaVar.d) == null) {
                            iiaVar.m(rhaVar, rhaVar.e);
                        } else if (iiaVar.d0 == 6) {
                            iiaVar.n(rhaVar, Long.valueOf(document.id), document, rhaVar.s, null);
                        } else {
                            iiaVar.n(rhaVar, null, document, rhaVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            iiaVar.performHapticFeedback(3, 1);
                        }
                    }
                    break;
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
