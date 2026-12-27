// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sda implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ sda(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // co9
    public final void e(int i, View view) {
        jm9 jm9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                yda ydaVar = (yda) frameLayout;
                e eVar = ydaVar.K;
                zc zcVar = ydaVar.c;
                vh7 E = zcVar.E(i);
                if (E != null) {
                    if (!ydaVar.M.z()) {
                        if (view instanceof vda) {
                            rxa rxaVar = ((vda) view).a;
                            vh7 message = rxaVar.getMessage();
                            TLRPC.Document I0 = message.I0();
                            if (rxaVar.K) {
                                if (message.s4() || vh7.d5(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat O0 = E.k.peer_id.channel_id != 0 ? kq7.w1(mfe.w0).O0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (O0 == null) {
                                            O0 = E.k.peer_id.chat_id != 0 ? kq7.w1(mfe.w0).O0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new st8());
                                        break;
                                    } else {
                                        an.u2(message, ydaVar.J, eVar);
                                    }
                                }
                            } else if (rxaVar.J) {
                                hk4.I(k5.a(mfe.w0).a).g(I0);
                                rxaVar.f(true);
                            } else {
                                E.P = true;
                                hk4.I(k5.a(mfe.w0).a).a0(I0, E, 0, 0);
                                rxaVar.f(true);
                                cx3.q(i2).y();
                            }
                            ydaVar.d(true);
                        }
                        if (view instanceof nxa) {
                            ((nxa) view).a();
                            break;
                        }
                    } else {
                        ydaVar.M.l(E, view, 0);
                        gp4 gp4Var = ydaVar.N;
                        int i1 = E.i1();
                        gp4Var.a = vh7.E0(E.k);
                        gp4Var.b = i1;
                        zcVar.g(i);
                        if (!ydaVar.M.z()) {
                            zcVar.m(0, ((yda) zcVar.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                pja pjaVar = (pja) frameLayout;
                try {
                    if (!(view instanceof zia)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof uia)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                pjaVar.g(i, (uia) view);
                                if (i2 != 1 && i2 != 11) {
                                    pjaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            pjaVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                pjaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        zia ziaVar = (zia) view;
                        if (ziaVar.r || (((jm9Var = ziaVar.x) != null && jm9Var.a) || i2 == 13 || i2 == 14)) {
                            pjaVar.j();
                            pjaVar.p(ziaVar, ziaVar.x);
                        } else if (!ziaVar.S || (document = ziaVar.d) == null) {
                            pjaVar.m(ziaVar, ziaVar.e);
                        } else if (pjaVar.d0 == 6) {
                            pjaVar.n(ziaVar, Long.valueOf(document.id), document, ziaVar.s, null);
                        } else {
                            pjaVar.n(ziaVar, null, document, ziaVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            pjaVar.performHapticFeedback(3, 1);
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
