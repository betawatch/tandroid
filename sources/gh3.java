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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh3 implements a99, b99, lh4, ed, oz4, it7, pz4, eha, p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ gh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // a99
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        dk3 dk3Var = this.b;
        dk3Var.w.j(i5dVar);
        lr5 I0 = gl.I0(i5dVar, false);
        dk3Var.l4 = I0.b;
        dk3Var.m4 = I0.d;
        int i = i5dVar.a.f(8).d;
        if (dk3Var.n4 != i) {
            dk3Var.n4 = i;
            dk3Var.fragmentView.requestLayout();
        }
        dk3Var.G0.setPadding(0, dk3Var.l4, 0, 0);
        dk3Var.t5();
        for (UndoView undoView : dk3Var.z0) {
            if (undoView != null) {
                int i2 = dk3Var.m4 + dk3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null) {
            zjc.b(ui3Var, i5dVar);
        }
        return i5d.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // a99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                tac G = dk3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof y57) {
                        y57 y57Var = (y57) obj;
                        Bundle bundle = new Bundle();
                        long B0 = y57.B0(y57Var.k);
                        TLRPC.Message message = y57Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", y57.B0(message));
                        } else {
                            bundle.putLong("chat_id", -y57.B0(message));
                        }
                        bundle.putInt("message_id", y57Var.e1());
                        cv1 cv1Var = new cv1(bundle);
                        dk3.B3(cv1Var, y57Var);
                        dk3Var.presentFragment(cv1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    cv1 cv1Var2 = new cv1(bundle2);
                    uz9 uz9Var = dk3Var.D0.m0;
                    uz9Var.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= uz9Var.E.size()) {
                            cv1Var2.Rb = arrayList;
                            dk3Var.presentFragment(cv1Var2);
                            break;
                        } else {
                            tac G2 = uz9Var.G(i);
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
                dk3Var.L3(i);
                break;
            default:
                Object I = dk3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof hx8) {
                        hx8 hx8Var = (hx8) view;
                        if (hx8Var.p0) {
                            dk3Var.h5(hx8Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = dk3Var.T0;
                    kj3 kj3Var = dk3Var.D0;
                    if (i2 != 10) {
                        dk3Var.B4(view, i, kj3Var.e0);
                        break;
                    } else {
                        ry9 ry9Var = kj3Var.b0;
                        dk3Var.C4(view, i, f, kj3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    dk3Var.presentFragment(cv1.ga(fg3.n(tL_sponsoredPeer.peer)));
                    sz9 sz9Var = dk3Var.D0.e0;
                    sz9Var.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(sz9Var.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // b99
    public final boolean e(int i, View view) {
        this.b.M3(i);
        return false;
    }

    @Override // p89
    public final void f() {
        dk3 dk3Var = this.b;
        dk3Var.R = true;
        dk3Var.fragmentView.invalidate();
    }

    public final void g(int i) {
        ki3 ki3Var = this.b.D1;
        if (ki3Var == null) {
            return;
        }
        if (i == 0) {
            ki3Var.R0(true);
        } else {
            ki3Var.n2(true, false);
        }
    }

    @Override // pz4
    public final int h() {
        return this.b.getThemedColor(pqb.d6);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.s5(z, arrayList, arrayList2, z2, true);
    }

    @Override // oz4
    public final void q(int i) {
        this.b.C3(i);
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 5:
                dk3Var.f4();
                break;
            case 6:
            case 7:
            default:
                dk3Var.getMessagesController().g2();
                dk3Var.z3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        dk3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        dk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    dk3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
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
