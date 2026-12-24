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
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj3 implements qh9, rh9, lk4, vd, t45, l18, u45, bqa, eh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ sj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        om3 om3Var = this.b;
        om3Var.w.j(bhdVar);
        hx5 J0 = bm.J0(bhdVar, false);
        om3Var.l4 = J0.b;
        om3Var.m4 = J0.d;
        int i = bhdVar.a.f(8).d;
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
        fl3 fl3Var = om3Var.H3;
        if (fl3Var != null) {
            cvc.b(fl3Var, bhdVar);
        }
        return bhd.b;
    }

    @Override // eh9
    public final void d() {
        om3 om3Var = this.b;
        om3Var.R = true;
        om3Var.fragmentView.invalidate();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        this.b.O3(i);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // qh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                ykc G = om3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof fc7) {
                        fc7 fc7Var = (fc7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = fc7.E0(fc7Var.k);
                        TLRPC.Message message = fc7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", fc7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -fc7.E0(message));
                        }
                        bundle.putInt("message_id", fc7Var.i1());
                        zv1 zv1Var = new zv1(bundle);
                        om3.C3(zv1Var, fc7Var);
                        om3Var.presentFragment(zv1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    zv1 zv1Var2 = new zv1(bundle2);
                    d8a d8aVar = om3Var.D0.m0;
                    d8aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= d8aVar.E.size()) {
                            zv1Var2.fc = arrayList;
                            om3Var.presentFragment(zv1Var2);
                            break;
                        } else {
                            ykc G2 = d8aVar.G(i);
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
                    if (view instanceof d69) {
                        d69 d69Var = (d69) view;
                        if (d69Var.o0) {
                            om3Var.j5(d69Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = om3Var.T0;
                    ul3 ul3Var = om3Var.D0;
                    if (i2 != 10) {
                        om3Var.D4(view, i, ul3Var.e0);
                        break;
                    } else {
                        r6a r6aVar = ul3Var.b0;
                        om3Var.E4(view, i, f, ul3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    om3Var.presentFragment(zv1.fa(qi3.n(tL_sponsoredPeer.peer)));
                    b8a b8aVar = om3Var.D0.e0;
                    b8aVar.getClass();
                    TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
                    tLMethod_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(b8aVar.t0).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void g(int i) {
        vk3 vk3Var = this.b.D1;
        if (vk3Var == null) {
            return;
        }
        if (i == 0) {
            vk3Var.R0(true);
        } else {
            vk3Var.m2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.u5(z, arrayList, arrayList2, z2, true);
    }

    @Override // u45
    public final int i() {
        return this.b.getThemedColor(p0c.X5);
    }

    @Override // t45
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 5:
                om3Var.h4();
                break;
            case 6:
            case 7:
            default:
                om3Var.getMessagesController().i2();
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
                    zf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    om3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
