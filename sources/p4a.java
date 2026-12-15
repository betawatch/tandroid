// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p4a implements of9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ p4a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // of9
    public final void c(int i, View view) {
        ud9 ud9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                u4a u4aVar = (u4a) frameLayout;
                e eVar = u4aVar.H;
                wy0 wy0Var = u4aVar.c;
                xa7 E = wy0Var.E(i);
                if (E != null) {
                    if (!u4aVar.J.u()) {
                        if (view instanceof r4a) {
                            foa foaVar = ((r4a) view).a;
                            xa7 message = foaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (foaVar.H) {
                                if (message.i4() || xa7.T4(message.k)) {
                                    MediaController.y().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? ij7.s1(wkc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? ij7.s1(wkc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (M0 != null) {
                                            z = M0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new ol8());
                                        break;
                                    } else {
                                        bm.t2(message, u4aVar.G, eVar);
                                    }
                                }
                            } else if (foaVar.G) {
                                uf4.H(k5.a(wkc.t0).a).g(F0);
                                foaVar.f(true);
                            } else {
                                E.P = true;
                                uf4.H(k5.a(wkc.t0).a).Z(F0, E, 0, 0);
                                foaVar.f(true);
                                it3.q(i2).y();
                            }
                            u4aVar.d(true);
                        }
                        if (view instanceof boa) {
                            ((boa) view).a();
                            break;
                        }
                    } else {
                        u4aVar.J.i(E, view, 0);
                        ok4 ok4Var = u4aVar.K;
                        int f1 = E.f1();
                        ok4Var.a = xa7.B0(E.k);
                        ok4Var.b = f1;
                        wy0Var.g(i);
                        if (!u4aVar.J.u()) {
                            wy0Var.m(0, ((u4a) wy0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                jaa jaaVar = (jaa) frameLayout;
                try {
                    if (!(view instanceof r9a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof m9a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                jaaVar.h(i, (m9a) view);
                                if (i2 != 1 && i2 != 11) {
                                    jaaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            jaaVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                jaaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        r9a r9aVar = (r9a) view;
                        if (r9aVar.s || (((ud9Var = r9aVar.y) != null && ud9Var.a) || i2 == 13 || i2 == 14)) {
                            jaaVar.k();
                            jaaVar.q(r9aVar, r9aVar.y);
                        } else if (!r9aVar.R || (document = r9aVar.d) == null) {
                            jaaVar.n(r9aVar, r9aVar.e);
                        } else if (jaaVar.a0 == 6) {
                            jaaVar.o(r9aVar, Long.valueOf(document.id), document, r9aVar.w, null);
                        } else {
                            jaaVar.o(r9aVar, null, document, r9aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            jaaVar.performHapticFeedback(3, 1);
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
