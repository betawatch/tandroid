// default package

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn1 implements wd, jr7, m26, q26, mj9, q3d, x85, x12, z61, a71, rn5, xx2, ResultCallback, rm9, fx1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ jn1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // q3d
    public final void a(View view, RectF rectF) {
        zw1 zw1Var = this.b;
        zw1Var.l1.f0(rectF.top - zw1Var.p1.getBackgroundTranslationY(), rectF.left, 0.0f, zw1Var.p1.getBackgroundSizeY());
    }

    @Override // xx2
    public final void b() {
        zw1 zw1Var = this.b;
        if (zw1Var.Q3 != null || zw1Var.getParentActivity() == null) {
            return;
        }
        zw1Var.o6();
        zw1Var.Q3.m(zw1Var.o6, zw1Var.f, 8);
    }

    @Override // mj9
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 9:
                zw1 zw1Var = this.b;
                if (zw1Var.getParentActivity() != null && zw1Var.getParentActivity() != null) {
                    js1 js1Var = new js1(zw1Var, zw1Var, zw1Var.getParentActivity(), zw1Var.Ka, arrayList);
                    boolean b8 = zw1Var.b8();
                    js1Var.j0 = b8;
                    js1Var.h = b8;
                    js1Var.q0 = false;
                    zw1Var.S5(false);
                    zw1Var.showDialog(js1Var);
                    break;
                }
                break;
            default:
                zw1 zw1Var2 = this.b;
                if (zw1Var2.getParentActivity() != null && zw1Var2.getParentActivity() != null) {
                    rr1 rr1Var = new rr1(zw1Var2, zw1Var2, zw1Var2.getParentActivity(), zw1Var2.Ka, arrayList);
                    boolean b82 = zw1Var2.b8();
                    rr1Var.j0 = b82;
                    rr1Var.h = b82;
                    rr1Var.q0 = false;
                    zw1Var2.S5(false);
                    zw1Var2.showDialog(rr1Var);
                    break;
                }
                break;
        }
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        zw1 zw1Var = this.b;
        boolean z = false;
        if (zw1Var.getParentActivity() != null) {
            pd7 adapter = zw1Var.a2.getAdapter();
            if ((adapter.M != null || adapter.N != null) && i != 0) {
                pd7 adapter2 = zw1Var.a2.getAdapter();
                if (adapter2.A0 != null && !adapter2.l0) {
                    return false;
                }
                Object J = zw1Var.a2.getAdapter().J(i - 1);
                if (J instanceof md7) {
                    md7 md7Var = (md7) J;
                    if (zw1Var.a2.getAdapter().N != null && arc.h) {
                        zw1Var.d0.setFieldText("");
                        ot1 ot1Var = zw1Var.d0;
                        String str = md7Var.a;
                        TLRPC.Chat chat = zw1Var.e;
                        if (chat != null && chat.megagroup) {
                            z = true;
                        }
                        ot1Var.N1(null, str, true, z);
                        return true;
                    }
                } else if (J instanceof String) {
                    if (zw1Var.a2.getAdapter().N == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.Ka, zw1Var.getParentActivity());
                        String M0 = on6.M0(R.string.AppName, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131752021, null);
                        alertDialog$Builder.j(on6.M0(2131752058, null), new jn1(zw1Var, (byte) 25));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        zw1Var.showDialog(eeVar);
                        return true;
                    }
                    if (arc.h) {
                        zw1Var.d0.setFieldText("");
                        ot1 ot1Var2 = zw1Var.d0;
                        String str2 = (String) J;
                        TLRPC.Chat chat2 = zw1Var.e;
                        if (chat2 != null && chat2.megagroup) {
                            z = true;
                        }
                        ot1Var2.N1(null, str2, true, z);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // z61
    public final void e(int i) {
        zw1 zw1Var = this.b;
        byte b = 1;
        if (i == 1) {
            zw1Var.na();
            return;
        }
        if (i == 2) {
            zw1Var.aa();
            return;
        }
        byte b2 = 0;
        if (i == 3) {
            zw1Var.U4 = true;
            zw1Var.getMessagesController().v1(zw1Var.o6, zw1Var.c(), zw1Var.D1, true, new vo1(zw1Var, b2));
            return;
        }
        if (i == 4) {
            zw1Var.U4 = true;
            zw1Var.getMessagesController().v1(zw1Var.o6, zw1Var.c(), zw1Var.E1, false, new vo1(zw1Var, b));
            return;
        }
        if (i == 6) {
            zw1Var.B7(true);
            return;
        }
        if (i == 5) {
            zw1Var.B7(false);
        } else if (i == 0) {
            f61 f61Var = zw1Var.b2;
            if (f61Var != null) {
                f61Var.U0(0, null);
            }
            zw1Var.qa();
        }
    }

    @Override // x12
    public final void g(boolean z, boolean z2) {
        zw1 zw1Var = this.b;
        zw1Var.e1.j(zw1Var.La.b(), z, z2);
    }

    @Override // rn5
    public final void h(int i, ArrayList arrayList) {
        zw1 zw1Var = this.b;
        zw1Var.getMessagesController().l(zw1Var.e, zw1Var, arrayList, i, null, null, null);
        zw1Var.getMessagesController().f2(zw1Var.o6, zw1Var.f, zw1Var.e);
        zw1Var.Hd(true);
        zw1Var.ed(true);
    }

    @Override // jr7
    public final void m(boolean z) {
        zw1 zw1Var = this.b;
        v18 notificationCenter = zw1Var.getNotificationCenter();
        int i = v18.s;
        notificationCenter.n(zw1Var, i);
        zw1Var.getNotificationCenter().k(i, new Object[0]);
        zw1Var.finishFragment();
        zw1Var.getNotificationCenter().k(v18.L2, Long.valueOf(zw1Var.o6), zw1Var.f, zw1Var.e, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        a54 a54Var = (a54) obj;
        zw1 zw1Var = this.b;
        xw1 xw1Var = zw1Var.Ka;
        xw1Var.r(a54Var, xw1Var.g, zw1Var.k6 != 0, null, false);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                yg7 yg7Var = zw1Var.A5;
                if (yg7Var != null) {
                    yg7Var.d(null, zw1Var.o6);
                }
                zw1Var.J6();
                break;
            case 1:
                zw1Var.va(1);
                break;
            case 2:
                zw1Var.getMessagesController().u5(null, zw1Var.f.id);
                break;
            case 4:
                zw1Var.finishFragment();
                break;
            case 5:
                tt1 tt1Var = zw1Var.H0;
                if (tt1Var != null) {
                    tt1Var.callOnClick();
                    break;
                }
                break;
            case 6:
                zw1Var.finishFragment();
                break;
            case 11:
                zw1Var.getLocationController().k(zw1Var.o6);
                break;
            case 13:
                zw1Var.getClass();
                zw1Var.showDialog(new wu1(zw1Var, zw1Var.getParentActivity(), zw1Var));
                break;
            case 14:
                zw1Var.o6();
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    undoView.j(75, 0L, null);
                    break;
                }
                break;
            case 15:
                yg7 yg7Var2 = zw1Var.A5;
                if (yg7Var2 != null && yg7Var2.d != null) {
                    zw1Var.va(0);
                    break;
                }
                break;
            case 16:
                zw1Var.H7(true);
                break;
            case 24:
                ug7 ug7Var = (ug7) zw1Var.a5.get(Integer.valueOf(zw1Var.c5));
                if (ug7Var == null) {
                    ug7Var = (ug7) zw1Var.J6[0].get(zw1Var.c5);
                }
                zw1Var.Pc(ug7Var);
                break;
            default:
                pd7 adapter = zw1Var.a2.getAdapter();
                adapter.x.c();
                adapter.M.clear();
                adapter.f();
                ud7 ud7Var = adapter.Z;
                if (ud7Var != null) {
                    ud7Var.a(false);
                    break;
                }
                break;
        }
    }

    @Override // x85
    public final void r(int i) {
        this.b.Q7(i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    @Override // rn5
    public final void f(TLRPC.User user) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
