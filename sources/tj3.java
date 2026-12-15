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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements tf9, uf9, pk4, vd, i45, wz7, j45, boa, hf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ tj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        this.b.O3(i);
        return false;
    }

    @Override // hf9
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
    @Override // tf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                iic G = om3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof bb7) {
                        bb7 bb7Var = (bb7) obj;
                        Bundle bundle = new Bundle();
                        long B0 = bb7.B0(bb7Var.k);
                        TLRPC.Message message = bb7Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", bb7.B0(message));
                        } else {
                            bundle.putLong("chat_id", -bb7.B0(message));
                        }
                        bundle.putInt("message_id", bb7Var.f1());
                        gw1 gw1Var = new gw1(bundle);
                        om3.C3(gw1Var, bb7Var);
                        om3Var.presentFragment(gw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    gw1 gw1Var2 = new gw1(bundle2);
                    f6a f6aVar = om3Var.D0.m0;
                    f6aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= f6aVar.E.size()) {
                            gw1Var2.cc = arrayList;
                            om3Var.presentFragment(gw1Var2);
                            break;
                        } else {
                            iic G2 = f6aVar.G(i);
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
                    if (view instanceof h49) {
                        h49 h49Var = (h49) view;
                        if (h49Var.o0) {
                            om3Var.j5(h49Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = om3Var.T0;
                    vl3 vl3Var = om3Var.D0;
                    if (i2 != 10) {
                        om3Var.D4(view, i, vl3Var.e0);
                        break;
                    } else {
                        xc9 xc9Var = vl3Var.b0;
                        om3Var.E4(view, i, f, vl3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    om3Var.presentFragment(gw1.da(si3.n(tL_sponsoredPeer.peer)));
                    d6a d6aVar = om3Var.D0.e0;
                    d6aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(d6aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // j45
    public final int h() {
        return this.b.getThemedColor(eyb.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override // tf9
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
                    cg4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    om3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }

    @Override // i45
    public final void q(int i) {
        this.b.D3(i);
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        om3 om3Var = this.b;
        om3Var.w.j(pddVar);
        vw5 I0 = bm.I0(pddVar, false);
        om3Var.l4 = I0.b;
        om3Var.m4 = I0.d;
        int i = pddVar.a.f(8).d;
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
            trc.b(gl3Var, pddVar);
        }
        return pdd.b;
    }

    @Override // tf9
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
