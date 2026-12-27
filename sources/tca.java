// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tca implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ tca(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // dn9
    public final void e(int i, View view) {
        kl9 kl9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                zca zcaVar = (zca) frameLayout;
                e eVar = zcaVar.K;
                zc zcVar = zcaVar.c;
                hh7 E = zcVar.E(i);
                if (E != null) {
                    if (!zcaVar.M.z()) {
                        if (view instanceof wca) {
                            rwa rwaVar = ((wca) view).a;
                            hh7 message = rwaVar.getMessage();
                            TLRPC.Document I0 = message.I0();
                            if (rwaVar.K) {
                                if (message.s4() || hh7.d5(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat O0 = E.k.peer_id.channel_id != 0 ? wp7.w1(aee.w0).O0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (O0 == null) {
                                            O0 = E.k.peer_id.chat_id != 0 ? wp7.w1(aee.w0).O0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new ss8());
                                        break;
                                    } else {
                                        an.u2(message, zcaVar.J, eVar);
                                    }
                                }
                            } else if (rwaVar.J) {
                                gk4.I(k5.a(aee.w0).a).g(I0);
                                rwaVar.f(true);
                            } else {
                                E.P = true;
                                gk4.I(k5.a(aee.w0).a).a0(I0, E, 0, 0);
                                rwaVar.f(true);
                                bx3.q(i2).y();
                            }
                            zcaVar.d(true);
                        }
                        if (view instanceof nwa) {
                            ((nwa) view).a();
                            break;
                        }
                    } else {
                        zcaVar.M.l(E, view, 0);
                        fp4 fp4Var = zcaVar.N;
                        int i1 = E.i1();
                        fp4Var.a = hh7.E0(E.k);
                        fp4Var.b = i1;
                        zcVar.g(i);
                        if (!zcaVar.M.z()) {
                            zcVar.m(0, ((zca) zcVar.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                pia piaVar = (pia) frameLayout;
                try {
                    if (!(view instanceof zha)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof uha)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                piaVar.g(i, (uha) view);
                                if (i2 != 1 && i2 != 11) {
                                    piaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            piaVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                piaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        zha zhaVar = (zha) view;
                        if (zhaVar.r || (((kl9Var = zhaVar.x) != null && kl9Var.a) || i2 == 13 || i2 == 14)) {
                            piaVar.j();
                            piaVar.p(zhaVar, zhaVar.x);
                        } else if (!zhaVar.S || (document = zhaVar.d) == null) {
                            piaVar.m(zhaVar, zhaVar.e);
                        } else if (piaVar.d0 == 6) {
                            piaVar.n(zhaVar, Long.valueOf(document.id), document, zhaVar.s, null);
                        } else {
                            piaVar.n(zhaVar, null, document, zhaVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            piaVar.performHapticFeedback(3, 1);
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
