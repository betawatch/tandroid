// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g1a implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ g1a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // ac9
    public final void c(int i, View view) {
        fa9 fa9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                l1a l1aVar = (l1a) frameLayout;
                e eVar = l1aVar.H;
                ly0 ly0Var = l1aVar.c;
                t87 E = ly0Var.E(i);
                if (E != null) {
                    if (!l1aVar.J.x0()) {
                        if (view instanceof i1a) {
                            oka okaVar = ((i1a) view).a;
                            t87 message = okaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (okaVar.H) {
                                if (message.g4() || t87.Q4(message.k)) {
                                    MediaController.y().U(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? zg7.s1(ygc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? zg7.s1(ygc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new bi8());
                                        break;
                                    } else {
                                        ol.r2(message, l1aVar.G, eVar);
                                    }
                                }
                            } else if (okaVar.G) {
                                qe4.H(k5.a(ygc.t0).a).g(F0);
                                okaVar.f(true);
                            } else {
                                E.P = true;
                                qe4.H(k5.a(ygc.t0).a).Z(F0, E, 0, 0);
                                okaVar.f(true);
                                ms3.q(i2).y();
                            }
                            l1aVar.d(true);
                        }
                        if (view instanceof kka) {
                            ((kka) view).a();
                            break;
                        }
                    } else {
                        l1aVar.J.s(E, view, 0);
                        mj4 mj4Var = l1aVar.K;
                        int e1 = E.e1();
                        mj4Var.a = t87.B0(E.k);
                        mj4Var.b = e1;
                        ly0Var.g(i);
                        if (!l1aVar.J.x0()) {
                            ly0Var.m(0, ((l1a) ly0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                y6a y6aVar = (y6a) frameLayout;
                try {
                    if (!(view instanceof h6a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof c6a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                y6aVar.h(i, (c6a) view);
                                if (i2 != 1 && i2 != 11) {
                                    y6aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            y6aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                y6aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        h6a h6aVar = (h6a) view;
                        if (h6aVar.s || (((fa9Var = h6aVar.y) != null && fa9Var.a) || i2 == 13 || i2 == 14)) {
                            y6aVar.k();
                            y6aVar.q(h6aVar, h6aVar.y);
                        } else if (!h6aVar.R || (document = h6aVar.d) == null) {
                            y6aVar.n(h6aVar, h6aVar.e);
                        } else if (y6aVar.a0 == 6) {
                            y6aVar.o(h6aVar, Long.valueOf(document.id), document, h6aVar.w, null);
                        } else {
                            y6aVar.o(h6aVar, null, document, h6aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            y6aVar.performHapticFeedback(3, 1);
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
