// default package

import android.graphics.Bitmap;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dub implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ dub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        boolean z;
        kdc kdcVar;
        oub oubVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                nt4 nt4Var = svbVar.s;
                float floatValue = ((Float) obj).floatValue();
                nt4Var.o = floatValue;
                nt4Var.n = nt4.f(floatValue);
                nt4Var.g();
                break;
            case 1:
                nt4 nt4Var2 = svbVar.s;
                nt4Var2.p = ((Float) obj).floatValue();
                nt4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null) {
                    cn.A2(bsbVar.g0);
                    svbVar.O1.g0 = bitmap;
                    wtb wtbVar = svbVar.u0;
                    if (wtbVar != null) {
                        wtbVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                bsb bsbVar2 = (bsb) obj;
                svbVar.W(bsbVar2, false);
                int i2 = svbVar.c;
                upb R1 = pq7.v1(i2).R1();
                mv6 mv6Var = R1.e;
                int i3 = R1.a;
                ArrayList arrayList = R1.h;
                ArrayList arrayList2 = R1.g;
                tpb tpbVar = new tpb(R1, bsbVar2);
                boolean z2 = bsbVar2.g;
                long j = tpbVar.N;
                if (z2) {
                    HashMap hashMap = (HashMap) mv6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        mv6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(bsbVar2.f), tpbVar);
                } else {
                    R1.c(j, tpbVar, R1.b, false);
                }
                R1.c(j, tpbVar, R1.c, true);
                if (j != hwc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (km3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
                            arrayList2.add(0, (TL_stories.PeerStories) arrayList2.remove(i4));
                            z = true;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                if (km3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
                                    arrayList.add(0, (TL_stories.PeerStories) arrayList.remove(i5));
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                        tL_peerStories.peer = pq7.v1(i3).B1(j);
                        R1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        R1.Q(j);
                    }
                }
                tpbVar.d();
                j38.f(i3).k(j38.E5, new Object[0]);
                if (bsbVar2.c && !bsbVar2.g) {
                    pq7.v1(i2).R1().w.b(bsbVar2);
                }
                if (bsbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(bsbVar2.a).cancelRequest(bsbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                gg9 gg9Var = (gg9) obj;
                if (svbVar.G0 != null) {
                    svbVar.H0.setLink(gg9Var == null ? null : gg9Var.a);
                    hvb hvbVar = svbVar.E0;
                    if (hvbVar != null) {
                        hvbVar.c.b(svbVar.H0.H ? (gg9) svbVar.G0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                bsb bsbVar3 = svbVar.O1;
                if (bsbVar3 != null) {
                    bsbVar3.I0 = num.intValue();
                    pq7.f1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                cb3 cb3Var = svbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o41 o41Var = new p41(svbVar.b, new f10(b2)).a;
                WindowManager.LayoutParams layout = o41Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = svbVar.r.getWidth();
                    layout.y = (int) (svbVar.r.getY() + cn.M(56.0f));
                    p41 p41Var = o41Var.a;
                    p41Var.getWindow().setAttributes(p41Var.b);
                }
                o41Var.setTouchable(true);
                new d61(o41Var, cb3Var).G(R.raw.fire_on, 3, cn.R2(xo6.G(intValue, "StoryPeriodPremium", new Object[0]), l8c.Rc, 0, new mub(svbVar, (byte) 2), cb3Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (kdcVar = svbVar.d1) != null && kdcVar.T) {
                    kdcVar.T = false;
                    if (kdcVar.I && kdcVar.h == null) {
                        kdcVar.K = true;
                        ddc ddcVar = kdcVar.a;
                        if (ddcVar != null) {
                            ddcVar.a0(true);
                        }
                    }
                }
                svbVar.b1.x(2, bool.booleanValue());
                svbVar.c1.clearAnimation();
                j19.t(svbVar.c1.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                w51 w51Var = w51.x;
                if (w51Var != null && w51Var.a == 2) {
                    w51Var.l();
                    break;
                }
                break;
            case 8:
                svbVar.j();
                svbVar.k();
                svbVar.g((Runnable) obj);
                break;
            case 9:
                rp2 rp2Var = (rp2) obj;
                hvb hvbVar2 = svbVar.E0;
                svbVar.D0 = rp2Var;
                hvbVar2.o(rp2Var);
                svbVar.M0.setSelected(rp2Var);
                yub yubVar = svbVar.F0;
                if (yubVar != null) {
                    yubVar.recordHevc = !svbVar.E0.i();
                }
                svbVar.K0.setDrawable(new sp2(rp2Var, false));
                svbVar.c0(svbVar.L0, svbVar.M0.e, true);
                svbVar.S0.e(true, svbVar.E0.i() ? svbVar.E0.getFilledProgress() : 0.0f);
                p35 p35Var = svbVar.Q0;
                if (p35Var != null) {
                    p35Var.setMultipleOnClick(svbVar.E0.i());
                    svbVar.Q0.setMaxCount(Math.min(10, rp2.b() - svbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                svbVar.S = true;
                svbVar.p(true);
                cn.h3(new iq0((kyc) obj, b2), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!svbVar.T1 && !svbVar.U1) {
                    int intValue2 = num2.intValue();
                    svbVar.S1 = intValue2;
                    svbVar.s0.a(intValue2 == -1, true);
                    svbVar.i0(svbVar.S1 == 1 && !svbVar.M0.e, true);
                    svbVar.U0.a(num2.intValue());
                    nn9 nn9Var = svbVar.S0;
                    boolean z3 = num2.intValue() == 1;
                    nn9Var.r0 = -1.0f;
                    nn9Var.s0 = z3;
                    nn9Var.invalidate();
                    if (num2.intValue() == -1) {
                        yub yubVar2 = svbVar.F0;
                        if (yubVar2 != null && yubVar2.isDual()) {
                            svbVar.F0.toggleDual();
                        }
                        ws5 ws5Var = svbVar.p1;
                        if (ws5Var != null) {
                            ws5Var.f(true);
                        }
                        ws5 ws5Var2 = svbVar.q1;
                        if (ws5Var2 != null) {
                            ws5Var2.f(true);
                        }
                        ws5 ws5Var3 = svbVar.a1;
                        if (ws5Var3 != null) {
                            ws5Var3.f(true);
                        }
                        svbVar.E0.o(null);
                        svbVar.E0.b();
                        svbVar.M0.setSelected((rp2) null);
                        yub yubVar3 = svbVar.F0;
                        if (yubVar3 != null) {
                            yubVar3.recordHevc = !svbVar.E0.i();
                        }
                    }
                    svbVar.M0.a(false, true);
                    svbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                nn9 nn9Var2 = svbVar.S0;
                nn9Var2.r0 = f.floatValue();
                nn9Var2.invalidate();
                svbVar.S0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                svbVar.S0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                svbVar.T0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                svbVar.T0.setAlpha(cn.B1(f.floatValue(), 0.0f, -1.0f));
                svbVar.T0.setScaleX(cn.V1(0.8f, 1.0f, cn.B1(f.floatValue(), 0.0f, -1.0f)));
                svbVar.T0.setScaleY(cn.V1(0.8f, 1.0f, cn.B1(f.floatValue(), 0.0f, -1.0f)));
                svbVar.T0.setTranslationY(cn.Y1(cn.B1(f.floatValue(), 0.0f, -1.0f), cn.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    svbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (svbVar.O1 != null) {
                    jvb jvbVar = svbVar.g1;
                    if (!jvbVar.R1) {
                        jvbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                svbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            svbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        svbVar.t();
                                        svbVar.G();
                                        xub xubVar = svbVar.z1;
                                        if (xubVar != null) {
                                            xubVar.L0(1);
                                            xubVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    svbVar.l0(0, false, true);
                                    xub xubVar2 = svbVar.z1;
                                    if (xubVar2 != null) {
                                        xubVar2.L0(2);
                                        xubVar2.V1 = true;
                                        xubVar2.f0(true);
                                        svbVar.z1.q0 = true;
                                        break;
                                    }
                                }
                            } else {
                                svbVar.l0(0, false, true);
                                xub xubVar3 = svbVar.z1;
                                if (xubVar3 != null) {
                                    xubVar3.q0 = false;
                                    xubVar3.L0(0);
                                    xubVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            svbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = svbVar.c1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(svbVar.k0 == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + svbVar.g1.getEditTextHeight())));
                }
                oub oubVar2 = svbVar.h1;
                if (oubVar2 != null) {
                    int i6 = -(cn.M(24.0f) + svbVar.g1.getEditTextHeight());
                    oubVar2.setTranslationY(i6 - (svbVar.d1 == null ? 0 : r1.getContentHeight() - cn.M(5.0f)));
                }
                w51 w51Var2 = w51.x;
                if (w51Var2 != null && w51Var2.a == 2) {
                    w51Var2.l();
                }
                if (svbVar.g1.s0 && (oubVar = svbVar.h1) != null) {
                    oubVar.d(false, true);
                    break;
                }
                break;
            case 15:
                utb utbVar = (utb) obj;
                bsb bsbVar4 = svbVar.O1;
                if (bsbVar4 != null) {
                    bsbVar4.E0 = utbVar;
                }
                ArrayList arrayList3 = svbVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((bsb) obj2).E0 = utbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                bsb bsbVar5 = svbVar.O1;
                if (bsbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    bsbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = svbVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((bsb) obj3).v0 = svbVar.O1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                bsb bsbVar6 = svbVar.O1;
                if (bsbVar6 != null) {
                    bsbVar6.w0 = hashSet;
                    ArrayList arrayList5 = svbVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((bsb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                bsb bsbVar7 = svbVar.O1;
                if (bsbVar7 != null) {
                    Bitmap bitmap3 = bsbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    svbVar.O1.g0 = bitmap2;
                    wtb wtbVar2 = svbVar.u0;
                    if (wtbVar2 != null) {
                        wtbVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                svbVar.C0 = (utb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                uka ukaVar = svbVar.s0;
                svbVar.B0 = inputPeer2;
                ukaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                uka ukaVar2 = svbVar.s0;
                svbVar.B0 = inputPeer3;
                ukaVar2.set(inputPeer3);
                break;
        }
    }
}
