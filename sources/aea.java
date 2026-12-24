// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aea implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ aea(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // io9
    public final void d(int i, View view) {
        pm9 pm9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                gea geaVar = (gea) frameLayout;
                e eVar = geaVar.K;
                j01 j01Var = geaVar.c;
                fi7 E = j01Var.E(i);
                if (E != null) {
                    if (!geaVar.M.r()) {
                        if (view instanceof dea) {
                            aya ayaVar = ((dea) view).a;
                            fi7 message = ayaVar.getMessage();
                            TLRPC.Document I0 = message.I0();
                            if (ayaVar.K) {
                                if (message.s4() || fi7.d5(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat N0 = E.k.peer_id.channel_id != 0 ? pq7.v1(hwc.w0).N0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (N0 == null) {
                                            N0 = E.k.peer_id.chat_id != 0 ? pq7.v1(hwc.w0).N0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (N0 != null) {
                                            z = N0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.r0().U1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.r0().U1(null, eVar, null);
                                        PhotoViewer.r0().o1(arrayList, 0, 0L, 0L, 0L, new wt8());
                                        break;
                                    } else {
                                        cn.u2(message, geaVar.J, eVar);
                                    }
                                }
                            } else if (ayaVar.J) {
                                ok4.I(k5.a(hwc.w0).a).g(I0);
                                ayaVar.f(true);
                            } else {
                                E.P = true;
                                ok4.I(k5.a(hwc.w0).a).a0(I0, E, 0, 0);
                                ayaVar.f(true);
                                ix3.q(i2).y();
                            }
                            geaVar.d(true);
                        }
                        if (view instanceof wxa) {
                            ((wxa) view).a();
                            break;
                        }
                    } else {
                        geaVar.M.g(E, view, 0);
                        op4 op4Var = geaVar.N;
                        int i1 = E.i1();
                        op4Var.a = fi7.E0(E.k);
                        op4Var.b = i1;
                        j01Var.g(i);
                        if (!geaVar.M.r()) {
                            j01Var.m(0, ((gea) j01Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                xja xjaVar = (xja) frameLayout;
                try {
                    if (!(view instanceof hja)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof cja)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                xjaVar.g(i, (cja) view);
                                if (i2 != 1 && i2 != 11) {
                                    xjaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            xjaVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                xjaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        hja hjaVar = (hja) view;
                        if (hjaVar.r || (((pm9Var = hjaVar.x) != null && pm9Var.a) || i2 == 13 || i2 == 14)) {
                            xjaVar.j();
                            xjaVar.p(hjaVar, hjaVar.x);
                        } else if (!hjaVar.S || (document = hjaVar.d) == null) {
                            xjaVar.m(hjaVar, hjaVar.e);
                        } else if (xjaVar.d0 == 6) {
                            xjaVar.n(hjaVar, Long.valueOf(document.id), document, hjaVar.s, null);
                        } else {
                            xjaVar.n(hjaVar, null, document, hjaVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            xjaVar.performHapticFeedback(3, 1);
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
