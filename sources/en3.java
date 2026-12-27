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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements en9, fn9, dp4, ve, z95, v68, aa5, jwa, tm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ en3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        yp3 yp3Var = this.b;
        yp3Var.w.j(h8fVar);
        r26 J0 = an.J0(h8fVar, false);
        yp3Var.o4 = J0.b;
        yp3Var.p4 = J0.d;
        int i = h8fVar.a.f(8).d;
        if (yp3Var.q4 != i) {
            yp3Var.q4 = i;
            yp3Var.fragmentView.requestLayout();
        }
        yp3Var.J0.setPadding(0, yp3Var.o4, 0, 0);
        yp3Var.C5();
        for (UndoView undoView : yp3Var.C0) {
            if (undoView != null) {
                int i2 = yp3Var.p4 + yp3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        qo3 qo3Var = yp3Var.K3;
        if (qo3Var != null) {
            dme.b(qo3Var, h8fVar);
        }
        return h8f.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // en9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        TLRPC.Chat chat;
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                zae G = yp3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof TLRPC.Chat)) {
                    if (obj instanceof hh7) {
                        hh7 hh7Var = (hh7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = hh7.E0(hh7Var.k);
                        TLRPC.Message message = hh7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", hh7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -hh7.E0(message));
                        }
                        bundle.putInt("message_id", hh7Var.i1());
                        qx1 qx1Var = new qx1(bundle);
                        yp3.J3(qx1Var, hh7Var);
                        yp3Var.presentFragment(qx1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((TLRPC.Chat) obj).id);
                    qx1 qx1Var2 = new qx1(bundle2);
                    gea geaVar = yp3Var.G0.p0;
                    geaVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= geaVar.H.size()) {
                            qx1Var2.jc = arrayList;
                            yp3Var.presentFragment(qx1Var2);
                            break;
                        } else {
                            zae G2 = geaVar.G(i);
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
                yp3Var.U3(i);
                break;
            default:
                Object I = yp3Var.G0.h0.I(i);
                if (!(I instanceof TLRPC.TL_sponsoredPeer)) {
                    if (view instanceof qb9) {
                        qb9 qb9Var = (qb9) view;
                        if (qb9Var.r0) {
                            yp3Var.q5(qb9Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = yp3Var.W0;
                    fp3 fp3Var = yp3Var.G0;
                    if (i2 != 10) {
                        yp3Var.K4(view, i, fp3Var.h0);
                        break;
                    } else {
                        uca ucaVar = fp3Var.e0;
                        yp3Var.L4(view, i, f, fp3Var.h0);
                        break;
                    }
                } else {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) I;
                    yp3Var.presentFragment(qx1.ra(cm3.n(tL_sponsoredPeer.peer)));
                    eea eeaVar = yp3Var.G0.h0;
                    eeaVar.getClass();
                    m2d m2dVar = new m2d();
                    m2dVar.random_id = tL_sponsoredPeer.random_id;
                    ConnectionsManager.getInstance(eeaVar.w0).sendRequest(m2dVar, null);
                    break;
                }
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        this.b.V3(i);
        return false;
    }

    @Override // tm9
    public final void f() {
        yp3 yp3Var = this.b;
        yp3Var.U = true;
        yp3Var.fragmentView.invalidate();
    }

    public final void g(int i) {
        go3 go3Var = this.b.G1;
        if (go3Var == null) {
            return;
        }
        if (i == 0) {
            go3Var.U0(true);
        } else {
            go3Var.s2(true, false);
        }
    }

    @Override // aa5
    public final int h() {
        return this.b.getThemedColor(fqd.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 5:
                yp3Var.o4();
                break;
            case 6:
            case 7:
            default:
                yp3Var.getMessagesController().k2();
                yp3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        yp3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        yp3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    yp3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
        }
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // z95
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override // en9
    public final boolean u(View view) {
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
