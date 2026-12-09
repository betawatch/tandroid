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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj3 implements we9, xe9, ak4, vd, u35, gz7, v35, uma, ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ hj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // we9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                sgc G = bm3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof pa7) {
                        pa7 pa7Var = (pa7) obj;
                        Bundle bundle = new Bundle();
                        long B0 = pa7.B0(pa7Var.k);
                        TLRPC.Message message = pa7Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", pa7.B0(message));
                        } else {
                            bundle.putLong("chat_id", -pa7.B0(message));
                        }
                        bundle.putInt("message_id", pa7Var.f1());
                        kw1 kw1Var = new kw1(bundle);
                        bm3.B3(kw1Var, pa7Var);
                        bm3Var.presentFragment(kw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    kw1 kw1Var2 = new kw1(bundle2);
                    f5a f5aVar = bm3Var.D0.m0;
                    f5aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= f5aVar.E.size()) {
                            kw1Var2.Zb = arrayList;
                            bm3Var.presentFragment(kw1Var2);
                            break;
                        } else {
                            sgc G2 = f5aVar.G(i);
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
                bm3Var.M3(i);
                break;
            default:
                Object I = bm3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof m39) {
                        m39 m39Var = (m39) view;
                        if (m39Var.o0) {
                            bm3Var.i5(m39Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = bm3Var.T0;
                    il3 il3Var = bm3Var.D0;
                    if (i2 != 10) {
                        bm3Var.C4(view, i, il3Var.e0);
                        break;
                    } else {
                        t3a t3aVar = il3Var.b0;
                        bm3Var.D4(view, i, f, il3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    bm3Var.presentFragment(kw1.ga(gi3.n(tL_sponsoredPeer.peer)));
                    d5a d5aVar = bm3Var.D0.e0;
                    d5aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(d5aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override // ke9
    public final void e() {
        bm3 bm3Var = this.b;
        bm3Var.R = true;
        bm3Var.fragmentView.invalidate();
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        bm3 bm3Var = this.b;
        bm3Var.w.j(sbdVar);
        yv5 I0 = bm.I0(sbdVar, false);
        bm3Var.l4 = I0.b;
        bm3Var.m4 = I0.d;
        int i = sbdVar.a.f(8).d;
        if (bm3Var.n4 != i) {
            bm3Var.n4 = i;
            bm3Var.fragmentView.requestLayout();
        }
        bm3Var.G0.setPadding(0, bm3Var.l4, 0, 0);
        bm3Var.u5();
        for (UndoView undoView : bm3Var.z0) {
            if (undoView != null) {
                int i2 = bm3Var.m4 + bm3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null) {
            aqc.b(tk3Var, sbdVar);
        }
        return sbd.b;
    }

    @Override // v35
    public final int g() {
        return this.b.getThemedColor(nwb.d6);
    }

    public final void h(int i) {
        jk3 jk3Var = this.b.D1;
        if (jk3Var == null) {
            return;
        }
        if (i == 0) {
            jk3Var.Q0(true);
        } else {
            jk3Var.l2(true, false);
        }
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 5:
                bm3Var.g4();
                break;
            case 6:
            case 7:
            default:
                bm3Var.getMessagesController().g2();
                bm3Var.z3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        bm3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bm3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    bm3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }

    @Override // u35
    public final void p(int i) {
        this.b.C3(i);
    }

    @Override // we9
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
