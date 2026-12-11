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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj3 implements ne9, oe9, ak4, ud, u35, ty7, v35, nma, be9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ gj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        am3 am3Var = this.b;
        am3Var.w.j(kbdVar);
        xv5 I0 = am.I0(kbdVar, false);
        am3Var.l4 = I0.b;
        am3Var.m4 = I0.d;
        int i = kbdVar.a.f(8).d;
        if (am3Var.n4 != i) {
            am3Var.n4 = i;
            am3Var.fragmentView.requestLayout();
        }
        am3Var.G0.setPadding(0, am3Var.l4, 0, 0);
        am3Var.v5();
        for (UndoView undoView : am3Var.z0) {
            if (undoView != null) {
                int i2 = am3Var.m4 + am3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        sk3 sk3Var = am3Var.H3;
        if (sk3Var != null) {
            qpc.b(sk3Var, kbdVar);
        }
        return kbd.b;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // ne9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                ggc G = am3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof ca7) {
                        ca7 ca7Var = (ca7) obj;
                        Bundle bundle = new Bundle();
                        long B0 = ca7.B0(ca7Var.k);
                        TLRPC.Message message = ca7Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", ca7.B0(message));
                        } else {
                            bundle.putLong("chat_id", -ca7.B0(message));
                        }
                        bundle.putInt("message_id", ca7Var.f1());
                        hw1 hw1Var = new hw1(bundle);
                        am3.C3(hw1Var, ca7Var);
                        am3Var.presentFragment(hw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    hw1 hw1Var2 = new hw1(bundle2);
                    x4a x4aVar = am3Var.D0.m0;
                    x4aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= x4aVar.E.size()) {
                            hw1Var2.dc = arrayList;
                            am3Var.presentFragment(hw1Var2);
                            break;
                        } else {
                            ggc G2 = x4aVar.G(i);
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
                am3Var.N3(i);
                break;
            default:
                Object I = am3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof b39) {
                        b39 b39Var = (b39) view;
                        if (b39Var.o0) {
                            am3Var.j5(b39Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = am3Var.T0;
                    hl3 hl3Var = am3Var.D0;
                    if (i2 != 10) {
                        am3Var.D4(view, i, hl3Var.e0);
                        break;
                    } else {
                        k3a k3aVar = hl3Var.b0;
                        am3Var.E4(view, i, f, hl3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    am3Var.presentFragment(hw1.ha(fi3.n(tL_sponsoredPeer.peer)));
                    v4a v4aVar = am3Var.D0.e0;
                    v4aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(v4aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override // be9
    public final void e() {
        am3 am3Var = this.b;
        am3Var.R = true;
        am3Var.fragmentView.invalidate();
    }

    @Override // v35
    public final int f() {
        return this.b.getThemedColor(jwb.d6);
    }

    public final void h(int i) {
        ik3 ik3Var = this.b.D1;
        if (ik3Var == null) {
            return;
        }
        if (i == 0) {
            ik3Var.Q0(true);
        } else {
            ik3Var.l2(true, false);
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override // u35
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override // ne9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 5:
                am3Var.h4();
                break;
            case 6:
            case 7:
            default:
                am3Var.getMessagesController().g2();
                am3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        am3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        am3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    am3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
