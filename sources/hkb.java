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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hkb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    public /* synthetic */ hkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        boolean z;
        u2c u2cVar;
        tkb tkbVar;
        byte b = this.a;
        int i = 0;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                po4 po4Var = xlbVar.s;
                float floatValue = ((Float) obj).floatValue();
                po4Var.o = floatValue;
                po4Var.n = po4.f(floatValue);
                po4Var.g();
                break;
            case 1:
                po4 po4Var2 = xlbVar.s;
                po4Var2.p = ((Float) obj).floatValue();
                po4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                gib gibVar = xlbVar.L1;
                if (gibVar != null) {
                    bm.z2(gibVar.g0);
                    xlbVar.L1.g0 = bitmap;
                    bkb bkbVar = xlbVar.r0;
                    if (bkbVar != null) {
                        bkbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                gib gibVar2 = (gib) obj;
                xlbVar.W(gibVar2, false);
                int i2 = xlbVar.c;
                cgb O1 = mj7.s1(i2).O1();
                uo6 uo6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                bgb bgbVar = new bgb(O1, gibVar2);
                boolean z2 = gibVar2.g;
                long j = bgbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) uo6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        uo6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(gibVar2.f), bgbVar);
                } else {
                    O1.c(j, bgbVar, O1.b, false);
                }
                O1.c(j, bgbVar, O1.c, true);
                if (j != glc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (si3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (si3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = mj7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                bgbVar.d();
                sv7.f(i3).k(sv7.A5, new Object[0]);
                if (gibVar2.c && !gibVar2.g) {
                    mj7.s1(i2).O1().w.b(gibVar2);
                }
                if (gibVar2.e1 != 0) {
                    ConnectionsManager.getInstance(gibVar2.a).cancelRequest(gibVar2.e1, true);
                    break;
                }
                break;
            case 4:
                r79 r79Var = (r79) obj;
                if (xlbVar.D0 != null) {
                    xlbVar.E0.setLink(r79Var == null ? null : r79Var.a);
                    llb llbVar = xlbVar.B0;
                    if (llbVar != null) {
                        llbVar.c.b(xlbVar.E0.E ? (r79) xlbVar.D0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                gib gibVar3 = xlbVar.L1;
                if (gibVar3 != null) {
                    gibVar3.I0 = num.intValue();
                    mj7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                s83 s83Var = xlbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(xlbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = xlbVar.r.getWidth();
                    layout.y = (int) (xlbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(R.raw.fire_on, 3, bm.Q2(ii6.G(intValue, "StoryPeriodPremium", new Object[0]), eyb.Rc, 0, new rkb(xlbVar, (byte) 1), s83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (u2cVar = xlbVar.a1) != null && u2cVar.Q) {
                    u2cVar.Q = false;
                    if (u2cVar.F && u2cVar.h == null) {
                        u2cVar.H = true;
                        o2c o2cVar = u2cVar.a;
                        if (o2cVar != null) {
                            o2cVar.Q(true);
                        }
                    }
                }
                xlbVar.Y0.x(2, bool.booleanValue());
                xlbVar.Z0.clearAnimation();
                dt8.t(xlbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    break;
                }
                break;
            case 8:
                xlbVar.j();
                xlbVar.k();
                xlbVar.g((Runnable) obj);
                break;
            case 9:
                mn2 mn2Var = (mn2) obj;
                llb llbVar2 = xlbVar.B0;
                xlbVar.A0 = mn2Var;
                llbVar2.o(mn2Var);
                xlbVar.J0.setSelected(mn2Var);
                clb clbVar = xlbVar.C0;
                if (clbVar != null) {
                    clbVar.recordHevc = !xlbVar.B0.i();
                }
                xlbVar.H0.setDrawable(new nn2(mn2Var, false));
                xlbVar.c0(xlbVar.I0, xlbVar.J0.e, true);
                xlbVar.P0.e(true, xlbVar.B0.i() ? xlbVar.B0.getFilledProgress() : 0.0f);
                iy4 iy4Var = xlbVar.N0;
                if (iy4Var != null) {
                    iy4Var.setMultipleOnClick(xlbVar.B0.i());
                    xlbVar.N0.setMaxCount(Math.min(10, mn2.b() - xlbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                xlbVar.P = true;
                xlbVar.p(true);
                bm.g3(new so0((zmc) obj, (byte) 13), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!xlbVar.Q1 && !xlbVar.R1) {
                    int intValue2 = num2.intValue();
                    xlbVar.P1 = intValue2;
                    xlbVar.p0.a(intValue2 == -1, true);
                    xlbVar.i0(xlbVar.P1 == 1 && !xlbVar.J0.e, true);
                    xlbVar.R0.a(num2.intValue());
                    we9 we9Var = xlbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    we9Var.o0 = -1.0f;
                    we9Var.p0 = z3;
                    we9Var.invalidate();
                    if (num2.intValue() == -1) {
                        clb clbVar2 = xlbVar.C0;
                        if (clbVar2 != null && clbVar2.isDual()) {
                            xlbVar.C0.toggleDual();
                        }
                        vm5 vm5Var = xlbVar.m1;
                        if (vm5Var != null) {
                            vm5Var.f(true);
                        }
                        vm5 vm5Var2 = xlbVar.n1;
                        if (vm5Var2 != null) {
                            vm5Var2.f(true);
                        }
                        vm5 vm5Var3 = xlbVar.X0;
                        if (vm5Var3 != null) {
                            vm5Var3.f(true);
                        }
                        xlbVar.B0.o(null);
                        xlbVar.B0.b();
                        xlbVar.J0.setSelected((mn2) null);
                        clb clbVar3 = xlbVar.C0;
                        if (clbVar3 != null) {
                            clbVar3.recordHevc = !xlbVar.B0.i();
                        }
                    }
                    xlbVar.J0.a(false, true);
                    xlbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                we9 we9Var2 = xlbVar.P0;
                we9Var2.o0 = f.floatValue();
                we9Var2.invalidate();
                xlbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                xlbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                xlbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                xlbVar.Q0.setAlpha(bm.A1(f.floatValue(), 0.0f, -1.0f));
                xlbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                xlbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                xlbVar.Q0.setTranslationY(bm.X1(bm.A1(f.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    xlbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (xlbVar.L1 != null) {
                    nlb nlbVar = xlbVar.d1;
                    if (!nlbVar.O1) {
                        nlbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                xlbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            xlbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        xlbVar.t();
                                        xlbVar.G();
                                        blb blbVar = xlbVar.w1;
                                        if (blbVar != null) {
                                            blbVar.L0(1);
                                            blbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    xlbVar.l0(0, false, true);
                                    blb blbVar2 = xlbVar.w1;
                                    if (blbVar2 != null) {
                                        blbVar2.L0(2);
                                        blbVar2.Q1 = true;
                                        blbVar2.f0(true);
                                        xlbVar.w1.n0 = true;
                                        break;
                                    }
                                }
                            } else {
                                xlbVar.l0(0, false, true);
                                blb blbVar3 = xlbVar.w1;
                                if (blbVar3 != null) {
                                    blbVar3.n0 = false;
                                    blbVar3.L0(0);
                                    blbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            xlbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = xlbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(xlbVar.h0 == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + xlbVar.d1.getEditTextHeight())));
                }
                tkb tkbVar2 = xlbVar.e1;
                if (tkbVar2 != null) {
                    int i6 = -(bm.M(24.0f) + xlbVar.d1.getEditTextHeight());
                    tkbVar2.setTranslationY(i6 - (xlbVar.a1 == null ? 0 : r1.getContentHeight() - bm.M(5.0f)));
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (xlbVar.d1.p0 && (tkbVar = xlbVar.e1) != null) {
                    tkbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                zjb zjbVar = (zjb) obj;
                gib gibVar4 = xlbVar.L1;
                if (gibVar4 != null) {
                    gibVar4.E0 = zjbVar;
                }
                ArrayList arrayList3 = xlbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((gib) obj2).E0 = zjbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                gib gibVar5 = xlbVar.L1;
                if (gibVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    gibVar5.v0 = inputPeer;
                    ArrayList arrayList4 = xlbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((gib) obj3).v0 = xlbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                gib gibVar6 = xlbVar.L1;
                if (gibVar6 != null) {
                    gibVar6.w0 = hashSet;
                    ArrayList arrayList5 = xlbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((gib) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                gib gibVar7 = xlbVar.L1;
                if (gibVar7 != null) {
                    Bitmap bitmap3 = gibVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xlbVar.L1.g0 = bitmap2;
                    bkb bkbVar2 = xlbVar.r0;
                    if (bkbVar2 != null) {
                        bkbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                xlbVar.z0 = (zjb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                hba hbaVar = xlbVar.p0;
                xlbVar.y0 = inputPeer2;
                hbaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                hba hbaVar2 = xlbVar.p0;
                xlbVar.y0 = inputPeer3;
                hbaVar2.set(inputPeer3);
                break;
        }
    }
}
