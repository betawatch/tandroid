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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements sf9, tf9, ok4, vd, h45, vz7, i45, aoa, gf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ tj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override // gf9
    public final void e() {
        om3 om3Var = this.b;
        om3Var.R = true;
        om3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        wk3 wk3Var = this.b.D1;
        if (wk3Var == null) {
            return;
        }
        if (i == 0) {
            wk3Var.Q0(true);
        } else {
            wk3Var.l2(true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // sf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                gic G = om3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof ab7) {
                        ab7 ab7Var = (ab7) obj;
                        Bundle bundle = new Bundle();
                        long B0 = ab7.B0(ab7Var.k);
                        TLRPC.Message message = ab7Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", ab7.B0(message));
                        } else {
                            bundle.putLong("chat_id", -ab7.B0(message));
                        }
                        bundle.putInt("message_id", ab7Var.f1());
                        gw1 gw1Var = new gw1(bundle);
                        om3.C3(gw1Var, ab7Var);
                        om3Var.presentFragment(gw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    gw1 gw1Var2 = new gw1(bundle2);
                    e6a e6aVar = om3Var.D0.m0;
                    e6aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= e6aVar.E.size()) {
                            gw1Var2.cc = arrayList;
                            om3Var.presentFragment(gw1Var2);
                            break;
                        } else {
                            gic G2 = e6aVar.G(i);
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
                om3Var.N3(i);
                break;
            default:
                Object I = om3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof g49) {
                        g49 g49Var = (g49) view;
                        if (g49Var.o0) {
                            om3Var.j5(g49Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = om3Var.T0;
                    vl3 vl3Var = om3Var.D0;
                    if (i2 != 10) {
                        om3Var.D4(view, i, vl3Var.e0);
                        break;
                    } else {
                        wc9 wc9Var = vl3Var.b0;
                        om3Var.E4(view, i, f, vl3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    om3Var.presentFragment(gw1.da(si3.n(tL_sponsoredPeer.peer)));
                    c6a c6aVar = om3Var.D0.e0;
                    c6aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(c6aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // i45
    public final int h() {
        return this.b.getThemedColor(cyb.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 5:
                om3Var.h4();
                break;
            case 6:
            case 7:
            default:
                om3Var.getMessagesController().g2();
                om3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        om3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        om3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    om3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }

    @Override // h45
    public final void q(int i) {
        this.b.D3(i);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        om3 om3Var = this.b;
        om3Var.w.j(nddVar);
        uw5 I0 = bm.I0(nddVar, false);
        om3Var.l4 = I0.b;
        om3Var.m4 = I0.d;
        int i = nddVar.a.f(8).d;
        if (om3Var.n4 != i) {
            om3Var.n4 = i;
            om3Var.fragmentView.requestLayout();
        }
        om3Var.G0.setPadding(0, om3Var.l4, 0, 0);
        om3Var.v5();
        for (UndoView undoView : om3Var.z0) {
            if (undoView != null) {
                int i2 = om3Var.m4 + om3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        gl3 gl3Var = om3Var.H3;
        if (gl3Var != null) {
            rrc.b(gl3Var, nddVar);
        }
        return ndd.b;
    }

    @Override // sf9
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
