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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk3 implements ze9, af9, ll4, re, y55, c08, z55, zma, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ hk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // oe9
    public final void c() {
        zm3 zm3Var = this.b;
        zm3Var.U = true;
        zm3Var.fragmentView.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[SYNTHETIC] */
    @Override // ze9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, int i, View view) {
        tub tubVar;
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                d3f G = zm3Var.G0.p0.G(i);
                Object obj = G != null ? G.H : null;
                if (!(obj instanceof tub)) {
                    if (obj instanceof xa7) {
                        xa7 xa7Var = (xa7) obj;
                        Bundle bundle = new Bundle();
                        long E0 = xa7.E0(xa7Var.k);
                        TLRPC.Message message = xa7Var.k;
                        if (E0 >= 0) {
                            bundle.putLong("user_id", xa7.E0(message));
                        } else {
                            bundle.putLong("chat_id", -xa7.E0(message));
                        }
                        bundle.putInt("message_id", xa7Var.j1());
                        yv1 yv1Var = new yv1(bundle);
                        zm3.J3(yv1Var, xa7Var);
                        zm3Var.presentFragment(yv1Var);
                        break;
                    }
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("chat_id", ((tub) obj).id);
                    yv1 yv1Var2 = new yv1(bundle2);
                    k5a k5aVar = zm3Var.G0.p0;
                    k5aVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        i++;
                        if (i >= k5aVar.H.size()) {
                            yv1Var2.jc = arrayList;
                            zm3Var.presentFragment(yv1Var2);
                            break;
                        } else {
                            d3f G2 = k5aVar.G(i);
                            if (G2 != null) {
                                Object obj2 = G2.H;
                                if (obj2 instanceof tub) {
                                    tubVar = (tub) obj2;
                                    if (tubVar == null) {
                                        arrayList.add(tubVar);
                                    }
                                }
                            }
                            tubVar = null;
                            if (tubVar == null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                zm3Var.U3(i);
                break;
            default:
                Object I = zm3Var.G0.h0.I(i);
                if (!(I instanceof dpc)) {
                    if (view instanceof t39) {
                        t39 t39Var = (t39) view;
                        if (t39Var.r0) {
                            zm3Var.q5(t39Var.getDialogId(), view);
                            break;
                        }
                    }
                    int i2 = zm3Var.W0;
                    hm3 hm3Var = zm3Var.G0;
                    if (i2 != 10) {
                        zm3Var.K4(view, i, hm3Var.h0);
                        break;
                    } else {
                        sc8 sc8Var = hm3Var.e0;
                        zm3Var.L4(view, i, f, hm3Var.h0);
                        break;
                    }
                } else {
                    dpc dpcVar = (dpc) I;
                    zm3Var.presentFragment(yv1.ra(fj3.n(dpcVar.peer)));
                    i5a i5aVar = zm3Var.G0.h0;
                    i5aVar.getClass();
                    wvd wvdVar = new wvd();
                    wvdVar.random_id = dpcVar.random_id;
                    ConnectionsManager.getInstance(i5aVar.w0).sendRequest(wvdVar, null);
                    break;
                }
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        this.b.V3(i);
        return false;
    }

    public final void g(int i) {
        jl3 jl3Var = this.b.G1;
        if (jl3Var == null) {
            return;
        }
        if (i == 0) {
            jl3Var.U0(true);
        } else {
            jl3Var.s2(true, false);
        }
    }

    public final void h(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.B5(z, arrayList, arrayList2, z2, true);
    }

    @Override // z55
    public final int k() {
        return this.b.getThemedColor(aje.X5);
    }

    @Override // y55
    public final void q(int i) {
        this.b.K3(i);
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        zm3 zm3Var = this.b;
        zm3Var.w.j(g0gVar);
        dx5 J0 = nm.J0(g0gVar, false);
        zm3Var.o4 = J0.b;
        zm3Var.p4 = J0.d;
        int i = g0gVar.a.f(8).d;
        if (zm3Var.q4 != i) {
            zm3Var.q4 = i;
            zm3Var.fragmentView.requestLayout();
        }
        zm3Var.J0.setPadding(0, zm3Var.o4, 0, 0);
        zm3Var.C5();
        for (UndoView undoView : zm3Var.C0) {
            if (undoView != null) {
                int i2 = zm3Var.p4 + zm3Var.r4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        tl3 tl3Var = zm3Var.K3;
        if (tl3Var != null) {
            fef.b(tl3Var, g0gVar);
        }
        return g0g.b;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 5:
                zm3Var.o4();
                break;
            case 6:
            case 7:
            default:
                zm3Var.getMessagesController().k2();
                zm3Var.H3(false);
                break;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        zm3Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        zm3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    zm3Var.getParentActivity().startActivity(intent3);
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }

    @Override // ze9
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
