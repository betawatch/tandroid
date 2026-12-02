// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0a implements ib9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ q0a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // ib9
    public final void c(int i, View view) {
        o99 o99Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                v0a v0aVar = (v0a) frameLayout;
                e eVar = v0aVar.H;
                zx0 zx0Var = v0aVar.c;
                z77 E = zx0Var.E(i);
                if (E != null) {
                    if (!v0aVar.J.j0()) {
                        if (view instanceof s0a) {
                            yja yjaVar = ((s0a) view).a;
                            z77 message = yjaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (yjaVar.H) {
                                if (message.g4() || z77.Q4(message.k)) {
                                    MediaController.z().V(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? fg7.s1(dgc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? fg7.s1(dgc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new lh8());
                                        break;
                                    } else {
                                        gl.r2(message, v0aVar.G, eVar);
                                    }
                                }
                            } else if (yjaVar.G) {
                                ud4.H(k5.a(dgc.t0).a).g(F0);
                                yjaVar.f(true);
                            } else {
                                E.P = true;
                                ud4.H(k5.a(dgc.t0).a).Z(F0, E, 0, 0);
                                yjaVar.f(true);
                                sr3.q(i2).y();
                            }
                            v0aVar.d(true);
                        }
                        if (view instanceof uja) {
                            ((uja) view).a();
                            break;
                        }
                    } else {
                        v0aVar.J.s(E, view, 0);
                        ri4 ri4Var = v0aVar.K;
                        int e1 = E.e1();
                        ri4Var.a = z77.B0(E.k);
                        ri4Var.b = e1;
                        zx0Var.g(i);
                        if (!v0aVar.J.j0()) {
                            zx0Var.l(0, ((v0a) zx0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                i6a i6aVar = (i6a) frameLayout;
                try {
                    if (!(view instanceof r5a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof m5a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                i6aVar.h(i, (m5a) view);
                                if (i2 != 1 && i2 != 11) {
                                    i6aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            i6aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                i6aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        r5a r5aVar = (r5a) view;
                        if (r5aVar.s || (((o99Var = r5aVar.y) != null && o99Var.a) || i2 == 13 || i2 == 14)) {
                            i6aVar.k();
                            i6aVar.q(r5aVar, r5aVar.y);
                        } else if (!r5aVar.R || (document = r5aVar.d) == null) {
                            i6aVar.n(r5aVar, r5aVar.e);
                        } else if (i6aVar.a0 == 6) {
                            i6aVar.o(r5aVar, Long.valueOf(document.id), document, r5aVar.w, null);
                        } else {
                            i6aVar.o(r5aVar, null, document, r5aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            i6aVar.performHapticFeedback(3, 1);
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
