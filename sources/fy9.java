// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy9 implements z89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ fy9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // z89
    public final void e(int i, View view) {
        e79 e79Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ky9 ky9Var = (ky9) frameLayout;
                e eVar = ky9Var.H;
                ox0 ox0Var = ky9Var.c;
                y57 E = ox0Var.E(i);
                if (E != null) {
                    if (!ky9Var.J.u()) {
                        if (view instanceof hy9) {
                            mha mhaVar = ((hy9) view).a;
                            y57 message = mhaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (mhaVar.H) {
                                if (message.g4() || y57.Q4(message.k)) {
                                    MediaController.z().W(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? ce7.s1(pdc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? ce7.s1(pdc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (M0 != null) {
                                            z = M0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        PhotoViewer.q0().n1(arrayList, 0, 0L, 0L, 0L, new ye8());
                                        break;
                                    } else {
                                        gl.r2(message, ky9Var.G, eVar);
                                    }
                                }
                            } else if (mhaVar.G) {
                                tc4.H(k5.a(pdc.t0).a).g(F0);
                                mhaVar.f(true);
                            } else {
                                E.P = true;
                                tc4.H(k5.a(pdc.t0).a).Y(F0, E, 0, 0);
                                mhaVar.f(true);
                                vq3.q(i2).y();
                            }
                            ky9Var.d(true);
                        }
                        if (view instanceof iha) {
                            ((iha) view).a();
                            break;
                        }
                    } else {
                        ky9Var.J.h(E, view, 0);
                        nh4 nh4Var = ky9Var.K;
                        int e1 = E.e1();
                        nh4Var.a = y57.B0(E.k);
                        nh4Var.b = e1;
                        ox0Var.g(i);
                        if (!ky9Var.J.u()) {
                            ox0Var.l(0, ((ky9) ox0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                y3a y3aVar = (y3a) frameLayout;
                try {
                    if (!(view instanceof h3a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof c3a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                y3aVar.h(i, (c3a) view);
                                if (i2 != 1 && i2 != 11) {
                                    y3aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            y3aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                y3aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        h3a h3aVar = (h3a) view;
                        if (h3aVar.s || (((e79Var = h3aVar.y) != null && e79Var.a) || i2 == 13 || i2 == 14)) {
                            y3aVar.k();
                            y3aVar.q(h3aVar, h3aVar.y);
                        } else if (!h3aVar.R || (document = h3aVar.d) == null) {
                            y3aVar.n(h3aVar, h3aVar.e);
                        } else if (y3aVar.a0 == 6) {
                            y3aVar.o(h3aVar, Long.valueOf(document.id), document, h3aVar.w, null);
                        } else {
                            y3aVar.o(h3aVar, null, document, h3aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            y3aVar.performHapticFeedback(3, 1);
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
