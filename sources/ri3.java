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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri3 implements gb9, hb9, zi4, te, f35, lx7, g35, iia, va9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ ri3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        jl3 jl3Var = this.b;
        jl3Var.w.j(qbgVar);
        ut5 J0 = pm.J0(qbgVar, false);
        jl3Var.o4 = J0.b;
        jl3Var.p4 = J0.d;
        int i = qbgVar.a.f(8).d;
        if (jl3Var.q4 != i) {
            jl3Var.q4 = i;
            jl3Var.fragmentView.requestLayout();
        }
        jl3Var.J0.setPadding(0, jl3Var.o4, 0, 0);
        jl3Var.E5();
        for (UndoView undoView : jl3Var.C0) {
            if (undoView != null) {
                int i2 = jl3Var.p4 + jl3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ek3 ek3Var = jl3Var.K3;
        if (ek3Var != null) {
            fqf.b(ek3Var, qbgVar);
        }
        return qbg.b;
    }

    @Override // va9
    public final void b() {
        jl3 jl3Var = this.b;
        jl3Var.U = true;
        jl3Var.fragmentView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // gb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, int i, View view) {
        iqb iqbVar;
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                aff G = jl3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof iqb)) {
                    if (obj instanceof z77) {
                        z77 z77Var = (z77) obj;
                        Bundle bundle = new Bundle();
                        long E0 = z77.E0(z77Var.k);
                        fac facVar = z77Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", z77.E0(facVar));
                        } else {
                            bundle.putLong("chat_id", -z77.E0(facVar));
                        }
                        bundle.putInt("message_id", z77Var.j1());
                        wu1 wu1Var = new wu1(bundle);
                        jl3.J3(wu1Var, z77Var);
                        jl3Var.presentFragment(wu1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((iqb) obj).id);
                    wu1 wu1Var2 = new wu1(bundle2);
                    g1a g1aVar = jl3Var.G0.p0;
                    g1aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= g1aVar.H.size()) {
                            wu1Var2.jc = arrayList;
                            jl3Var.presentFragment(wu1Var2);
                            break;
                        } else {
                            aff G2 = g1aVar.G(i);
                            if (G2 != null) {
                                Object obj2 = G2.H;
                                if (obj2 instanceof iqb) {
                                    iqbVar = (iqb) obj2;
                                    if (iqbVar == null) {
                                        arrayList.add(iqbVar);
                                    }
                                }
                            }
                            iqbVar = null;
                            if (iqbVar == null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                jl3Var.U3(i);
                break;
            default:
                Object I = jl3Var.G0.h0.I(i);
                if (!(I instanceof ewc)) {
                    if (view instanceof f09) {
                        f09 f09Var = (f09) view;
                        if (f09Var.r0) {
                            jl3Var.r5(f09Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = jl3Var.W0;
                    sk3 sk3Var = jl3Var.G0;
                    if (i2 != 10) {
                        jl3Var.K4(view, i, sk3Var.h0);
                        break;
                    } else {
                        u98 u98Var = sk3Var.e0;
                        jl3Var.L4(view, i, f, sk3Var.h0);
                        break;
                    }
                } else {
                    ewc ewcVar = (ewc) I;
                    jl3Var.presentFragment(wu1.ra(nth.n(ewcVar.peer)));
                    e1a e1aVar = jl3Var.G0.h0;
                    e1aVar.getClass();
                    s7e s7eVar = new s7e();
                    s7eVar.random_id = ewcVar.random_id;
                    ConnectionsManager.getInstance(e1aVar.w0).sendRequest(s7eVar, null);
                    break;
                }
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    public final void g(int i) {
        uj3 uj3Var = this.b.G1;
        if (uj3Var == null) {
            return;
        }
        if (i == 0) {
            uj3Var.V0(true);
        } else {
            uj3Var.t2(true, false);
        }
    }

    @Override // g35
    public final int h() {
        return this.b.getThemedColor(ave.X5);
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.D5(z, arrayList, arrayList2, z2, true);
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 5:
                jl3Var.o4();
                break;
            case 6:
            case 7:
            default:
                jl3Var.getMessagesController().k2();
                jl3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        jl3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        jl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    jl3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }

    @Override // f35
    public final void r(int i) {
        this.b.K3(i);
    }

    @Override // gb9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
