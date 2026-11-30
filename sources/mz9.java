// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz9 implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ mz9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // fa9
    public final void d(int i, View view) {
        k89 k89Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                rz9 rz9Var = (rz9) frameLayout;
                e eVar = rz9Var.H;
                ox0 ox0Var = rz9Var.c;
                a77 E = ox0Var.E(i);
                if (E != null) {
                    if (!rz9Var.J.u()) {
                        if (view instanceof oz9) {
                            sia siaVar = ((oz9) view).a;
                            a77 message = siaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (siaVar.H) {
                                if (message.g4() || a77.Q4(message.k)) {
                                    MediaController.z().V(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? ef7.s1(wec.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? ef7.s1(wec.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new gg8());
                                        break;
                                    } else {
                                        hl.r2(message, rz9Var.G, eVar);
                                    }
                                }
                            } else if (siaVar.G) {
                                zc4.H(k5.a(wec.t0).a).g(F0);
                                siaVar.f(true);
                            } else {
                                E.P = true;
                                zc4.H(k5.a(wec.t0).a).Y(F0, E, 0, 0);
                                siaVar.f(true);
                                yq3.q(i2).y();
                            }
                            rz9Var.d(true);
                        }
                        if (view instanceof oia) {
                            ((oia) view).a();
                            break;
                        }
                    } else {
                        rz9Var.J.h(E, view, 0);
                        th4 th4Var = rz9Var.K;
                        int e1 = E.e1();
                        th4Var.a = a77.B0(E.k);
                        th4Var.b = e1;
                        ox0Var.g(i);
                        if (!rz9Var.J.u()) {
                            ox0Var.l(0, ((rz9) ox0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                f5a f5aVar = (f5a) frameLayout;
                try {
                    if (!(view instanceof o4a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof j4a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                f5aVar.h(i, (j4a) view);
                                if (i2 != 1 && i2 != 11) {
                                    f5aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            f5aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                f5aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        o4a o4aVar = (o4a) view;
                        if (o4aVar.s || (((k89Var = o4aVar.y) != null && k89Var.a) || i2 == 13 || i2 == 14)) {
                            f5aVar.k();
                            f5aVar.q(o4aVar, o4aVar.y);
                        } else if (!o4aVar.R || (document = o4aVar.d) == null) {
                            f5aVar.n(o4aVar, o4aVar.e);
                        } else if (f5aVar.a0 == 6) {
                            f5aVar.o(o4aVar, Long.valueOf(document.id), document, o4aVar.w, null);
                        } else {
                            f5aVar.o(o4aVar, null, document, o4aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            f5aVar.performHapticFeedback(3, 1);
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
