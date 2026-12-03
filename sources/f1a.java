// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1a implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ f1a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // zb9
    public final void c(int i, View view) {
        ea9 ea9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                k1a k1aVar = (k1a) frameLayout;
                e eVar = k1aVar.H;
                ly0 ly0Var = k1aVar.c;
                s87 E = ly0Var.E(i);
                if (E != null) {
                    if (!k1aVar.J.x0()) {
                        if (view instanceof h1a) {
                            nka nkaVar = ((h1a) view).a;
                            s87 message = nkaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (nkaVar.H) {
                                if (message.g4() || s87.Q4(message.k)) {
                                    MediaController.y().U(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? yg7.s1(xgc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? yg7.s1(xgc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new ai8());
                                        break;
                                    } else {
                                        ol.r2(message, k1aVar.G, eVar);
                                    }
                                }
                            } else if (nkaVar.G) {
                                pe4.H(k5.a(xgc.t0).a).g(F0);
                                nkaVar.f(true);
                            } else {
                                E.P = true;
                                pe4.H(k5.a(xgc.t0).a).Z(F0, E, 0, 0);
                                nkaVar.f(true);
                                ms3.q(i2).y();
                            }
                            k1aVar.d(true);
                        }
                        if (view instanceof jka) {
                            ((jka) view).a();
                            break;
                        }
                    } else {
                        k1aVar.J.s(E, view, 0);
                        lj4 lj4Var = k1aVar.K;
                        int e1 = E.e1();
                        lj4Var.a = s87.B0(E.k);
                        lj4Var.b = e1;
                        ly0Var.g(i);
                        if (!k1aVar.J.x0()) {
                            ly0Var.m(0, ((k1a) ly0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                x6a x6aVar = (x6a) frameLayout;
                try {
                    if (!(view instanceof g6a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof b6a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                x6aVar.h(i, (b6a) view);
                                if (i2 != 1 && i2 != 11) {
                                    x6aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            x6aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                x6aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        g6a g6aVar = (g6a) view;
                        if (g6aVar.s || (((ea9Var = g6aVar.y) != null && ea9Var.a) || i2 == 13 || i2 == 14)) {
                            x6aVar.k();
                            x6aVar.q(g6aVar, g6aVar.y);
                        } else if (!g6aVar.R || (document = g6aVar.d) == null) {
                            x6aVar.n(g6aVar, g6aVar.e);
                        } else if (x6aVar.a0 == 6) {
                            x6aVar.o(g6aVar, Long.valueOf(document.id), document, g6aVar.w, null);
                        } else {
                            x6aVar.o(g6aVar, null, document, g6aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            x6aVar.performHapticFeedback(3, 1);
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
