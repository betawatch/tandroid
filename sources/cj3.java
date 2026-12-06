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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj3 implements rd9, sd9, wj4, td, p25, by7, q25, yla, fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ cj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // rd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                yfc G = xl3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof k97) {
                        k97 k97Var = (k97) obj;
                        Bundle bundle = new Bundle();
                        long B0 = k97.B0(k97Var.k);
                        TLRPC.Message message = k97Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", k97.B0(message));
                        } else {
                            bundle.putLong("chat_id", -k97.B0(message));
                        }
                        bundle.putInt("message_id", k97Var.f1());
                        gw1 gw1Var = new gw1(bundle);
                        xl3.B3(gw1Var, k97Var);
                        xl3Var.presentFragment(gw1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    gw1 gw1Var2 = new gw1(bundle2);
                    l4a l4aVar = xl3Var.D0.m0;
                    l4aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= l4aVar.E.size()) {
                            gw1Var2.Zb = arrayList;
                            xl3Var.presentFragment(gw1Var2);
                            break;
                        } else {
                            yfc G2 = l4aVar.G(i);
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
                xl3Var.M3(i);
                break;
            default:
                Object I = xl3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof c29) {
                        c29 c29Var = (c29) view;
                        if (c29Var.o0) {
                            xl3Var.i5(c29Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = xl3Var.T0;
                    el3 el3Var = xl3Var.D0;
                    if (i2 != 10) {
                        xl3Var.C4(view, i, el3Var.e0);
                        break;
                    } else {
                        j3a j3aVar = el3Var.b0;
                        xl3Var.D4(view, i, f, el3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    xl3Var.presentFragment(gw1.ga(ai3.n(tL_sponsoredPeer.peer)));
                    j4a j4aVar = xl3Var.D0.e0;
                    j4aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(j4aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override // fd9
    public final void e() {
        xl3 xl3Var = this.b;
        xl3Var.R = true;
        xl3Var.fragmentView.invalidate();
    }

    public final void g(int i) {
        fk3 fk3Var = this.b.D1;
        if (fk3Var == null) {
            return;
        }
        if (i == 0) {
            fk3Var.Q0(true);
        } else {
            fk3Var.l2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override // q25
    public final int i() {
        return this.b.getThemedColor(svb.d6);
    }

    @Override // p25
    public final void j(int i) {
        this.b.C3(i);
    }

    @Override // rd9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 5:
                xl3Var.g4();
                break;
            case 6:
            case 7:
            default:
                xl3Var.getMessagesController().g2();
                xl3Var.z3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        xl3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        xl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    xl3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        xl3 xl3Var = this.b;
        xl3Var.w.j(zadVar);
        uu5 I0 = ul.I0(zadVar, false);
        xl3Var.l4 = I0.b;
        xl3Var.m4 = I0.d;
        int i = zadVar.a.f(8).d;
        if (xl3Var.n4 != i) {
            xl3Var.n4 = i;
            xl3Var.fragmentView.requestLayout();
        }
        xl3Var.G0.setPadding(0, xl3Var.l4, 0, 0);
        xl3Var.u5();
        for (UndoView undoView : xl3Var.z0) {
            if (undoView != null) {
                int i2 = xl3Var.m4 + xl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        pk3 pk3Var = xl3Var.H3;
        if (pk3Var != null) {
            gpc.b(pk3Var, zadVar);
        }
        return zad.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
