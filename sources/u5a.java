// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u5a implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ u5a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // qg9
    public final void f(int i, View view) {
        af9 af9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                z5a z5aVar = (z5a) frameLayout;
                e eVar = z5aVar.K;
                vc vcVar = z5aVar.c;
                dc7 E = vcVar.E(i);
                if (E != null) {
                    if (!z5aVar.M.q()) {
                        if (view instanceof w5a) {
                            cpa cpaVar = ((w5a) view).a;
                            dc7 message = cpaVar.getMessage();
                            TLRPC.Document I0 = message.I0();
                            if (cpaVar.K) {
                                if (message.u4() || dc7.f5(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        bxb O0 = E.k.peer_id.channel_id != 0 ? mk7.w1(t9f.w0).O0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (O0 == null) {
                                            O0 = E.k.peer_id.chat_id != 0 ? mk7.w1(t9f.w0).O0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (O0 != null) {
                                            z = O0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new zm8());
                                        break;
                                    } else {
                                        nm.u2(message, z5aVar.J, eVar);
                                    }
                                }
                            } else if (cpaVar.J) {
                                pg4.I(j5.a(t9f.w0).a).g(I0);
                                cpaVar.f(true);
                            } else {
                                E.P = true;
                                pg4.I(j5.a(t9f.w0).a).a0(I0, E, 0, 0);
                                cpaVar.f(true);
                                bu3.q(i2).y();
                            }
                            z5aVar.d(true);
                        }
                        if (view instanceof yoa) {
                            ((yoa) view).a();
                            break;
                        }
                    } else {
                        z5aVar.M.i(E, view, 0);
                        ol4 ol4Var = z5aVar.N;
                        int j1 = E.j1();
                        ol4Var.a = dc7.E0(E.k);
                        ol4Var.b = j1;
                        vcVar.g(i);
                        if (!z5aVar.M.q()) {
                            vcVar.m(0, ((z5a) vcVar.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                qba qbaVar = (qba) frameLayout;
                try {
                    if (!(view instanceof aba)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof vaa)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                qbaVar.g(i, (vaa) view);
                                if (i2 != 1 && i2 != 11) {
                                    qbaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            qbaVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                qbaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        aba abaVar = (aba) view;
                        if (abaVar.r || (((af9Var = abaVar.x) != null && af9Var.a) || i2 == 13 || i2 == 14)) {
                            qbaVar.j();
                            qbaVar.p(abaVar, abaVar.x);
                        } else if (!abaVar.S || (document = abaVar.d) == null) {
                            qbaVar.m(abaVar, abaVar.e);
                        } else if (qbaVar.d0 == 6) {
                            qbaVar.n(abaVar, Long.valueOf(document.id), document, abaVar.s, null);
                        } else {
                            qbaVar.n(abaVar, null, document, abaVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            qbaVar.performHapticFeedback(3, 1);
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
