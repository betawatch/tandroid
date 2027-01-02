// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v extends lda {
    public final /* synthetic */ byte T2;
    public final /* synthetic */ Object U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(bta btaVar, Context context, String str, String str2, ave aveVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, aveVar);
        this.T2 = (byte) 12;
        this.U2 = btaVar;
        this.U1 = true;
    }

    @Override // lda, ny0
    public final void C() {
        byte b = this.T2;
        Object obj = this.U2;
        switch (b) {
            case 7:
                super.C();
                ((f98) obj).D2 = null;
                break;
            case 13:
                super.C();
                e eVar = ((i2b) obj).E1;
                if (eVar instanceof ku1) {
                    pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                    if (((ku1) eVar).e0.getVisibility() == 0) {
                        eVar.getFragmentView().requestLayout();
                        break;
                    }
                }
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // lda
    public final void H0(xj6 xj6Var, int i, xvb xvbVar, boolean z) {
        String a0;
        String a02;
        boolean z2;
        String a03;
        byte b = this.T2;
        Object obj = this.U2;
        switch (b) {
            case 0:
                FrameLayout frameLayout = ((a1) obj).C2;
                if (z) {
                    d41 d41Var = new d41(frameLayout, this.K0);
                    if (xj6Var.m() == 1) {
                        long j = xj6Var.j(0);
                        if (j == yhf.h(this.a).n) {
                            w31 G = d41Var.G(R.raw.saved_messages, 5000, pm.X2(md6.a0(null, null, 2131754964, new Object[0])));
                            G.s = false;
                            G.j();
                        } else {
                            int i2 = this.a;
                            if (j < 0) {
                                w31 G2 = d41Var.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131754968, xvbVar != null ? xvbVar.title : rd7.w1(i2).O0(Long.valueOf(-j)).title)));
                                G2.s = false;
                                G2.j();
                            } else {
                                w31 G3 = d41Var.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131754968, rd7.w1(i2).b2(Long.valueOf(j)).first_name)));
                                G3.s = false;
                                G3.j();
                            }
                        }
                    } else {
                        w31 Q = d41Var.Q(R.raw.forward, 36, pm.X2(md6.G(xj6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(xj6Var.m()))));
                        Q.s = false;
                        Q.j();
                    }
                    try {
                        frameLayout.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 1:
                if (z) {
                    if (xj6Var == null || xj6Var.m() != 1) {
                        a0 = md6.a0(null, null, 2131748829, md6.G(xj6Var == null ? 1 : xj6Var.m(), "Chats", new Object[0]));
                    } else {
                        long j2 = ((krb) xj6Var.n(0)).id;
                        a0 = (j2 == 0 || j2 == yhf.h(this.a).e()) ? md6.M0(2131748827, null) : md6.a0(null, null, 2131748826, rd7.w1(this.a).E1(j2, true));
                    }
                    w31 Q2 = new d41(((ny0) obj).H, this.K0).Q(R.raw.forward, 36, pm.X2(a0));
                    Q2.s = false;
                    Q2.j();
                    break;
                }
                break;
            case 2:
                if (z) {
                    pm.i3(new mu2(this, xj6Var, i), 250L);
                    break;
                }
                break;
            case 3:
                pm.i3(new ce7((Object) this, (Object) xj6Var, i, (byte) 23), 100L);
                break;
            case 4:
                if (z) {
                    vb5 vb5Var = (vb5) obj;
                    if (xj6Var.m() != 1) {
                        vb5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(xj6Var.m()), null, null);
                        break;
                    } else {
                        vb5Var.Y0().m(((krb) xj6Var.n(0)).id, Integer.valueOf(i), 41);
                        break;
                    }
                }
                break;
            case 5:
                if (z) {
                    if (xj6Var == null || xj6Var.m() != 1) {
                        a02 = md6.a0(null, null, 2131748829, md6.G(i, "Chats", new Object[0]));
                    } else {
                        long j3 = ((krb) xj6Var.n(0)).id;
                        a02 = (j3 == 0 || j3 == yhf.h(this.a).e()) ? md6.M0(2131748827, null) : md6.a0(null, null, 2131748826, rd7.w1(this.a).E1(j3, true));
                    }
                    ((s66) obj).f(pm.X2(a02));
                    break;
                }
                break;
            case 6:
                ul6 ul6Var = ((tl6) obj).O;
                if (z) {
                    if (xj6Var == null || xj6Var.m() != 1) {
                        z2 = true;
                        a03 = md6.a0(null, null, 2131748829, md6.G(i, "Chats", new Object[0]));
                    } else {
                        long j4 = ((krb) xj6Var.n(0)).id;
                        a03 = (j4 == 0 || j4 == ul6Var.getUserConfig().e()) ? md6.M0(2131748827, null) : md6.a0(null, null, 2131748826, ul6Var.getMessagesController().E1(j4, true));
                        z2 = true;
                    }
                    w31 Q3 = d41.b0(ul6Var).Q(R.raw.forward, 36, pm.X2(a03));
                    Q3.s = false;
                    Q3.k(z2);
                    break;
                }
                break;
            case 7:
                f98 f98Var = (f98) obj;
                if (z) {
                    d41 d41Var2 = new d41(f98Var.G0, this.K0);
                    if (xj6Var.m() == 1) {
                        long j5 = xj6Var.j(0);
                        if (j5 == yhf.h(this.a).n) {
                            w31 G4 = d41Var2.G(R.raw.saved_messages, 5000, pm.X2(md6.a0(null, null, 2131743824, new Object[0])));
                            G4.s = false;
                            G4.j();
                        } else {
                            int i3 = this.a;
                            if (j5 < 0) {
                                w31 G5 = d41Var2.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131743837, xvbVar != null ? xvbVar.title : rd7.w1(i3).O0(Long.valueOf(-j5)).title)));
                                G5.s = false;
                                G5.j();
                            } else {
                                w31 G6 = d41Var2.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131743837, rd7.w1(i3).b2(Long.valueOf(j5)).first_name)));
                                G6.s = false;
                                G6.j();
                            }
                        }
                    } else {
                        w31 Q4 = d41Var2.Q(R.raw.forward, 36, pm.X2(md6.G(xj6Var.m(), "StorySharedToManyChats", Integer.valueOf(xj6Var.m()))));
                        Q4.s = false;
                        Q4.j();
                    }
                    try {
                        f98Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
            case 8:
                if (z) {
                    pm.i3(new xo8(this, xj6Var, i, (byte) 18), 250L);
                    break;
                }
                break;
            case 9:
                if (z) {
                    pm.i3(new xo8(this, xj6Var, i, (byte) 19), 250L);
                    break;
                }
                break;
            case 10:
                if (z) {
                    int m = xj6Var.m();
                    UndoView undoView = ((vq9) obj).M;
                    if (m != 1) {
                        undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(xj6Var.m()), null, null);
                        break;
                    } else {
                        undoView.m(((krb) xj6Var.n(0)).id, Integer.valueOf(i), 41);
                        break;
                    }
                }
                break;
            case 11:
                pm.i3(new ft8(obj, (Object) xj6Var, i, (byte) 11), 100L);
                break;
            case 12:
                if (z) {
                    d41 j6 = j();
                    if (xj6Var.m() == 1) {
                        long j7 = xj6Var.j(0);
                        if (j7 == yhf.h(this.a).n) {
                            w31 G7 = j6.G(R.raw.saved_messages, 5000, pm.X2(md6.a0(null, null, 2131748522, new Object[0])));
                            G7.s = false;
                            G7.u = true;
                            G7.j();
                        } else {
                            int i4 = this.a;
                            if (j7 < 0) {
                                w31 G8 = j6.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131748526, xvbVar != null ? xvbVar.title : rd7.w1(i4).O0(Long.valueOf(-j7)).title)));
                                G8.s = false;
                                G8.u = true;
                                G8.j();
                            } else {
                                w31 G9 = j6.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131748526, rd7.w1(i4).b2(Long.valueOf(j7)).first_name)));
                                G9.s = false;
                                G9.u = true;
                                G9.j();
                            }
                        }
                    } else {
                        w31 Q5 = j6.Q(R.raw.forward, 36, pm.X2(md6.G(xj6Var.m(), "LinkSharedToManyChats", Integer.valueOf(xj6Var.m()))));
                        Q5.s = false;
                        Q5.u = true;
                        Q5.j();
                    }
                    try {
                        this.c.performHapticFeedback(3);
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 13:
                if (z) {
                    pm.i3(new ft8((Object) this, (Object) xj6Var, i, (byte) 21), 100L);
                    break;
                }
                break;
            default:
                if (z) {
                    int m2 = xj6Var.m();
                    oxe oxeVar = (oxe) ((yk8) obj).b;
                    if (m2 != 1) {
                        oxeVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(xj6Var.m()), null, null);
                        break;
                    } else {
                        oxeVar.q0.m(((krb) xj6Var.n(0)).id, Integer.valueOf(i), 61);
                        break;
                    }
                }
                break;
        }
    }

    @Override // lda
    public final void I0(View view) {
        byte b = this.T2;
        Object obj = this.U2;
        switch (b) {
            case 7:
                ((f98) obj).V0();
                break;
            case 12:
                bta btaVar = (bta) obj;
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    y8b b2 = view instanceof oda ? a9b.b((oda) view) : null;
                    ArrayList arrayList = new ArrayList();
                    n57 n57Var = btaVar.E2;
                    byte b3 = 1;
                    if (n57Var != null) {
                        arrayList.add(n57Var);
                    } else if (btaVar.r1() instanceof kxc) {
                        long e = yhf.h(btaVar.a).e();
                        kxc kxcVar = (kxc) btaVar.r1();
                        ogc ogcVar = new ogc();
                        ogcVar.peer_id = rd7.w1(btaVar.a).C1(e);
                        ogcVar.from_id = rd7.w1(btaVar.a).C1(e);
                        ogcVar.date = ConnectionsManager.getInstance(btaVar.a).getCurrentTime();
                        gcc gccVar = new gcc();
                        gccVar.gift = kxcVar;
                        gccVar.upgrade = true;
                        ogcVar.action = gccVar;
                        n57 n57Var2 = new n57(btaVar.a, ogcVar, false, false);
                        n57Var2.b6();
                        arrayList.add(n57Var2);
                    }
                    e9b D = e9b.D(launchActivity, btaVar.a);
                    D.V = new st1(btaVar, D, view, b3);
                    D.U(b2, s5b.x(arrayList));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(KeyEvent.Callback callback, Context context, String str, String str2, ave aveVar, byte b) {
        super(context, null, str, false, str2, false, aveVar);
        this.T2 = b;
        this.U2 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(Object obj, Activity activity, String str, byte b) {
        super(activity, null, str, false, null, false, null);
        this.T2 = b;
        this.U2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(Object obj, Activity activity, String str, String str2, byte b) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = b;
        this.U2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(Context context, String str, String str2, ave aveVar, Object obj, byte b) {
        super(context, null, str, false, str2, false, aveVar);
        this.T2 = b;
        this.U2 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(vq9 vq9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = (byte) 10;
        this.U2 = vq9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f98 f98Var, Context context, String str, String str2, boolean z, rv0 rv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, rv0Var);
        this.T2 = (byte) 7;
        this.U2 = f98Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(vb5 vb5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = (byte) 4;
        this.U2 = vb5Var;
    }
}
