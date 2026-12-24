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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn3 implements jo9, ko9, mp4, we, ga5, x78, ha5, sxa, yn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ mn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        gq3 gq3Var = this.b;
        gq3Var.w.j(rqdVar);
        b36 J0 = cn.J0(rqdVar, false);
        gq3Var.o4 = J0.b;
        gq3Var.p4 = J0.d;
        int i = rqdVar.a.f(8).d;
        if (gq3Var.q4 != i) {
            gq3Var.q4 = i;
            gq3Var.fragmentView.requestLayout();
        }
        gq3Var.J0.setPadding(0, gq3Var.o4, 0, 0);
        gq3Var.C5();
        for (UndoView undoView : gq3Var.C0) {
            if (undoView != null) {
                int i2 = gq3Var.p4 + gq3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null) {
            m4d.b(yo3Var, rqdVar);
        }
        return rqd.b;
    }

    @Override // jo9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override // yn9
    public final void e() {
        gq3 gq3Var = this.b;
        gq3Var.U = true;
        gq3Var.fragmentView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                htc G = gq3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof fi7) {
                        fi7 fi7Var = (fi7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = fi7.E0(fi7Var.k);
                        TLRPC.Message message = fi7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", fi7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -fi7.E0(message));
                        }
                        bundle.putInt("message_id", fi7Var.i1());
                        yx1 yx1Var = new yx1(bundle);
                        gq3.J3(yx1Var, fi7Var);
                        gq3Var.presentFragment(yx1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    yx1 yx1Var2 = new yx1(bundle2);
                    nfa nfaVar = gq3Var.G0.p0;
                    nfaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= nfaVar.H.size()) {
                            yx1Var2.ic = arrayList;
                            gq3Var.presentFragment(yx1Var2);
                            break;
                        } else {
                            htc G2 = nfaVar.G(i);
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
                gq3Var.U3(i);
                break;
            default:
                Object I = gq3Var.G0.h0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof tc9) {
                        tc9 tc9Var = (tc9) view;
                        if (tc9Var.r0) {
                            gq3Var.q5(tc9Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = gq3Var.W0;
                    np3 np3Var = gq3Var.G0;
                    if (i2 != 10) {
                        gq3Var.K4(view, i, np3Var.h0);
                        break;
                    } else {
                        bea beaVar = np3Var.e0;
                        gq3Var.L4(view, i, f, np3Var.h0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    gq3Var.presentFragment(yx1.na(km3.n(tL_sponsoredPeer.peer)));
                    lfa lfaVar = gq3Var.G0.h0;
                    lfaVar.getClass();
                    TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
                    tLMethod_messages_clickSponsoredMessage.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(lfaVar.w0).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
                    break;
                }
        }
    }

    public final void g(int i) {
        oo3 oo3Var = this.b.G1;
        if (oo3Var == null) {
            return;
        }
        if (i == 0) {
            oo3Var.U0(true);
        } else {
            oo3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override // ha5
    public final int i() {
        return this.b.getThemedColor(l8c.X5);
    }

    @Override // ga5
    public final void l(int i) {
        this.b.K3(i);
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 5:
                gq3Var.o4();
                break;
            case 6:
            case 7:
            default:
                gq3Var.getMessagesController().j2();
                gq3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        gq3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        gq3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    gq3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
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
