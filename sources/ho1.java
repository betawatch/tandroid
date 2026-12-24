// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements we, vs7, t36, x36, gl9, a6d, ga5, u22, z71, a81, yo5, az2, ResultCallback, ko9, ey1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ ho1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // a6d
    public final void a(View view, RectF rectF) {
        yx1 yx1Var = this.b;
        yx1Var.m1.e0(rectF.top - yx1Var.q1.getBackgroundTranslationY(), rectF.left, 0.0f, yx1Var.q1.getBackgroundSizeY());
    }

    @Override // az2
    public final void b() {
        yx1 yx1Var = this.b;
        if (yx1Var.R3 != null || yx1Var.getParentActivity() == null) {
            return;
        }
        yx1Var.o6();
        yx1Var.R3.m(yx1Var.p6, yx1Var.f, 8);
    }

    @Override // gl9
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                yx1 yx1Var = this.b;
                if (yx1Var.getParentActivity() != null && yx1Var.getParentActivity() != null) {
                    ht1 ht1Var = new ht1(yx1Var, yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, arrayList);
                    boolean c8 = yx1Var.c8();
                    ht1Var.j0 = c8;
                    ht1Var.h = c8;
                    ht1Var.q0 = false;
                    yx1Var.S5(false);
                    yx1Var.showDialog(ht1Var);
                    break;
                }
                break;
            default:
                yx1 yx1Var2 = this.b;
                if (yx1Var2.getParentActivity() != null && yx1Var2.getParentActivity() != null) {
                    qs1 qs1Var = new qs1(yx1Var2, yx1Var2, yx1Var2.getParentActivity(), yx1Var2.Ma, arrayList);
                    boolean c82 = yx1Var2.c8();
                    qs1Var.j0 = c82;
                    qs1Var.h = c82;
                    qs1Var.q0 = false;
                    yx1Var2.S5(false);
                    yx1Var2.showDialog(qs1Var);
                    break;
                }
                break;
        }
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        yx1 yx1Var = this.b;
        boolean z = false;
        if (yx1Var.getParentActivity() != null) {
            cf7 adapter = yx1Var.b2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                cf7 adapter2 = yx1Var.b2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = yx1Var.b2.getAdapter().J(i - 1);
                if (J instanceof ze7) {
                    ze7 ze7Var = (ze7) J;
                    if (yx1Var.b2.getAdapter().N != null && itc.h) {
                        yx1Var.e0.setFieldText("");
                        lu1 lu1Var = yx1Var.e0;
                        String str = ze7Var.a;
                        TLRPC.Chat chat = yx1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        lu1Var.R1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (yx1Var.b2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.Ma, yx1Var.getParentActivity());
                        String M0 = xo6.M0(R.string.AppName, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131751985, null);
                        alertDialog$Builder.j(xo6.M0(2131752022, null), new ho1(yx1Var, (byte) 25));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        yx1Var.showDialog(efVar);
                        return true;
                    }
                    if (itc.h) {
                        yx1Var.e0.setFieldText("");
                        lu1 lu1Var2 = yx1Var.e0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = yx1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        lu1Var2.R1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // z71
    public final void e(int i) {
        yx1 yx1Var = this.b;
        byte b = 1;
        if (i == 1) {
            yx1Var.qa();
            return;
        }
        if (i == 2) {
            yx1Var.da();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            yx1Var.V4 = true;
            yx1Var.getMessagesController().y1(yx1Var.p6, yx1Var.c(), yx1Var.E1, true, new tp1(yx1Var, b2));
            return;
        }
        if (i == 4) {
            yx1Var.V4 = true;
            yx1Var.getMessagesController().y1(yx1Var.p6, yx1Var.c(), yx1Var.F1, false, new tp1(yx1Var, b));
            return;
        }
        if (i == 6) {
            yx1Var.D7(true);
            return;
        }
        if (i == 5) {
            yx1Var.D7(false);
        } else if (i == 0) {
            f71 f71Var = yx1Var.c2;
            if (f71Var != null) {
                f71Var.U0(0, null);
            }
            yx1Var.ta();
        }
    }

    @Override // u22
    public final void g(boolean z, boolean z2) {
        yx1 yx1Var = this.b;
        yx1Var.f1.j(yx1Var.Na.b(), z, z2);
    }

    @Override // yo5
    public final void h(int i, ArrayList arrayList) {
        yx1 yx1Var = this.b;
        yx1Var.getMessagesController().l(yx1Var.e, yx1Var, arrayList, i, null, null, null);
        yx1Var.getMessagesController().i2(yx1Var.p6, yx1Var.f, yx1Var.e);
        yx1Var.Nd(true);
        yx1Var.kd(true);
    }

    @Override // ga5
    public final void l(int i) {
        this.b.S7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        h64 h64Var = (h64) obj;
        yx1 yx1Var = this.b;
        wx1 wx1Var = yx1Var.Ma;
        wx1Var.s(h64Var, wx1Var.g, yx1Var.l6 != 0, null, false);
    }

    @Override // vs7
    public final void p(boolean z) {
        yx1 yx1Var = this.b;
        j38 notificationCenter = yx1Var.getNotificationCenter();
        int i = j38.s;
        notificationCenter.n(yx1Var, i);
        yx1Var.getNotificationCenter().k(i, new Object[0]);
        yx1Var.finishFragment();
        yx1Var.getNotificationCenter().k(j38.L2, Long.valueOf(yx1Var.p6), yx1Var.f, yx1Var.e, Boolean.valueOf(z));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                ji7 ji7Var = yx1Var.B5;
                if (ji7Var != null) {
                    ji7Var.d(null, yx1Var.p6);
                }
                yx1Var.K6();
                break;
            case 1:
                yx1Var.ya(1);
                break;
            case 2:
                yx1Var.getMessagesController().y5(null, yx1Var.f.id);
                break;
            case 4:
                yx1Var.finishFragment();
                break;
            case 5:
                qu1 qu1Var = yx1Var.I0;
                if (qu1Var != null) {
                    qu1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                yx1Var.finishFragment();
                break;
            case 11:
                yx1Var.getLocationController().k(yx1Var.p6);
                break;
            case 13:
                yx1Var.getClass();
                yx1Var.showDialog(new uv1(yx1Var, yx1Var.getParentActivity(), yx1Var));
                break;
            case 14:
                yx1Var.o6();
                UndoView undoView = yx1Var.R3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 15:
                ji7 ji7Var2 = yx1Var.B5;
                if (ji7Var2 != null && ji7Var2.d != null) {
                    yx1Var.ya(0);
                    break;
                }
                break;
            case 16:
                yx1Var.J7(true);
                break;
            case 24:
                fi7 fi7Var = (fi7) yx1Var.b5.get(Integer.valueOf(yx1Var.d5));
                if (fi7Var == null) {
                    fi7Var = (fi7) yx1Var.K6[0].get(yx1Var.d5);
                }
                yx1Var.Vc(fi7Var);
                break;
            default:
                cf7 adapter = yx1Var.b2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                hf7 hf7Var = adapter.Z;
                if (hf7Var != null) {
                    hf7Var.a(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // yo5
    public final void f(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
