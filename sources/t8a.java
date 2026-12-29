// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t8a(noa noaVar, TLObject tLObject, Context context) {
        this.a = (byte) 14;
        this.b = noaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b;
        byte b2 = 13;
        byte b3 = 4;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((u8a) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 1:
                qba qbaVar = (qba) this.b;
                e eVar = (e) this.c;
                qbaVar.u(null, false, false);
                eVar.presentFragment(new StickersActivity(5, qbaVar.P0));
                gba gbaVar = qbaVar.Y1;
                if (gbaVar != null) {
                    gbaVar.run();
                    break;
                }
                break;
            case 2:
                uba ubaVar = (uba) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = ubaVar.W1;
                ubaVar.o2 = false;
                ubaVar.n2 = false;
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    mk7.w1(ubaVar.a).o4(ifdVar.users, false);
                    mk7.w1(ubaVar.a).h4(ifdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList2 = ifdVar.messages;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Message message2 = arrayList2.get(i);
                        i++;
                        arrayList.add(new dc7(ubaVar.a, message2, false, true));
                    }
                    if ((ifdVar instanceof mfd) && arrayList.size() < ifdVar.count) {
                        z = true;
                    }
                    ubaVar.m2 = z;
                    ubaVar.l2 = ifdVar.next_rate;
                } else {
                    ubaVar.m2 = false;
                    ubaVar.l2 = 0;
                }
                ubaVar.i2.O(true);
                break;
            case 3:
                uba ubaVar2 = (uba) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ubaVar2.D2 = false;
                ubaVar2.V1.addAll(arrayList3);
                ubaVar2.i2.O(true);
                break;
            case 4:
                jda jdaVar = (jda) this.b;
                String str = (String) this.c;
                jdaVar.f = null;
                wda wdaVar = jdaVar.h;
                wdaVar.U = false;
                wdaVar.S.c = str.toLowerCase();
                wdaVar.e();
                break;
            case 5:
                oha ohaVar = (oha) this.b;
                c2d c2dVar = (c2d) this.c;
                ohaVar.getMessagesController().b4(c2dVar.pts, c2dVar.date, c2dVar.pts_count);
                break;
            case 6:
                oha ohaVar2 = (oha) this.b;
                dc7 dc7Var = (dc7) this.c;
                if (dc7Var != null && (message = dc7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ohaVar2.getNotificationCenter().k(52, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
                        break;
                    }
                }
                break;
            case 7:
                dha dhaVar = (dha) this.b;
                String str2 = (String) this.c;
                fha fhaVar = dhaVar.b;
                HashSet hashSet = fhaVar.c;
                hashSet.remove(str2);
                oha ohaVar3 = fhaVar.q;
                ohaVar3.getNotificationCenter().k(ex7.x1, Long.valueOf(fhaVar.j));
                if (hashSet.isEmpty()) {
                    m6e m6eVar = new m6e();
                    m6eVar.peer = fhaVar.g;
                    m6eVar.import_id = fhaVar.k;
                    ohaVar3.getConnectionsManager().sendRequest(m6eVar, new eha(fhaVar, m6eVar));
                    break;
                }
                break;
            case 8:
                jha jhaVar = (jha) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = jhaVar.a;
                hashMap.remove(str3);
                jhaVar.o.getNotificationCenter().k(ex7.y1, jhaVar.e);
                if (hashMap.isEmpty()) {
                    jhaVar.b();
                    break;
                }
                break;
            case 9:
                wha whaVar = (wha) this.b;
                yv1 yv1Var = (yv1) this.c;
                if (yv1Var != null) {
                    yv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    whaVar.dismiss();
                    break;
                }
                break;
            case 10:
                ((WindowManager) this.c).removeView(((wha) this.b).C);
                break;
            case 11:
                ((fia) this.b).i((Bitmap) this.c);
                break;
            case 12:
                ula ulaVar = (ula) this.b;
                nm.g((String) this.c);
                v41.b0(ulaVar).k(false).j();
                break;
            case 13:
                ((ula) this.b).o0((wrb) this.c);
                break;
            case 14:
                noa noaVar = (noa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    noaVar.e2 = (t2c) tLObject2;
                    noaVar.R0();
                    if (noaVar.g2) {
                        noaVar.B0();
                    }
                }
                noaVar.f2 = false;
                break;
            case 15:
                lra lraVar = (lra) this.b;
                sn8 sn8Var = (sn8) this.c;
                lraVar.H = null;
                lraVar.I = null;
                sn8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new by8((Object) sn8Var, (byte) 25)).start();
                break;
            case 16:
                y6b y6bVar = (y6b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                y6bVar.e = !y6bVar.e;
                runnableArr[0].run();
                y6bVar.k(true);
                break;
            case 17:
                nsa nsaVar = (nsa) this.b;
                qfb qfbVar = (qfb) this.c;
                gqa gqaVar = nsaVar.P;
                if (gqaVar != null) {
                    int i2 = qfbVar.a;
                    gqaVar.b.f(i2, gqaVar.d.i(i2));
                    break;
                }
                break;
            case 18:
                v41.b0(((bra) this.b).f.k1).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131742147, ((bxb) this.c).title)).k(true);
                break;
            case 19:
                mra mraVar = (mra) this.b;
                String str4 = (String) this.c;
                if (!mraVar.w.i1[mraVar.r].a.isEmpty() && ((b = mraVar.r) == 1 || b == 4)) {
                    dc7 dc7Var2 = (dc7) h50.g(1, mraVar.w.i1[b].a);
                    int j1 = dc7Var2.j1();
                    long E0 = dc7.E0(dc7Var2.k);
                    nsa nsaVar2 = mraVar.w;
                    mraVar.F(j1, E0, nsaVar2.c1 == nsaVar2.k1.getUserConfig().e() ? dc7Var2.X1() : 0L, str4);
                } else if (mraVar.r == 3) {
                    nsa nsaVar3 = mraVar.w;
                    mraVar.F(0, nsaVar3.c1, nsaVar3.d, str4);
                }
                byte b4 = mraVar.r;
                if (b4 == 1 || b4 == 4) {
                    ArrayList arrayList4 = new ArrayList(mraVar.w.i1[mraVar.r].a);
                    mraVar.s++;
                    Utilities.g.b(new uka((Object) mraVar, (Object) str4, (Object) arrayList4, (byte) 7));
                    break;
                }
                break;
            case 20:
                mra mraVar2 = (mra) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                nsa nsaVar4 = mraVar2.w;
                boolean z2 = nsaVar4.M0;
                lra[] lraVarArr = nsaVar4.b0;
                if (z2) {
                    mraVar2.s--;
                    int b5 = mraVar2.b();
                    mraVar2.d = arrayList5;
                    int b6 = mraVar2.b();
                    if (mraVar2.s == 0 || b6 != 0) {
                        nsaVar4.E1(false);
                    }
                    for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                        lra lraVar2 = lraVarArr[i3];
                        if (lraVar2.y == mraVar2.r) {
                            if (mraVar2.s == 0 && b6 == 0) {
                                lraVar2.r.d.setText(fj6.M0(2131747703, "NoResult"));
                                lraVarArr[i3].r.f.setVisibility(8);
                                lraVarArr[i3].r.e(false, true);
                            } else if (b5 == 0) {
                                nsaVar4.j(lraVar2.h, 0, null);
                            }
                        }
                    }
                    mraVar2.f();
                    break;
                }
                break;
            case 21:
                ((yua) this.b).c(((v0d) this.c).state, "update");
                break;
            case 22:
                yua yuaVar = (yua) this.b;
                ubf ubfVar = (ubf) this.c;
                if (yuaVar.r()) {
                    yuaVar.V = true;
                    long d = yuaVar.d("recovery", true);
                    if (d == 0) {
                        yuaVar.l(2, ubfVar);
                        break;
                    } else {
                        yuaVar.K = d;
                        yuaVar.L = new wua(yuaVar, ubfVar, d, false);
                        break;
                    }
                } else {
                    nm.h3(new gp0(ubfVar, b2));
                    break;
                }
            case 23:
                ((yn9) this.b).a((String) this.c);
                break;
            case 24:
                ((ox1) this.b).a((Boolean) this.c);
                break;
            case 25:
                yua yuaVar2 = (yua) this.b;
                tua tuaVar = (tua) this.c;
                boolean z3 = tuaVar != null;
                if (!yuaVar2.H || z3) {
                    yuaVar2.H = true;
                    yuaVar2.getConnectionsManager().sendRequest(new cnd((byte) 10), new mk1((Object) yuaVar2, z3, (Object) tuaVar, (byte) 15), 2);
                    break;
                }
            case 26:
                ((dwa) ((ui2) this.b).c).d.d((hef) this.c);
                break;
            case 27:
                rya ryaVar = (rya) this.b;
                DictationAsr.F0(ryaVar.a, (String) this.c);
                ryaVar.f();
                break;
            case 28:
                sya syaVar = (sya) this.b;
                rya ryaVar2 = (rya) this.c;
                View view = ryaVar2.y0;
                View view2 = syaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    t25 t25Var = new t25(syaVar.getParentActivity(), view, syaVar.getResourceProvider(), new w6a(syaVar, b2));
                    t25Var.i(ex7.w3);
                    t25Var.n = nm.M(292.0f);
                    t25Var.O = 0;
                    t25Var.e0 = true;
                    int u0 = yle.u0(yle.A6, syaVar.getResourceProvider());
                    String M0 = DictationAsr.M0(ryaVar2.L, ryaVar2.a);
                    for (String str5 : ryaVar2.x0) {
                        t25Var.a(new k7(syaVar.getParentActivity(), nq3.S(str5), null, u0, str5.equals(M0)), 44, new t8a((Object) ryaVar2, (Object) str5, (byte) 27));
                    }
                    t25Var.setFocusableInTouchMode(true);
                    t25Var.setOnKeyListener(new dz1(t25Var, b3));
                    viewGroup.addView(t25Var, new FrameLayout.LayoutParams(-1, -1));
                    t25Var.requestFocus();
                    t25Var.g();
                    break;
                }
                break;
            default:
                e eVar2 = (e) this.b;
                new n0b(eVar2.getContext(), eVar2.getCurrentAccount(), eVar2.getResourceProvider(), (x0) this.c).show();
                break;
        }
    }

    public /* synthetic */ t8a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
