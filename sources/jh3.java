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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh3 implements ga9, ha9, rh4, fd, j05, qu7, k05, kia, v99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ jh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        gk3 gk3Var = this.b;
        gk3Var.w.j(a7dVar);
        os5 I0 = hl.I0(a7dVar, false);
        gk3Var.l4 = I0.b;
        gk3Var.m4 = I0.d;
        int i = a7dVar.a.f(8).d;
        if (gk3Var.n4 != i) {
            gk3Var.n4 = i;
            gk3Var.fragmentView.requestLayout();
        }
        gk3Var.G0.setPadding(0, gk3Var.l4, 0, 0);
        gk3Var.t5();
        for (UndoView undoView : gk3Var.z0) {
            if (undoView != null) {
                int i2 = gk3Var.m4 + gk3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null) {
            hlc.b(xi3Var, a7dVar);
        }
        return a7d.b;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        this.b.M3(i);
        return false;
    }

    @Override // v99
    public final void e() {
        gk3 gk3Var = this.b;
        gk3Var.R = true;
        gk3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        ni3 ni3Var = this.b.D1;
        if (ni3Var == null) {
            return;
        }
        if (i == 0) {
            ni3Var.R0(true);
        } else {
            ni3Var.n2(true, false);
        }
    }

    @Override // k05
    public final int g() {
        return this.b.getThemedColor(xrb.d6);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // ga9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                acc G = gk3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof a77) {
                        a77 a77Var = (a77) obj;
                        Bundle bundle = new Bundle();
                        long B0 = a77.B0(a77Var.k);
                        TLRPC.Message message = a77Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", a77.B0(message));
                        } else {
                            bundle.putLong("chat_id", -a77.B0(message));
                        }
                        bundle.putInt("message_id", a77Var.e1());
                        cv1 cv1Var = new cv1(bundle);
                        gk3.B3(cv1Var, a77Var);
                        gk3Var.presentFragment(cv1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    cv1 cv1Var2 = new cv1(bundle2);
                    b1a b1aVar = gk3Var.D0.m0;
                    b1aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= b1aVar.E.size()) {
                            cv1Var2.Ub = arrayList;
                            gk3Var.presentFragment(cv1Var2);
                            break;
                        } else {
                            acc G2 = b1aVar.G(i);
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
                gk3Var.L3(i);
                break;
            default:
                Object I = gk3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof qy8) {
                        qy8 qy8Var = (qy8) view;
                        if (qy8Var.p0) {
                            gk3Var.h5(qy8Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = gk3Var.T0;
                    mj3 mj3Var = gk3Var.D0;
                    if (i2 != 10) {
                        gk3Var.B4(view, i, mj3Var.e0);
                        break;
                    } else {
                        yz9 yz9Var = mj3Var.b0;
                        gk3Var.C4(view, i, f, mj3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    gk3Var.presentFragment(cv1.fa(ig3.n(tL_sponsoredPeer.peer)));
                    z0a z0aVar = gk3Var.D0.e0;
                    z0aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(z0aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.s5(z, arrayList, arrayList2, z2, true);
    }

    @Override // j05
    public final void j(int i) {
        this.b.C3(i);
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ga9
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 5:
                gk3Var.f4();
                break;
            case 6:
            case 7:
            default:
                gk3Var.getMessagesController().g2();
                gk3Var.z3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        gk3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        gk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    gk3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
