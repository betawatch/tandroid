// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3a implements ve9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ s3a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // ve9
    public final void d(int i, View view) {
        bd9 bd9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                y3a y3aVar = (y3a) frameLayout;
                e eVar = y3aVar.H;
                wy0 wy0Var = y3aVar.c;
                pa7 E = wy0Var.E(i);
                if (E != null) {
                    if (!y3aVar.J.x()) {
                        if (view instanceof v3a) {
                            dna dnaVar = ((v3a) view).a;
                            pa7 message = dnaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (dnaVar.H) {
                                if (message.h4() || pa7.R4(message.k)) {
                                    MediaController.z().V(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? xi7.s1(njc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? xi7.s1(njc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new xk8());
                                        break;
                                    } else {
                                        bm.t2(message, y3aVar.G, eVar);
                                    }
                                }
                            } else if (dnaVar.G) {
                                hf4.H(k5.a(njc.t0).a).g(F0);
                                dnaVar.f(true);
                            } else {
                                E.P = true;
                                hf4.H(k5.a(njc.t0).a).Z(F0, E, 0, 0);
                                dnaVar.f(true);
                                ws3.q(i2).y();
                            }
                            y3aVar.d(true);
                        }
                        if (view instanceof yma) {
                            ((yma) view).a();
                            break;
                        }
                    } else {
                        y3aVar.J.n(E, view, 0);
                        ck4 ck4Var = y3aVar.K;
                        int f1 = E.f1();
                        ck4Var.a = pa7.B0(E.k);
                        ck4Var.b = f1;
                        wy0Var.g(i);
                        if (!y3aVar.J.x()) {
                            wy0Var.m(0, ((y3a) wy0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                m9a m9aVar = (m9a) frameLayout;
                try {
                    if (!(view instanceof u8a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof p8a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                m9aVar.h(i, (p8a) view);
                                if (i2 != 1 && i2 != 11) {
                                    m9aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            m9aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                m9aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        u8a u8aVar = (u8a) view;
                        if (u8aVar.s || (((bd9Var = u8aVar.y) != null && bd9Var.a) || i2 == 13 || i2 == 14)) {
                            m9aVar.k();
                            m9aVar.q(u8aVar, u8aVar.y);
                        } else if (!u8aVar.R || (document = u8aVar.d) == null) {
                            m9aVar.n(u8aVar, u8aVar.e);
                        } else if (m9aVar.a0 == 6) {
                            m9aVar.o(u8aVar, Long.valueOf(document.id), document, u8aVar.w, null);
                        } else {
                            m9aVar.o(u8aVar, null, document, u8aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            m9aVar.performHapticFeedback(3, 1);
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
