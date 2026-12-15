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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ekb implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ ekb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        boolean z;
        s2c s2cVar;
        qkb qkbVar;
        byte b = this.a;
        int i = 0;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                oo4 oo4Var = ulbVar.s;
                float floatValue = ((Float) obj).floatValue();
                oo4Var.o = floatValue;
                oo4Var.n = oo4.f(floatValue);
                oo4Var.g();
                break;
            case 1:
                oo4 oo4Var2 = ulbVar.s;
                oo4Var2.p = ((Float) obj).floatValue();
                oo4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                dib dibVar = ulbVar.L1;
                if (dibVar != null) {
                    bm.z2(dibVar.g0);
                    ulbVar.L1.g0 = bitmap;
                    yjb yjbVar = ulbVar.r0;
                    if (yjbVar != null) {
                        yjbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                dib dibVar2 = (dib) obj;
                ulbVar.W(dibVar2, false);
                int i2 = ulbVar.c;
                bgb O1 = lj7.s1(i2).O1();
                to6 to6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                agb agbVar = new agb(O1, dibVar2);
                boolean z2 = dibVar2.g;
                long j = agbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) to6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        to6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(dibVar2.f), agbVar);
                } else {
                    O1.c(j, agbVar, O1.b, false);
                }
                O1.c(j, agbVar, O1.c, true);
                if (j != dlc.h(i3).n) {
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
                        tL_peerStories.peer = lj7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                agbVar.d();
                rv7.f(i3).k(rv7.A5, new Object[0]);
                if (dibVar2.c && !dibVar2.g) {
                    lj7.s1(i2).O1().w.b(dibVar2);
                }
                if (dibVar2.e1 != 0) {
                    ConnectionsManager.getInstance(dibVar2.a).cancelRequest(dibVar2.e1, true);
                    break;
                }
                break;
            case 4:
                q79 q79Var = (q79) obj;
                if (ulbVar.D0 != null) {
                    ulbVar.E0.setLink(q79Var == null ? null : q79Var.a);
                    ilb ilbVar = ulbVar.B0;
                    if (ilbVar != null) {
                        ilbVar.c.b(ulbVar.E0.E ? (q79) ulbVar.D0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                dib dibVar3 = ulbVar.L1;
                if (dibVar3 != null) {
                    dibVar3.I0 = num.intValue();
                    lj7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                s83 s83Var = ulbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(ulbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = ulbVar.r.getWidth();
                    layout.y = (int) (ulbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(R.raw.fire_on, 3, bm.Q2(hi6.G(intValue, "StoryPeriodPremium", new Object[0]), cyb.Rc, 0, new okb(ulbVar, (byte) 1), s83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (s2cVar = ulbVar.a1) != null && s2cVar.Q) {
                    s2cVar.Q = false;
                    if (s2cVar.F && s2cVar.h == null) {
                        s2cVar.H = true;
                        m2c m2cVar = s2cVar.a;
                        if (m2cVar != null) {
                            m2cVar.Q(true);
                        }
                    }
                }
                ulbVar.Y0.x(2, bool.booleanValue());
                ulbVar.Z0.clearAnimation();
                ct8.t(ulbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    break;
                }
                break;
            case 8:
                ulbVar.j();
                ulbVar.k();
                ulbVar.g((Runnable) obj);
                break;
            case 9:
                mn2 mn2Var = (mn2) obj;
                ilb ilbVar2 = ulbVar.B0;
                ulbVar.A0 = mn2Var;
                ilbVar2.o(mn2Var);
                ulbVar.J0.setSelected(mn2Var);
                zkb zkbVar = ulbVar.C0;
                if (zkbVar != null) {
                    zkbVar.recordHevc = !ulbVar.B0.i();
                }
                ulbVar.H0.setDrawable(new nn2(mn2Var, false));
                ulbVar.c0(ulbVar.I0, ulbVar.J0.e, true);
                ulbVar.P0.e(true, ulbVar.B0.i() ? ulbVar.B0.getFilledProgress() : 0.0f);
                hy4 hy4Var = ulbVar.N0;
                if (hy4Var != null) {
                    hy4Var.setMultipleOnClick(ulbVar.B0.i());
                    ulbVar.N0.setMaxCount(Math.min(10, mn2.b() - ulbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                ulbVar.P = true;
                ulbVar.p(true);
                bm.g3(new so0((xmc) obj, (byte) 13), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!ulbVar.Q1 && !ulbVar.R1) {
                    int intValue2 = num2.intValue();
                    ulbVar.P1 = intValue2;
                    ulbVar.p0.a(intValue2 == -1, true);
                    ulbVar.i0(ulbVar.P1 == 1 && !ulbVar.J0.e, true);
                    ulbVar.R0.a(num2.intValue());
                    ve9 ve9Var = ulbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    ve9Var.o0 = -1.0f;
                    ve9Var.p0 = z3;
                    ve9Var.invalidate();
                    if (num2.intValue() == -1) {
                        zkb zkbVar2 = ulbVar.C0;
                        if (zkbVar2 != null && zkbVar2.isDual()) {
                            ulbVar.C0.toggleDual();
                        }
                        um5 um5Var = ulbVar.m1;
                        if (um5Var != null) {
                            um5Var.f(true);
                        }
                        um5 um5Var2 = ulbVar.n1;
                        if (um5Var2 != null) {
                            um5Var2.f(true);
                        }
                        um5 um5Var3 = ulbVar.X0;
                        if (um5Var3 != null) {
                            um5Var3.f(true);
                        }
                        ulbVar.B0.o(null);
                        ulbVar.B0.b();
                        ulbVar.J0.setSelected((mn2) null);
                        zkb zkbVar3 = ulbVar.C0;
                        if (zkbVar3 != null) {
                            zkbVar3.recordHevc = !ulbVar.B0.i();
                        }
                    }
                    ulbVar.J0.a(false, true);
                    ulbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                ve9 ve9Var2 = ulbVar.P0;
                ve9Var2.o0 = f.floatValue();
                ve9Var2.invalidate();
                ulbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                ulbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                ulbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                ulbVar.Q0.setAlpha(bm.A1(f.floatValue(), 0.0f, -1.0f));
                ulbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                ulbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                ulbVar.Q0.setTranslationY(bm.X1(bm.A1(f.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    ulbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (ulbVar.L1 != null) {
                    klb klbVar = ulbVar.d1;
                    if (!klbVar.O1) {
                        klbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                ulbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            ulbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        ulbVar.t();
                                        ulbVar.G();
                                        ykb ykbVar = ulbVar.w1;
                                        if (ykbVar != null) {
                                            ykbVar.L0(1);
                                            ykbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    ulbVar.l0(0, false, true);
                                    ykb ykbVar2 = ulbVar.w1;
                                    if (ykbVar2 != null) {
                                        ykbVar2.L0(2);
                                        ykbVar2.Q1 = true;
                                        ykbVar2.f0(true);
                                        ulbVar.w1.n0 = true;
                                        break;
                                    }
                                }
                            } else {
                                ulbVar.l0(0, false, true);
                                ykb ykbVar3 = ulbVar.w1;
                                if (ykbVar3 != null) {
                                    ykbVar3.n0 = false;
                                    ykbVar3.L0(0);
                                    ykbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            ulbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = ulbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ulbVar.h0 == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + ulbVar.d1.getEditTextHeight())));
                }
                qkb qkbVar2 = ulbVar.e1;
                if (qkbVar2 != null) {
                    int i6 = -(bm.M(24.0f) + ulbVar.d1.getEditTextHeight());
                    qkbVar2.setTranslationY(i6 - (ulbVar.a1 == null ? 0 : r1.getContentHeight() - bm.M(5.0f)));
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (ulbVar.d1.p0 && (qkbVar = ulbVar.e1) != null) {
                    qkbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                wjb wjbVar = (wjb) obj;
                dib dibVar4 = ulbVar.L1;
                if (dibVar4 != null) {
                    dibVar4.E0 = wjbVar;
                }
                ArrayList arrayList3 = ulbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((dib) obj2).E0 = wjbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                dib dibVar5 = ulbVar.L1;
                if (dibVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    dibVar5.v0 = inputPeer;
                    ArrayList arrayList4 = ulbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((dib) obj3).v0 = ulbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                dib dibVar6 = ulbVar.L1;
                if (dibVar6 != null) {
                    dibVar6.w0 = hashSet;
                    ArrayList arrayList5 = ulbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((dib) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                dib dibVar7 = ulbVar.L1;
                if (dibVar7 != null) {
                    Bitmap bitmap3 = dibVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ulbVar.L1.g0 = bitmap2;
                    yjb yjbVar2 = ulbVar.r0;
                    if (yjbVar2 != null) {
                        yjbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                ulbVar.z0 = (wjb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                gba gbaVar = ulbVar.p0;
                ulbVar.y0 = inputPeer2;
                gbaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                gba gbaVar2 = ulbVar.p0;
                ulbVar.y0 = inputPeer3;
                gbaVar2.set(inputPeer3);
                break;
        }
    }
}
