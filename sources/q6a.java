// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q6a implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ q6a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // ph9
    public final void e(int i, View view) {
        vf9 vf9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                w6a w6aVar = (w6a) frameLayout;
                e eVar = w6aVar.H;
                sy0 sy0Var = w6aVar.c;
                fc7 E = sy0Var.E(i);
                if (E != null) {
                    if (!w6aVar.J.m()) {
                        if (view instanceof t6a) {
                            jqa jqaVar = ((t6a) view).a;
                            fc7 message = jqaVar.getMessage();
                            TLRPC.Document I0 = message.I0();
                            if (jqaVar.H) {
                                if (message.q4() || fc7.b5(message.k)) {
                                    MediaController.y().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? pk7.u1(znc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? pk7.u1(znc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (M0 != null) {
                                            z = M0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new kn8());
                                        break;
                                    } else {
                                        bm.u2(message, w6aVar.G, eVar);
                                    }
                                }
                            } else if (jqaVar.G) {
                                uf4.I(k5.a(znc.t0).a).g(I0);
                                jqaVar.f(true);
                            } else {
                                E.P = true;
                                uf4.I(k5.a(znc.t0).a).a0(I0, E, 0, 0);
                                jqaVar.f(true);
                                ot3.q(i2).y();
                            }
                            w6aVar.d(true);
                        }
                        if (view instanceof fqa) {
                            ((fqa) view).a();
                            break;
                        }
                    } else {
                        w6aVar.J.f(E, view, 0);
                        nk4 nk4Var = w6aVar.K;
                        int i1 = E.i1();
                        nk4Var.a = fc7.E0(E.k);
                        nk4Var.b = i1;
                        sy0Var.g(i);
                        if (!w6aVar.J.m()) {
                            sy0Var.m(0, ((w6a) sy0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                jca jcaVar = (jca) frameLayout;
                try {
                    if (!(view instanceof sba)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof nba)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                jcaVar.g(i, (nba) view);
                                if (i2 != 1 && i2 != 11) {
                                    jcaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            jcaVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                jcaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        sba sbaVar = (sba) view;
                        if (sbaVar.r || (((vf9Var = sbaVar.x) != null && vf9Var.a) || i2 == 13 || i2 == 14)) {
                            jcaVar.j();
                            jcaVar.p(sbaVar, sbaVar.x);
                        } else if (!sbaVar.P || (document = sbaVar.d) == null) {
                            jcaVar.m(sbaVar, sbaVar.e);
                        } else if (jcaVar.a0 == 6) {
                            jcaVar.n(sbaVar, Long.valueOf(document.id), document, sbaVar.s, null);
                        } else {
                            jcaVar.n(sbaVar, null, document, sbaVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            jcaVar.performHapticFeedback(3, 1);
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
