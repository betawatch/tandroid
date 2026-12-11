// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j3a implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ j3a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // me9
    public final void d(int i, View view) {
        sc9 sc9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                p3a p3aVar = (p3a) frameLayout;
                e eVar = p3aVar.H;
                wy0 wy0Var = p3aVar.c;
                ca7 E = wy0Var.E(i);
                if (E != null) {
                    if (!p3aVar.J.U()) {
                        if (view instanceof m3a) {
                            wma wmaVar = ((m3a) view).a;
                            ca7 message = wmaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (wmaVar.H) {
                                if (message.h4() || ca7.R4(message.k)) {
                                    MediaController.y().R(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? li7.s1(djc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? li7.s1(djc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new nk8());
                                        break;
                                    } else {
                                        am.t2(message, p3aVar.G, eVar);
                                    }
                                }
                            } else if (wmaVar.G) {
                                gf4.H(k5.a(djc.t0).a).g(F0);
                                wmaVar.f(true);
                            } else {
                                E.P = true;
                                gf4.H(k5.a(djc.t0).a).Z(F0, E, 0, 0);
                                wmaVar.f(true);
                                us3.q(i2).y();
                            }
                            p3aVar.d(true);
                        }
                        if (view instanceof rma) {
                            ((rma) view).a();
                            break;
                        }
                    } else {
                        p3aVar.J.r(E, view, 0);
                        ck4 ck4Var = p3aVar.K;
                        int f1 = E.f1();
                        ck4Var.a = ca7.B0(E.k);
                        ck4Var.b = f1;
                        wy0Var.g(i);
                        if (!p3aVar.J.U()) {
                            wy0Var.m(0, ((p3a) wy0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                e9a e9aVar = (e9a) frameLayout;
                try {
                    if (!(view instanceof n8a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof i8a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                e9aVar.h(i, (i8a) view);
                                if (i2 != 1 && i2 != 11) {
                                    e9aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            e9aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                e9aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        n8a n8aVar = (n8a) view;
                        if (n8aVar.s || (((sc9Var = n8aVar.y) != null && sc9Var.a) || i2 == 13 || i2 == 14)) {
                            e9aVar.k();
                            e9aVar.q(n8aVar, n8aVar.y);
                        } else if (!n8aVar.R || (document = n8aVar.d) == null) {
                            e9aVar.n(n8aVar, n8aVar.e);
                        } else if (e9aVar.a0 == 6) {
                            e9aVar.o(n8aVar, Long.valueOf(document.id), document, n8aVar.w, null);
                        } else {
                            e9aVar.o(n8aVar, null, document, n8aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            e9aVar.performHapticFeedback(3, 1);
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
