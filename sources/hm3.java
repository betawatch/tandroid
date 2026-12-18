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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements qm9, rm9, fo4, wd, x85, i68, y85, bwa, em9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ hm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        bp3 bp3Var = this.b;
        bp3Var.w.j(codVar);
        u16 I0 = cm.I0(codVar, false);
        bp3Var.o4 = I0.b;
        bp3Var.p4 = I0.d;
        int i = codVar.a.f(8).d;
        if (bp3Var.q4 != i) {
            bp3Var.q4 = i;
            bp3Var.fragmentView.requestLayout();
        }
        bp3Var.J0.setPadding(0, bp3Var.o4, 0, 0);
        bp3Var.D5();
        for (UndoView undoView : bp3Var.C0) {
            if (undoView != null) {
                int i2 = bp3Var.p4 + bp3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var != null) {
            c2d.b(tn3Var, codVar);
        }
        return cod.b;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override // em9
    public final void e() {
        bp3 bp3Var = this.b;
        bp3Var.U = true;
        bp3Var.fragmentView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // qm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                zqc G = bp3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof ug7) {
                        ug7 ug7Var = (ug7) obj;
                        Bundle bundle = new Bundle();
                        long B0 = ug7.B0(ug7Var.k);
                        TLRPC.Message message = ug7Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", ug7.B0(message));
                        } else {
                            bundle.putLong("chat_id", -ug7.B0(message));
                        }
                        bundle.putInt("message_id", ug7Var.f1());
                        zw1 zw1Var = new zw1(bundle);
                        bp3.J3(zw1Var, ug7Var);
                        bp3Var.presentFragment(zw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    zw1 zw1Var2 = new zw1(bundle2);
                    yda ydaVar = bp3Var.G0.p0;
                    ydaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= ydaVar.H.size()) {
                            zw1Var2.gc = arrayList;
                            bp3Var.presentFragment(zw1Var2);
                            break;
                        } else {
                            zqc G2 = ydaVar.G(i);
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
                bp3Var.U3(i);
                break;
            default:
                Object I = bp3Var.G0.h0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof cb9) {
                        cb9 cb9Var = (cb9) view;
                        if (cb9Var.r0) {
                            bp3Var.q5(cb9Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = bp3Var.W0;
                    io3 io3Var = bp3Var.G0;
                    if (i2 != 10) {
                        bp3Var.K4(view, i, io3Var.h0);
                        break;
                    } else {
                        mca mcaVar = io3Var.e0;
                        bp3Var.L4(view, i, f, io3Var.h0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    bp3Var.presentFragment(zw1.ka(gl3.n(tL_sponsoredPeer.peer)));
                    wda wdaVar = bp3Var.G0.h0;
                    wdaVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(wdaVar.w0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void g(int i) {
        jn3 jn3Var = this.b.G1;
        if (jn3Var == null) {
            return;
        }
        if (i == 0) {
            jn3Var.T0(true);
        } else {
            jn3Var.o2(true, false);
        }
    }

    @Override // y85
    public final int h() {
        return this.b.getThemedColor(j6c.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.C5(z, arrayList, arrayList2, z2, true);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 5:
                bp3Var.o4();
                break;
            case 6:
            case 7:
            default:
                bp3Var.getMessagesController().g2();
                bp3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        bp3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bp3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    bp3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }

    @Override // x85
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }
}
