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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ddb implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ ddb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        boolean z;
        mvb mvbVar;
        odb odbVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                vl4 vl4Var = sebVar.s;
                float floatValue = ((Float) obj).floatValue();
                vl4Var.o = floatValue;
                vl4Var.n = vl4.f(floatValue);
                vl4Var.g();
                break;
            case 1:
                vl4 vl4Var2 = sebVar.s;
                vl4Var2.p = ((Float) obj).floatValue();
                vl4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                zab zabVar = sebVar.L1;
                if (zabVar != null) {
                    hm.w2(zabVar.g0);
                    sebVar.L1.g0 = bitmap;
                    wcb wcbVar = sebVar.r0;
                    if (wcbVar != null) {
                        wcbVar.P0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                zab zabVar2 = (zab) obj;
                sebVar.W(zabVar2, false);
                int i2 = sebVar.c;
                z8b P1 = ye7.t1(i2).P1();
                zj6 zj6Var = P1.e;
                int i3 = P1.a;
                ArrayList arrayList = P1.h;
                ArrayList arrayList2 = P1.g;
                y8b y8bVar = new y8b(P1, zabVar2);
                boolean z2 = zabVar2.g;
                long j = y8bVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) zj6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        zj6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(zabVar2.f), y8bVar);
                } else {
                    P1.c(j, y8bVar, P1.b, false);
                }
                P1.c(j, y8bVar, P1.c, true);
                if (j != aec.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (fh3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (fh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = ye7.t1(i3).z1(j);
                        P1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        P1.Q(j);
                    }
                }
                y8bVar.d();
                op7.f(i3).k(op7.y5, new Object[0]);
                if (zabVar2.c && !zabVar2.g) {
                    ye7.t1(i2).P1().w.b(zabVar2);
                }
                if (zabVar2.e1 != 0) {
                    ConnectionsManager.getInstance(zabVar2.a).cancelRequest(zabVar2.e1, true);
                    break;
                }
                break;
            case 4:
                b19 b19Var = (b19) obj;
                if (sebVar.D0 != null) {
                    sebVar.E0.setLink(b19Var == null ? null : b19Var.a);
                    geb gebVar = sebVar.B0;
                    if (gebVar != null) {
                        gebVar.c.b(sebVar.E0.E ? (b19) sebVar.D0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                zab zabVar3 = sebVar.L1;
                if (zabVar3 != null) {
                    zabVar3.I0 = num.intValue();
                    ye7.f1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                f73 f73Var = sebVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                n21 n21Var = new o21(sebVar.b, new oz(b2)).a;
                WindowManager.LayoutParams layout = n21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = sebVar.r.getWidth();
                    layout.y = (int) (sebVar.r.getY() + hm.L(56.0f));
                    o21 o21Var = n21Var.a;
                    o21Var.getWindow().setAttributes(o21Var.b);
                }
                n21Var.setTouchable(true);
                new d41(n21Var, f73Var).G(R.raw.fire_on, 3, hm.N2(nd6.G(intValue, "StoryPeriodPremium", new Object[0]), brb.Xc, 0, new mdb(sebVar, (byte) 2), f73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (mvbVar = sebVar.a1) != null && mvbVar.Q) {
                    mvbVar.Q = false;
                    if (mvbVar.F && mvbVar.h == null) {
                        mvbVar.H = true;
                        gvb gvbVar = mvbVar.a;
                        if (gvbVar != null) {
                            gvbVar.e1(true);
                        }
                    }
                }
                sebVar.Y0.x(2, bool.booleanValue());
                sebVar.Z0.clearAnimation();
                um8.s(sebVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                v31 v31Var = v31.x;
                if (v31Var != null && v31Var.a == 2) {
                    v31Var.l();
                    break;
                }
                break;
            case 8:
                sebVar.j();
                sebVar.k();
                sebVar.g((Runnable) obj);
                break;
            case 9:
                hm2 hm2Var = (hm2) obj;
                geb gebVar2 = sebVar.B0;
                sebVar.A0 = hm2Var;
                gebVar2.o(hm2Var);
                sebVar.J0.setSelected(hm2Var);
                xdb xdbVar = sebVar.C0;
                if (xdbVar != null) {
                    xdbVar.recordHevc = !sebVar.B0.i();
                }
                sebVar.H0.setDrawable(new im2(hm2Var, false));
                sebVar.c0(sebVar.I0, sebVar.J0.e, true);
                sebVar.P0.e(true, sebVar.B0.i() ? sebVar.B0.getFilledProgress() : 0.0f);
                jv4 jv4Var = sebVar.N0;
                if (jv4Var != null) {
                    jv4Var.setMultipleOnClick(sebVar.B0.i());
                    sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                sebVar.P = true;
                sebVar.p(true);
                hm.d3(new jo0((rfc) obj, b2), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!sebVar.Q1 && !sebVar.R1) {
                    int intValue2 = num2.intValue();
                    sebVar.P1 = intValue2;
                    sebVar.p0.a(intValue2 == -1, true);
                    sebVar.i0(sebVar.P1 == 1 && !sebVar.J0.e, true);
                    sebVar.R0.a(num2.intValue());
                    k89 k89Var = sebVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    k89Var.o0 = -1.0f;
                    k89Var.p0 = z3;
                    k89Var.invalidate();
                    if (num2.intValue() == -1) {
                        xdb xdbVar2 = sebVar.C0;
                        if (xdbVar2 != null && xdbVar2.isDual()) {
                            sebVar.C0.toggleDual();
                        }
                        ei5 ei5Var = sebVar.m1;
                        if (ei5Var != null) {
                            ei5Var.f(true);
                        }
                        ei5 ei5Var2 = sebVar.n1;
                        if (ei5Var2 != null) {
                            ei5Var2.f(true);
                        }
                        ei5 ei5Var3 = sebVar.X0;
                        if (ei5Var3 != null) {
                            ei5Var3.f(true);
                        }
                        sebVar.B0.o(null);
                        sebVar.B0.b();
                        sebVar.J0.setSelected((hm2) null);
                        xdb xdbVar3 = sebVar.C0;
                        if (xdbVar3 != null) {
                            xdbVar3.recordHevc = !sebVar.B0.i();
                        }
                    }
                    sebVar.J0.a(false, true);
                    sebVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                k89 k89Var2 = sebVar.P0;
                k89Var2.o0 = f.floatValue();
                k89Var2.invalidate();
                sebVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                sebVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                sebVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                sebVar.Q0.setAlpha(hm.x1(f.floatValue(), 0.0f, -1.0f));
                sebVar.Q0.setScaleX(hm.R1(0.8f, 1.0f, hm.x1(f.floatValue(), 0.0f, -1.0f)));
                sebVar.Q0.setScaleY(hm.R1(0.8f, 1.0f, hm.x1(f.floatValue(), 0.0f, -1.0f)));
                sebVar.Q0.setTranslationY(hm.U1(hm.x1(f.floatValue(), 0.0f, -1.0f), hm.L(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    sebVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (sebVar.L1 != null) {
                    ieb iebVar = sebVar.d1;
                    if (!iebVar.O1) {
                        iebVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                sebVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            sebVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        sebVar.t();
                                        sebVar.G();
                                        wdb wdbVar = sebVar.w1;
                                        if (wdbVar != null) {
                                            wdbVar.Q0(1);
                                            wdbVar.z0();
                                            break;
                                        }
                                    }
                                } else {
                                    sebVar.l0(0, false, true);
                                    wdb wdbVar2 = sebVar.w1;
                                    if (wdbVar2 != null) {
                                        wdbVar2.Q0(2);
                                        wdbVar2.f2 = true;
                                        wdbVar2.l0(true);
                                        sebVar.w1.C0 = true;
                                        break;
                                    }
                                }
                            } else {
                                sebVar.l0(0, false, true);
                                wdb wdbVar3 = sebVar.w1;
                                if (wdbVar3 != null) {
                                    wdbVar3.C0 = false;
                                    wdbVar3.Q0(0);
                                    wdbVar3.C0(null, true);
                                    break;
                                }
                            }
                        } else {
                            sebVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = sebVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(sebVar.h0 == 2 ? hm.L(68.0f) : hm.L(64.0f) + (-(hm.L(12.0f) + sebVar.d1.getEditTextHeight())));
                }
                odb odbVar2 = sebVar.e1;
                if (odbVar2 != null) {
                    int i6 = -(hm.L(24.0f) + sebVar.d1.getEditTextHeight());
                    odbVar2.setTranslationY(i6 - (sebVar.a1 == null ? 0 : r1.getContentHeight() - hm.L(5.0f)));
                }
                v31 v31Var2 = v31.x;
                if (v31Var2 != null && v31Var2.a == 2) {
                    v31Var2.l();
                }
                if (sebVar.d1.p0 && (odbVar = sebVar.e1) != null) {
                    odbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                ucb ucbVar = (ucb) obj;
                zab zabVar4 = sebVar.L1;
                if (zabVar4 != null) {
                    zabVar4.E0 = ucbVar;
                }
                ArrayList arrayList3 = sebVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((zab) obj2).E0 = ucbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                zab zabVar5 = sebVar.L1;
                if (zabVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    zabVar5.v0 = inputPeer;
                    ArrayList arrayList4 = sebVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((zab) obj3).v0 = sebVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                zab zabVar6 = sebVar.L1;
                if (zabVar6 != null) {
                    zabVar6.w0 = hashSet;
                    ArrayList arrayList5 = sebVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((zab) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                zab zabVar7 = sebVar.L1;
                if (zabVar7 != null) {
                    Bitmap bitmap3 = zabVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    sebVar.L1.g0 = bitmap2;
                    wcb wcbVar2 = sebVar.r0;
                    if (wcbVar2 != null) {
                        wcbVar2.P0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                sebVar.z0 = (ucb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a5a a5aVar = sebVar.p0;
                sebVar.y0 = inputPeer2;
                a5aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a5a a5aVar2 = sebVar.p0;
                sebVar.y0 = inputPeer3;
                a5aVar2.set(inputPeer3);
                break;
        }
    }
}
