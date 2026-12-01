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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di3 implements jb9, kb9, pi4, ed, f15, vv7, g15, qja, xa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ di3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override // xa9
    public final void e() {
        yk3 yk3Var = this.b;
        yk3Var.R = true;
        yk3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        gj3 gj3Var = this.b.D1;
        if (gj3Var == null) {
            return;
        }
        if (i == 0) {
            gj3Var.R0(true);
        } else {
            gj3Var.o2(true, false);
        }
    }

    @Override // jb9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // g15
    public final int g() {
        return this.b.getThemedColor(etb.d6);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // jb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                hdc G = yk3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof z77) {
                        z77 z77Var = (z77) obj;
                        Bundle bundle = new Bundle();
                        long B0 = z77.B0(z77Var.k);
                        TLRPC.Message message = z77Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", z77.B0(message));
                        } else {
                            bundle.putLong("chat_id", -z77.B0(message));
                        }
                        bundle.putInt("message_id", z77Var.e1());
                        ov1 ov1Var = new ov1(bundle);
                        yk3.C3(ov1Var, z77Var);
                        yk3Var.presentFragment(ov1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    ov1 ov1Var2 = new ov1(bundle2);
                    e2a e2aVar = yk3Var.D0.m0;
                    e2aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= e2aVar.E.size()) {
                            ov1Var2.Ub = arrayList;
                            yk3Var.presentFragment(ov1Var2);
                            break;
                        } else {
                            hdc G2 = e2aVar.G(i);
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
                yk3Var.M3(i);
                break;
            default:
                Object I = yk3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof uz8) {
                        uz8 uz8Var = (uz8) view;
                        if (uz8Var.p0) {
                            yk3Var.i5(uz8Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = yk3Var.T0;
                    fk3 fk3Var = yk3Var.D0;
                    if (i2 != 10) {
                        yk3Var.C4(view, i, fk3Var.e0);
                        break;
                    } else {
                        c1a c1aVar = fk3Var.b0;
                        yk3Var.D4(view, i, f, fk3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    yk3Var.presentFragment(ov1.ga(bh3.n(tL_sponsoredPeer.peer)));
                    c2a c2aVar = yk3Var.D0.e0;
                    c2aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(c2aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override // f15
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        yk3 yk3Var = this.b;
        yk3Var.w.j(f8dVar);
        kt5 I0 = gl.I0(f8dVar, false);
        yk3Var.l4 = I0.b;
        yk3Var.m4 = I0.d;
        int i = f8dVar.a.f(8).d;
        if (yk3Var.n4 != i) {
            yk3Var.n4 = i;
            yk3Var.fragmentView.requestLayout();
        }
        yk3Var.G0.setPadding(0, yk3Var.l4, 0, 0);
        yk3Var.u5();
        for (UndoView undoView : yk3Var.z0) {
            if (undoView != null) {
                int i2 = yk3Var.m4 + yk3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var != null) {
            pmc.b(qj3Var, f8dVar);
        }
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 5:
                yk3Var.g4();
                break;
            case 6:
            case 7:
            default:
                yk3Var.getMessagesController().g2();
                yk3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        yk3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        yk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    yk3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
