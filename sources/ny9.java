// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny9 implements i99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ ny9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // i99
    public final void d(int i, View view) {
        l79 l79Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                sy9 sy9Var = (sy9) frameLayout;
                e eVar = sy9Var.H;
                ny0 ny0Var = sy9Var.c;
                s67 E = ny0Var.E(i);
                if (E != null) {
                    if (!sy9Var.J.u()) {
                        if (view instanceof py9) {
                            tha thaVar = ((py9) view).a;
                            s67 message = thaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (thaVar.H) {
                                if (message.g4() || s67.Q4(message.k)) {
                                    MediaController.z().V(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat N0 = E.k.peer_id.channel_id != 0 ? ye7.t1(aec.t0).N0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (N0 == null) {
                                            N0 = E.k.peer_id.chat_id != 0 ? ye7.t1(aec.t0).N0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (N0 != null) {
                                            z = N0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new if8());
                                        break;
                                    } else {
                                        hm.q2(message, sy9Var.G, eVar);
                                    }
                                }
                            } else if (thaVar.G) {
                                ad4.G(k5.a(aec.t0).a).f(F0);
                                thaVar.f(true);
                            } else {
                                E.P = true;
                                ad4.G(k5.a(aec.t0).a).X(F0, E, 0, 0);
                                thaVar.f(true);
                                sr3.q(i2).y();
                            }
                            sy9Var.d(true);
                        }
                        if (view instanceof pha) {
                            ((pha) view).a();
                            break;
                        }
                    } else {
                        sy9Var.J.h(E, view, 0);
                        wh4 wh4Var = sy9Var.K;
                        int e1 = E.e1();
                        wh4Var.a = s67.B0(E.k);
                        wh4Var.b = e1;
                        ny0Var.g(i);
                        if (!sy9Var.J.u()) {
                            ny0Var.l(0, ((sy9) ny0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                g4a g4aVar = (g4a) frameLayout;
                try {
                    if (!(view instanceof p3a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof k3a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                g4aVar.h(i, (k3a) view);
                                if (i2 != 1 && i2 != 11) {
                                    g4aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            g4aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                g4aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        p3a p3aVar = (p3a) view;
                        if (p3aVar.s || (((l79Var = p3aVar.y) != null && l79Var.a) || i2 == 13 || i2 == 14)) {
                            g4aVar.k();
                            g4aVar.q(p3aVar, p3aVar.y);
                        } else if (!p3aVar.R || (document = p3aVar.d) == null) {
                            g4aVar.n(p3aVar, p3aVar.e);
                        } else if (g4aVar.a0 == 6) {
                            g4aVar.o(p3aVar, Long.valueOf(document.id), document, p3aVar.w, null);
                        } else {
                            g4aVar.o(p3aVar, null, document, p3aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            g4aVar.performHapticFeedback(3, 1);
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
