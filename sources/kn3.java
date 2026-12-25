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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements jn9, kn9, kp4, we, ea5, a78, fa5, rwa, ym9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ kn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // jn9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override // ym9
    public final void e() {
        eq3 eq3Var = this.b;
        eq3Var.U = true;
        eq3Var.fragmentView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // jn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                yrc G = eq3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof qh7) {
                        qh7 qh7Var = (qh7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = qh7.E0(qh7Var.k);
                        TLRPC.Message message = qh7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", qh7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -qh7.E0(message));
                        }
                        bundle.putInt("message_id", qh7Var.i1());
                        wx1 wx1Var = new wx1(bundle);
                        eq3.J3(wx1Var, qh7Var);
                        eq3Var.presentFragment(wx1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    wx1 wx1Var2 = new wx1(bundle2);
                    nea neaVar = eq3Var.G0.p0;
                    neaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= neaVar.H.size()) {
                            wx1Var2.ic = arrayList;
                            eq3Var.presentFragment(wx1Var2);
                            break;
                        } else {
                            yrc G2 = neaVar.G(i);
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
                eq3Var.U3(i);
                break;
            default:
                Object I = eq3Var.G0.h0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof ub9) {
                        ub9 ub9Var = (ub9) view;
                        if (ub9Var.r0) {
                            eq3Var.q5(ub9Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = eq3Var.W0;
                    lp3 lp3Var = eq3Var.G0;
                    if (i2 != 10) {
                        eq3Var.K4(view, i, lp3Var.h0);
                        break;
                    } else {
                        bda bdaVar = lp3Var.e0;
                        eq3Var.L4(view, i, f, lp3Var.h0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    eq3Var.presentFragment(wx1.oa(im3.n(tL_sponsoredPeer.peer)));
                    lea leaVar = eq3Var.G0.h0;
                    leaVar.getClass();
                    TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
                    tLMethod_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(leaVar.w0).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void g(int i) {
        mo3 mo3Var = this.b.G1;
        if (mo3Var == null) {
            return;
        }
        if (i == 0) {
            mo3Var.U0(true);
        } else {
            mo3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override // fa5
    public final int i() {
        return this.b.getThemedColor(d7c.X5);
    }

    @Override // ea5
    public final void l(int i) {
        this.b.K3(i);
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 5:
                eq3Var.o4();
                break;
            case 6:
            case 7:
            default:
                eq3Var.getMessagesController().k2();
                eq3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        eq3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        eq3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    eq3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        eq3 eq3Var = this.b;
        eq3Var.w.j(ipdVar);
        x26 J0 = cn.J0(ipdVar, false);
        eq3Var.o4 = J0.b;
        eq3Var.p4 = J0.d;
        int i = ipdVar.a.f(8).d;
        if (eq3Var.q4 != i) {
            eq3Var.q4 = i;
            eq3Var.fragmentView.requestLayout();
        }
        eq3Var.J0.setPadding(0, eq3Var.o4, 0, 0);
        eq3Var.C5();
        for (UndoView undoView : eq3Var.C0) {
            if (undoView != null) {
                int i2 = eq3Var.p4 + eq3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        wo3 wo3Var = eq3Var.K3;
        if (wo3Var != null) {
            b3d.b(wo3Var, ipdVar);
        }
        return ipd.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
