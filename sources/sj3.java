// default package

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj3 implements pf9, qf9, mk4, vd, f45, sz7, g45, xna, df9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ sj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override // df9
    public final void e() {
        nm3 nm3Var = this.b;
        nm3Var.R = true;
        nm3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        vk3 vk3Var = this.b.D1;
        if (vk3Var == null) {
            return;
        }
        if (i == 0) {
            vk3Var.Q0(true);
        } else {
            vk3Var.l2(true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // pf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                zhc G = nm3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof xa7) {
                        xa7 xa7Var = (xa7) obj;
                        Bundle bundle = new Bundle();
                        long B0 = xa7.B0(xa7Var.k);
                        TLRPC.Message message = xa7Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", xa7.B0(message));
                        } else {
                            bundle.putLong("chat_id", -xa7.B0(message));
                        }
                        bundle.putInt("message_id", xa7Var.f1());
                        gw1 gw1Var = new gw1(bundle);
                        nm3.C3(gw1Var, xa7Var);
                        nm3Var.presentFragment(gw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    gw1 gw1Var2 = new gw1(bundle2);
                    b6a b6aVar = nm3Var.D0.m0;
                    b6aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= b6aVar.E.size()) {
                            gw1Var2.cc = arrayList;
                            nm3Var.presentFragment(gw1Var2);
                            break;
                        } else {
                            zhc G2 = b6aVar.G(i);
                            if (G2 != null) {
                                Object obj2 = G2.H;
                                if (obj2 instanceof TLRPC.Chat) {
                                    chat = (TLRPC.Chat) obj2;
                                    if (chat == null) {
                                        arrayList.add(chat);
                                    }
                                }
                            }
                            chat = null;
                            if (chat == null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                nm3Var.N3(i);
                break;
            default:
                Object I = nm3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof d49) {
                        d49 d49Var = (d49) view;
                        if (d49Var.o0) {
                            nm3Var.j5(d49Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = nm3Var.T0;
                    ul3 ul3Var = nm3Var.D0;
                    if (i2 != 10) {
                        nm3Var.D4(view, i, ul3Var.e0);
                        break;
                    } else {
                        tc9 tc9Var = ul3Var.b0;
                        nm3Var.E4(view, i, f, ul3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    nm3Var.presentFragment(gw1.da(ri3.n(tL_sponsoredPeer.peer)));
                    z5a z5aVar = nm3Var.D0.e0;
                    z5aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(z5aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // g45
    public final int h() {
        return this.b.getThemedColor(vxb.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 5:
                nm3Var.h4();
                break;
            case 6:
            case 7:
            default:
                nm3Var.getMessagesController().g2();
                nm3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        nm3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        nm3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    nm3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }

    @Override // f45
    public final void q(int i) {
        this.b.D3(i);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        nm3 nm3Var = this.b;
        nm3Var.w.j(eddVar);
        sw5 I0 = bm.I0(eddVar, false);
        nm3Var.l4 = I0.b;
        nm3Var.m4 = I0.d;
        int i = eddVar.a.f(8).d;
        if (nm3Var.n4 != i) {
            nm3Var.n4 = i;
            nm3Var.fragmentView.requestLayout();
        }
        nm3Var.G0.setPadding(0, nm3Var.l4, 0, 0);
        nm3Var.v5();
        for (UndoView undoView : nm3Var.z0) {
            if (undoView != null) {
                int i2 = nm3Var.m4 + nm3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        fl3 fl3Var = nm3Var.H3;
        if (fl3Var != null) {
            jrc.b(fl3Var, eddVar);
        }
        return edd.b;
    }

    @Override // pf9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
