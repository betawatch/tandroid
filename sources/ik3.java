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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik3 implements rg9, sg9, ml4, re, z55, t18, a65, uoa, gg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ ik3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // gg9
    public final void c() {
        an3 an3Var = this.b;
        an3Var.U = true;
        an3Var.fragmentView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, int i, View view) {
        bxb bxbVar;
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                v6f G = an3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof bxb)) {
                    if (obj instanceof dc7) {
                        dc7 dc7Var = (dc7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = dc7.E0(dc7Var.k);
                        TLRPC.Message message = dc7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", dc7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -dc7.E0(message));
                        }
                        bundle.putInt("message_id", dc7Var.j1());
                        yv1 yv1Var = new yv1(bundle);
                        an3.J3(yv1Var, dc7Var);
                        an3Var.presentFragment(yv1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((bxb) obj).id);
                    yv1 yv1Var2 = new yv1(bundle2);
                    g7a g7aVar = an3Var.G0.p0;
                    g7aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= g7aVar.H.size()) {
                            yv1Var2.jc = arrayList;
                            an3Var.presentFragment(yv1Var2);
                            break;
                        } else {
                            v6f G2 = g7aVar.G(i);
                            if (G2 != null) {
                                Object obj2 = G2.H;
                                if (obj2 instanceof bxb) {
                                    bxbVar = (bxb) obj2;
                                    if (bxbVar == null) {
                                        arrayList.add(bxbVar);
                                    }
                                }
                            }
                            bxbVar = null;
                            if (bxbVar == null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                an3Var.U3(i);
                break;
            default:
                Object I = an3Var.G0.h0.I(i);
                if (!(I instanceof vrc)) {
                    if (view instanceof l59) {
                        l59 l59Var = (l59) view;
                        if (l59Var.r0) {
                            an3Var.q5(l59Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = an3Var.W0;
                    im3 im3Var = an3Var.G0;
                    if (i2 != 10) {
                        an3Var.K4(view, i, im3Var.h0);
                        break;
                    } else {
                        le8 le8Var = im3Var.e0;
                        an3Var.L4(view, i, f, im3Var.h0);
                        break;
                    }
                } else {
                    vrc vrcVar = (vrc) I;
                    an3Var.presentFragment(yv1.ra(gj3.n(vrcVar.peer)));
                    e7a e7aVar = an3Var.G0.h0;
                    e7aVar.getClass();
                    ryd rydVar = new ryd();
                    rydVar.random_id = vrcVar.random_id;
                    ConnectionsManager.getInstance(e7aVar.w0).sendRequest(rydVar, null);
                    break;
                }
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    public final void g(int i) {
        kl3 kl3Var = this.b.G1;
        if (kl3Var == null) {
            return;
        }
        if (i == 0) {
            kl3Var.U0(true);
        } else {
            kl3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override // a65
    public final int k() {
        return this.b.getThemedColor(yle.X5);
    }

    @Override // z55
    public final void l(int i) {
        this.b.K3(i);
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 5:
                an3Var.o4();
                break;
            case 6:
            case 7:
            default:
                an3Var.getMessagesController().k2();
                an3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        an3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        an3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    an3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        an3 an3Var = this.b;
        an3Var.w.j(b4gVar);
        ex5 J0 = nm.J0(b4gVar, false);
        an3Var.o4 = J0.b;
        an3Var.p4 = J0.d;
        int i = b4gVar.a.f(8).d;
        if (an3Var.q4 != i) {
            an3Var.q4 = i;
            an3Var.fragmentView.requestLayout();
        }
        an3Var.J0.setPadding(0, an3Var.o4, 0, 0);
        an3Var.C5();
        for (UndoView undoView : an3Var.C0) {
            if (undoView != null) {
                int i2 = an3Var.p4 + an3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ul3 ul3Var = an3Var.K3;
        if (ul3Var != null) {
            cif.b(ul3Var, b4gVar);
        }
        return b4g.b;
    }

    @Override // rg9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
