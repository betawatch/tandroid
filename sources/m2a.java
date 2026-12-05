// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m2a implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ m2a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // hd9
    public final void c(int i, View view) {
        nb9 nb9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                r2a r2aVar = (r2a) frameLayout;
                e eVar = r2aVar.H;
                my0 my0Var = r2aVar.c;
                e97 E = my0Var.E(i);
                if (E != null) {
                    if (!r2aVar.J.A0()) {
                        if (view instanceof o2a) {
                            vla vlaVar = ((o2a) view).a;
                            e97 message = vlaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (vlaVar.H) {
                                if (message.h4() || e97.R4(message.k)) {
                                    MediaController.z().V(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? kh7.s1(nic.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? kh7.s1(nic.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new ij8());
                                        break;
                                    } else {
                                        pl.s2(message, r2aVar.G, eVar);
                                    }
                                }
                            } else if (vlaVar.G) {
                                ze4.H(k5.a(nic.t0).a).g(F0);
                                vlaVar.f(true);
                            } else {
                                E.P = true;
                                ze4.H(k5.a(nic.t0).a).Z(F0, E, 0, 0);
                                vlaVar.f(true);
                                os3.q(i2).y();
                            }
                            r2aVar.d(true);
                        }
                        if (view instanceof qla) {
                            ((qla) view).a();
                            break;
                        }
                    } else {
                        r2aVar.J.n(E, view, 0);
                        wj4 wj4Var = r2aVar.K;
                        int f1 = E.f1();
                        wj4Var.a = e97.B0(E.k);
                        wj4Var.b = f1;
                        my0Var.g(i);
                        if (!r2aVar.J.A0()) {
                            my0Var.m(0, ((r2a) my0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                g8a g8aVar = (g8a) frameLayout;
                try {
                    if (!(view instanceof p7a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof k7a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                g8aVar.h(i, (k7a) view);
                                if (i2 != 1 && i2 != 11) {
                                    g8aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            g8aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                g8aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        p7a p7aVar = (p7a) view;
                        if (p7aVar.s || (((nb9Var = p7aVar.y) != null && nb9Var.a) || i2 == 13 || i2 == 14)) {
                            g8aVar.k();
                            g8aVar.q(p7aVar, p7aVar.y);
                        } else if (!p7aVar.R || (document = p7aVar.d) == null) {
                            g8aVar.n(p7aVar, p7aVar.e);
                        } else if (g8aVar.a0 == 6) {
                            g8aVar.o(p7aVar, Long.valueOf(document.id), document, p7aVar.w, null);
                        } else {
                            g8aVar.o(p7aVar, null, document, p7aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            g8aVar.performHapticFeedback(3, 1);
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
