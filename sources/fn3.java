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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn3 implements do9, eo9, ep4, ve, aa5, s78, ba5, jxa, sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ fn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        zp3 zp3Var = this.b;
        zp3Var.w.j(w9fVar);
        t26 J0 = an.J0(w9fVar, false);
        zp3Var.o4 = J0.b;
        zp3Var.p4 = J0.d;
        int i = w9fVar.a.f(8).d;
        if (zp3Var.q4 != i) {
            zp3Var.q4 = i;
            zp3Var.fragmentView.requestLayout();
        }
        zp3Var.J0.setPadding(0, zp3Var.o4, 0, 0);
        zp3Var.C5();
        for (UndoView undoView : zp3Var.C0) {
            if (undoView != null) {
                int i2 = zp3Var.p4 + zp3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var != null) {
            sne.b(ro3Var, w9fVar);
        }
        return w9f.b;
    }

    @Override // ba5
    public final int c() {
        return this.b.getThemedColor(ord.X5);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // do9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                lce G = zp3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof vh7) {
                        vh7 vh7Var = (vh7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = vh7.E0(vh7Var.k);
                        TLRPC.Message message = vh7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", vh7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -vh7.E0(message));
                        }
                        bundle.putInt("message_id", vh7Var.i1());
                        rx1 rx1Var = new rx1(bundle);
                        zp3.J3(rx1Var, vh7Var);
                        zp3Var.presentFragment(rx1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    rx1 rx1Var2 = new rx1(bundle2);
                    ffa ffaVar = zp3Var.G0.p0;
                    ffaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= ffaVar.H.size()) {
                            rx1Var2.jc = arrayList;
                            zp3Var.presentFragment(rx1Var2);
                            break;
                        } else {
                            lce G2 = ffaVar.G(i);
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
                zp3Var.U3(i);
                break;
            default:
                Object I = zp3Var.G0.h0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof pc9) {
                        pc9 pc9Var = (pc9) view;
                        if (pc9Var.r0) {
                            zp3Var.q5(pc9Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = zp3Var.W0;
                    gp3 gp3Var = zp3Var.G0;
                    if (i2 != 10) {
                        zp3Var.K4(view, i, gp3Var.h0);
                        break;
                    } else {
                        tda tdaVar = gp3Var.e0;
                        zp3Var.L4(view, i, f, gp3Var.h0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    zp3Var.presentFragment(rx1.ra(dm3.n(tL_sponsoredPeer.peer)));
                    dfa dfaVar = zp3Var.G0.h0;
                    dfaVar.getClass();
                    u3d u3dVar = new u3d();
                    u3dVar.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(dfaVar.w0).sendRequest(u3dVar, null);
                    break;
                }
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override // sn9
    public final void f() {
        zp3 zp3Var = this.b;
        zp3Var.U = true;
        zp3Var.fragmentView.invalidate();
    }

    public final void h(int i) {
        ho3 ho3Var = this.b.G1;
        if (ho3Var == null) {
            return;
        }
        if (i == 0) {
            ho3Var.U0(true);
        } else {
            ho3Var.s2(true, false);
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 5:
                zp3Var.o4();
                break;
            case 6:
            case 7:
            default:
                zp3Var.getMessagesController().k2();
                zp3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        zp3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        zp3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    zp3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // aa5
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override // do9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }
}
