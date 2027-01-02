// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql1 implements p92, te, yf7, ps5, ts5, t49, trf, j15, cz1, y51, z51, ResultCallback, ke5, ot2, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ ql1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // trf
    public final void a(View view, RectF rectF) {
        ku1 ku1Var = this.b;
        ku1Var.m1.d0(rectF.top - ku1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, ku1Var.q1.getBackgroundSizeY());
    }

    @Override // p92
    public final void b(dsb dsbVar) {
        this.b.D8(dsbVar);
    }

    @Override // ot2
    public final void c() {
        ku1 ku1Var = this.b;
        if (ku1Var.R3 != null || ku1Var.getParentActivity() == null) {
            return;
        }
        ku1Var.o6();
        ku1Var.R3.m(ku1Var.q6, ku1Var.f, 8);
    }

    @Override // t49
    public final void d(ArrayList arrayList) {
        switch (this.a) {
            case 10:
                ku1 ku1Var = this.b;
                if (ku1Var.getParentActivity() != null && ku1Var.getParentActivity() != null) {
                    bq1 bq1Var = new bq1(ku1Var, ku1Var, ku1Var.getParentActivity(), ku1Var.Na, arrayList, (byte) 2);
                    boolean g8 = ku1Var.g8();
                    bq1Var.j0 = g8;
                    bq1Var.h = g8;
                    bq1Var.q0 = false;
                    ku1Var.T5(false);
                    ku1Var.showDialog(bq1Var);
                    break;
                }
                break;
            default:
                ku1 ku1Var2 = this.b;
                if (ku1Var2.getParentActivity() != null && ku1Var2.getParentActivity() != null) {
                    bq1 bq1Var2 = new bq1(ku1Var2, ku1Var2, ku1Var2.getParentActivity(), ku1Var2.Na, arrayList, (byte) 0);
                    boolean g82 = ku1Var2.g8();
                    bq1Var2.j0 = g82;
                    bq1Var2.h = g82;
                    bq1Var2.q0 = false;
                    ku1Var2.T5(false);
                    ku1Var2.showDialog(bq1Var2);
                    break;
                }
                break;
        }
    }

    @Override // cz1
    public final void e(boolean z, boolean z2) {
        ku1 ku1Var = this.b;
        ku1Var.f1.j(ku1Var.Oa.f(), z, z2);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        ku1 ku1Var = this.b;
        boolean z = false;
        if (ku1Var.getParentActivity() != null) {
            u27 adapter = ku1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                u27 adapter2 = ku1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = ku1Var.b2.getAdapter().J(i - 1);
                if (J instanceof r27) {
                    r27 r27Var = (r27) J;
                    if (ku1Var.b2.getAdapter().N != null && aff.h) {
                        ku1Var.e0.setFieldText("");
                        pr1 pr1Var = ku1Var.e0;
                        String str = r27Var.a;
                        jlb jlbVar = ku1Var.e;
                        if (jlbVar != null && jlbVar.megagroup) {
                            z = true;
                        }
                        pr1Var.S1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (ku1Var.b2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var.Na, ku1Var.getParentActivity());
                        String M0 = md6.M0(R.string.AppName, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131751985, null);
                        alertDialog$Builder.j(md6.M0(2131752022, null), new ql1(ku1Var, (byte) 26));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        ku1Var.showDialog(bfVar);
                        return true;
                    }
                    if (aff.h) {
                        ku1Var.e0.setFieldText("");
                        pr1 pr1Var2 = ku1Var.e0;
                        String str2 = (String) J;
                        jlb jlbVar2 = ku1Var.e;
                        if (jlbVar2 != null && jlbVar2.megagroup) {
                            z = true;
                        }
                        pr1Var2.S1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // ke5
    public final void h(int i, ArrayList arrayList) {
        ku1 ku1Var = this.b;
        ku1Var.getMessagesController().l(ku1Var.e, ku1Var, arrayList, i, null, null, null);
        ku1Var.getMessagesController().j2(ku1Var.q6, ku1Var.f, ku1Var.e);
        ku1Var.Ud(true);
        ku1Var.rd(true);
    }

    @Override // y51
    public final void i(int i) {
        ku1 ku1Var = this.b;
        byte b = 1;
        if (i == 1) {
            ku1Var.ua();
            return;
        }
        if (i == 2) {
            ku1Var.ha();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            ku1Var.W4 = true;
            ku1Var.getMessagesController().z1(ku1Var.q6, ku1Var.b(), ku1Var.E1, true, new bn1(ku1Var, b2));
            return;
        }
        if (i == 4) {
            ku1Var.W4 = true;
            ku1Var.getMessagesController().z1(ku1Var.q6, ku1Var.b(), ku1Var.F1, false, new bn1(ku1Var, b));
            return;
        }
        if (i == 6) {
            ku1Var.G7(true);
            return;
        }
        if (i == 5) {
            ku1Var.G7(false);
        } else if (i == 0) {
            f51 f51Var = ku1Var.c2;
            if (f51Var != null) {
                f51Var.U0(0, null);
            }
            ku1Var.xa();
        }
    }

    @Override // yf7
    public final void o(boolean z) {
        ku1 ku1Var = this.b;
        jq7 notificationCenter = ku1Var.getNotificationCenter();
        int i = jq7.s;
        notificationCenter.n(ku1Var, i);
        ku1Var.getNotificationCenter().k(i, new Object[0]);
        ku1Var.finishFragment();
        ku1Var.getNotificationCenter().k(jq7.L2, Long.valueOf(ku1Var.q6), ku1Var.f, ku1Var.e, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        oz3 oz3Var = (oz3) obj;
        ku1 ku1Var = this.b;
        iu1 iu1Var = ku1Var.Na;
        iu1Var.s(oz3Var, iu1Var.g, ku1Var.m6 != 0, null, false);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 1:
                r57 r57Var = ku1Var.C5;
                if (r57Var != null) {
                    r57Var.d(null, ku1Var.q6);
                }
                ku1Var.L6();
                break;
            case 2:
                ku1Var.Ca(1);
                break;
            case 3:
                ku1Var.getMessagesController().y5(null, ku1Var.f.id);
                break;
            case 5:
                ku1Var.finishFragment();
                break;
            case 6:
                tr1 tr1Var = ku1Var.I0;
                if (tr1Var != null) {
                    tr1Var.callOnClick();
                    break;
                }
                break;
            case 7:
                ku1Var.finishFragment();
                break;
            case 12:
                ku1Var.getLocationController().k(ku1Var.q6);
                break;
            case 14:
                ku1Var.getClass();
                ku1Var.showDialog(new ts1(ku1Var, ku1Var.getParentActivity(), ku1Var, (byte) 0));
                break;
            case 15:
                ku1Var.o6();
                UndoView undoView = ku1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 17:
                r57 r57Var2 = ku1Var.C5;
                if (r57Var2 != null && r57Var2.d != null) {
                    ku1Var.Ca(0);
                    break;
                }
                break;
            case 18:
                ku1Var.M7(true);
                break;
            case 25:
                n57 n57Var = (n57) ku1Var.c5.get(Integer.valueOf(ku1Var.e5));
                if (n57Var == null) {
                    n57Var = (n57) ku1Var.L6[0].get(ku1Var.e5);
                }
                ku1Var.bd(n57Var);
                break;
            default:
                u27 adapter = ku1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                cu3 cu3Var = adapter.Z;
                if (cu3Var != null) {
                    cu3Var.B(false);
                    break;
                }
                break;
        }
    }

    @Override // j15
    public final void s(int i) {
        this.b.V7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // ke5
    public final void g(w8d w8dVar) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
    }
}
