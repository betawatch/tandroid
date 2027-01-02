// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv9 implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ nv9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // o79
    public final void f(int i, View view) {
        a69 a69Var;
        dsb dsbVar;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                rv9 rv9Var = (rv9) frameLayout;
                e eVar = rv9Var.K;
                xc xcVar = rv9Var.c;
                n57 E = xcVar.E(i);
                if (E != null) {
                    if (!rv9Var.M.r()) {
                        if (view instanceof pv9) {
                            aea aeaVar = ((pv9) view).a;
                            n57 message = aeaVar.getMessage();
                            dsb I0 = message.I0();
                            if (aeaVar.K) {
                                if (message.u4() || n57.f5(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        a9c a9cVar = message.k;
                                        boolean z = a9cVar != null && a9cVar.noforwards;
                                        jlb O0 = E.k.peer_id.channel_id != 0 ? rd7.w1(yhf.w0).O0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (O0 == null) {
                                            O0 = E.k.peer_id.chat_id != 0 ? rd7.w1(yhf.w0).O0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new kf8());
                                        break;
                                    } else {
                                        pm.u2(message, rv9Var.J, eVar);
                                    }
                                }
                            } else if (aeaVar.J) {
                                sc4.I(l5.a(yhf.w0).a).g(I0);
                                aeaVar.g(true);
                            } else {
                                E.P = true;
                                sc4.I(l5.a(yhf.w0).a).a0(I0, E, 0, 0);
                                aeaVar.g(true);
                                cr3.q(i2).y();
                            }
                            rv9Var.d(true);
                        }
                        if (view instanceof wda) {
                            ((wda) view).a();
                            break;
                        }
                    } else {
                        rv9Var.M.h(E, view, 0);
                        jh4 jh4Var = rv9Var.N;
                        int j1 = E.j1();
                        jh4Var.a = n57.E0(E.k);
                        jh4Var.b = j1;
                        xcVar.g(i);
                        if (!rv9Var.M.r()) {
                            xcVar.m(0, ((rv9) xcVar.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                d1a d1aVar = (d1a) frameLayout;
                try {
                    if (!(view instanceof n0a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof i0a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                d1aVar.g(i, (i0a) view);
                                if (i2 != 1 && i2 != 11) {
                                    d1aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            d1aVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                d1aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        n0a n0aVar = (n0a) view;
                        if (n0aVar.r || (((a69Var = n0aVar.x) != null && a69Var.a) || i2 == 13 || i2 == 14)) {
                            d1aVar.j();
                            d1aVar.p(n0aVar, n0aVar.x);
                        } else if (!n0aVar.S || (dsbVar = n0aVar.d) == null) {
                            d1aVar.m(n0aVar, n0aVar.e);
                        } else if (d1aVar.d0 == 6) {
                            d1aVar.n(n0aVar, Long.valueOf(dsbVar.id), dsbVar, n0aVar.s, null);
                        } else {
                            d1aVar.n(n0aVar, null, dsbVar, n0aVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            d1aVar.performHapticFeedback(3, 1);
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
