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
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh3 implements p79, q79, hh4, te, j15, vu7, k15, sda, e79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ oh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // p79
    public final boolean H(View view) {
        byte b = this.a;
        return false;
    }

    @Override // e79
    public final void b() {
        dk3 dk3Var = this.b;
        dk3Var.U = true;
        dk3Var.fragmentView.invalidate();
    }

    public final void e(int i) {
        qi3 qi3Var = this.b.G1;
        if (qi3Var == null) {
            return;
        }
        if (i == 0) {
            qi3Var.V0(true);
        } else {
            qi3Var.t2(true, false);
        }
    }

    @Override // q79
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // p79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        jlb jlbVar;
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                zef G = dk3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof jlb)) {
                    if (obj instanceof n57) {
                        n57 n57Var = (n57) obj;
                        Bundle bundle = new Bundle();
                        long E0 = n57.E0(n57Var.k);
                        a9c a9cVar = n57Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", n57.E0(a9cVar));
                        } else {
                            bundle.putLong("chat_id", -n57.E0(a9cVar));
                        }
                        bundle.putInt("message_id", n57Var.j1());
                        ku1 ku1Var = new ku1(bundle);
                        dk3.J3(ku1Var, n57Var);
                        dk3Var.presentFragment(ku1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((jlb) obj).id);
                    ku1 ku1Var2 = new ku1(bundle2);
                    ww9 ww9Var = dk3Var.G0.p0;
                    ww9Var.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= ww9Var.H.size()) {
                            ku1Var2.jc = arrayList;
                            dk3Var.presentFragment(ku1Var2);
                            break;
                        } else {
                            zef G2 = ww9Var.G(i);
                            if (G2 != null) {
                                Object obj2 = G2.H;
                                if (obj2 instanceof jlb) {
                                    jlbVar = (jlb) obj2;
                                    if (jlbVar == null) {
                                        arrayList.add(jlbVar);
                                    }
                                }
                            }
                            jlbVar = null;
                            if (jlbVar == null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                dk3Var.U3(i);
                break;
            default:
                Object I = dk3Var.G0.h0.I(i);
                if (!(I instanceof bwc)) {
                    if (view instanceof ww8) {
                        ww8 ww8Var = (ww8) view;
                        if (ww8Var.r0) {
                            dk3Var.r5(ww8Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = dk3Var.W0;
                    mj3 mj3Var = dk3Var.G0;
                    if (i2 != 10) {
                        dk3Var.K4(view, i, mj3Var.h0);
                        break;
                    } else {
                        b78 b78Var = mj3Var.e0;
                        dk3Var.L4(view, i, f, mj3Var.h0);
                        break;
                    }
                } else {
                    bwc bwcVar = (bwc) I;
                    dk3Var.presentFragment(ku1.ra(pth.n(bwcVar.peer)));
                    uw9 uw9Var = dk3Var.G0.h0;
                    uw9Var.getClass();
                    x7e x7eVar = new x7e();
                    x7eVar.random_id = bwcVar.random_id;
                    ConnectionsManager.getInstance(uw9Var.w0).sendRequest(x7eVar, null);
                    break;
                }
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.D5(z, arrayList, arrayList2, z2, true);
    }

    @Override // k15
    public final int j() {
        return this.b.getThemedColor(eve.X5);
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 5:
                dk3Var.o4();
                break;
            case 6:
            case 7:
            default:
                dk3Var.getMessagesController().k2();
                dk3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        dk3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        dk3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    dk3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        dk3 dk3Var = this.b;
        dk3Var.w.j(mbgVar);
        wr5 J0 = pm.J0(mbgVar, false);
        dk3Var.o4 = J0.b;
        dk3Var.p4 = J0.d;
        int i = mbgVar.a.f(8).d;
        if (dk3Var.q4 != i) {
            dk3Var.q4 = i;
            dk3Var.fragmentView.requestLayout();
        }
        dk3Var.J0.setPadding(0, dk3Var.o4, 0, 0);
        dk3Var.E5();
        for (UndoView undoView : dk3Var.C0) {
            if (undoView != null) {
                int i2 = dk3Var.p4 + dk3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        aj3 aj3Var = dk3Var.K3;
        if (aj3Var != null) {
            eqf.b(aj3Var, mbgVar);
        }
        return mbg.b;
    }

    @Override // j15
    public final void s(int i) {
        this.b.K3(i);
    }

    private final void a(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
