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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi3 implements j99, k99, uh4, fe, k05, st7, l05, lha, w89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ gi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        bl3 bl3Var = this.b;
        bl3Var.w.j(t5dVar);
        gs5 H0 = hm.H0(t5dVar, false);
        bl3Var.l4 = H0.b;
        bl3Var.m4 = H0.d;
        int i = t5dVar.a.f(8).d;
        if (bl3Var.n4 != i) {
            bl3Var.n4 = i;
            bl3Var.fragmentView.requestLayout();
        }
        bl3Var.G0.setPadding(0, bl3Var.l4, 0, 0);
        bl3Var.u5();
        for (UndoView undoView : bl3Var.z0) {
            if (undoView != null) {
                int i2 = bl3Var.m4 + bl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null) {
            lkc.b(sj3Var, t5dVar);
        }
        return t5d.b;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        this.b.N3(i);
        return false;
    }

    public final void e(int i) {
        ij3 ij3Var = this.b.D1;
        if (ij3Var == null) {
            return;
        }
        if (i == 0) {
            ij3Var.R0(true);
        } else {
            ij3Var.p2(true, false);
        }
    }

    @Override // w89
    public final void f() {
        bl3 bl3Var = this.b;
        bl3Var.R = true;
        bl3Var.fragmentView.invalidate();
    }

    public final void g(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // j99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                ebc G = bl3Var.D0.m0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof s67) {
                        s67 s67Var = (s67) obj;
                        Bundle bundle = new Bundle();
                        long B0 = s67.B0(s67Var.k);
                        TLRPC.Message message = s67Var.k;
                        if (B0 >= 0) {
                            bundle.putLong("user_id", s67.B0(message));
                        } else {
                            bundle.putLong("chat_id", -s67.B0(message));
                        }
                        bundle.putInt("message_id", s67Var.e1());
                        zv1 zv1Var = new zv1(bundle);
                        bl3.C3(zv1Var, s67Var);
                        bl3Var.presentFragment(zv1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    zv1 zv1Var2 = new zv1(bundle2);
                    c0a c0aVar = bl3Var.D0.m0;
                    c0aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= c0aVar.E.size()) {
                            zv1Var2.Rb = arrayList;
                            bl3Var.presentFragment(zv1Var2);
                            break;
                        } else {
                            ebc G2 = c0aVar.G(i);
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
                bl3Var.M3(i);
                break;
            default:
                Object I = bl3Var.D0.e0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof rx8) {
                        rx8 rx8Var = (rx8) view;
                        if (rx8Var.p0) {
                            bl3Var.i5(rx8Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = bl3Var.T0;
                    hk3 hk3Var = bl3Var.D0;
                    if (i2 != 10) {
                        bl3Var.C4(view, i, hk3Var.e0);
                        break;
                    } else {
                        az9 az9Var = hk3Var.b0;
                        bl3Var.D4(view, i, f, hk3Var.e0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    bl3Var.presentFragment(zv1.ha(fh3.n(tL_sponsoredPeer.peer)));
                    a0a a0aVar = bl3Var.D0.e0;
                    a0aVar.getClass();
                    TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                    tL_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(a0aVar.t0).sendRequest(tL_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    @Override // l05
    public final int i() {
        return this.b.getThemedColor(brb.d6);
    }

    @Override // k05
    public final void p(int i) {
        this.b.D3(i);
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // j99
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 5:
                bl3Var.g4();
                break;
            case 6:
            case 7:
            default:
                bl3Var.getMessagesController().h2();
                bl3Var.A3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        bl3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        bl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    bl3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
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
