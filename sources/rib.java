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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rib implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ rib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        boolean z;
        y0c y0cVar;
        cjb cjbVar;
        byte b = this.a;
        int i = 0;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                zn4 zn4Var = gkbVar.s;
                float floatValue = ((Float) obj).floatValue();
                zn4Var.o = floatValue;
                zn4Var.n = zn4.f(floatValue);
                zn4Var.g();
                break;
            case 1:
                zn4 zn4Var2 = gkbVar.s;
                zn4Var2.p = ((Float) obj).floatValue();
                zn4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null) {
                    bm.z2(pgbVar.g0);
                    gkbVar.L1.g0 = bitmap;
                    kib kibVar = gkbVar.r0;
                    if (kibVar != null) {
                        kibVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                pgb pgbVar2 = (pgb) obj;
                gkbVar.W(pgbVar2, false);
                int i2 = gkbVar.c;
                reb O1 = xi7.s1(i2).O1();
                wn6 wn6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                qeb qebVar = new qeb(O1, pgbVar2);
                boolean z2 = pgbVar2.g;
                long j = qebVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) wn6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        wn6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(pgbVar2.f), qebVar);
                } else {
                    O1.c(j, qebVar, O1.b, false);
                }
                O1.c(j, qebVar, O1.c, true);
                if (j != njc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (gi3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (gi3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = xi7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                qebVar.d();
                dv7.f(i3).k(dv7.A5, new Object[0]);
                if (pgbVar2.c && !pgbVar2.g) {
                    xi7.s1(i2).O1().w.b(pgbVar2);
                }
                if (pgbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(pgbVar2.a).cancelRequest(pgbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                w69 w69Var = (w69) obj;
                if (gkbVar.D0 != null) {
                    gkbVar.E0.setLink(w69Var == null ? null : w69Var.a);
                    ujb ujbVar = gkbVar.B0;
                    if (ujbVar != null) {
                        ujbVar.c.b(gkbVar.E0.E ? (w69) gkbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                pgb pgbVar3 = gkbVar.L1;
                if (pgbVar3 != null) {
                    pgbVar3.I0 = num.intValue();
                    xi7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                g83 g83Var = gkbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(gkbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = gkbVar.r.getWidth();
                    layout.y = (int) (gkbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, g83Var).G(R.raw.fire_on, 3, bm.Q2(kh6.G(intValue, "StoryPeriodPremium", new Object[0]), nwb.Xc, 0, new ajb(gkbVar, (byte) 2), g83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (y0cVar = gkbVar.a1) != null && y0cVar.Q) {
                    y0cVar.Q = false;
                    if (y0cVar.F && y0cVar.h == null) {
                        y0cVar.H = true;
                        s0c s0cVar = y0cVar.a;
                        if (s0cVar != null) {
                            s0cVar.f1(true);
                        }
                    }
                }
                gkbVar.Y0.x(2, bool.booleanValue());
                gkbVar.Z0.clearAnimation();
                js8.s(gkbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    break;
                }
                break;
            case 8:
                gkbVar.j();
                gkbVar.k();
                gkbVar.g((Runnable) obj);
                break;
            case 9:
                an2 an2Var = (an2) obj;
                ujb ujbVar2 = gkbVar.B0;
                gkbVar.A0 = an2Var;
                ujbVar2.o(an2Var);
                gkbVar.J0.setSelected(an2Var);
                ljb ljbVar = gkbVar.C0;
                if (ljbVar != null) {
                    ljbVar.recordHevc = !gkbVar.B0.i();
                }
                gkbVar.H0.setDrawable(new bn2(an2Var, false));
                gkbVar.c0(gkbVar.I0, gkbVar.J0.e, true);
                gkbVar.P0.e(true, gkbVar.B0.i() ? gkbVar.B0.getFilledProgress() : 0.0f);
                tx4 tx4Var = gkbVar.N0;
                if (tx4Var != null) {
                    tx4Var.setMultipleOnClick(gkbVar.B0.i());
                    gkbVar.N0.setMaxCount(Math.min(10, an2.b() - gkbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                gkbVar.P = true;
                gkbVar.p(true);
                bm.g3(new ro0((glc) obj, (byte) 13), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!gkbVar.Q1 && !gkbVar.R1) {
                    int intValue2 = num2.intValue();
                    gkbVar.P1 = intValue2;
                    gkbVar.p0.a(intValue2 == -1, true);
                    gkbVar.i0(gkbVar.P1 == 1 && !gkbVar.J0.e, true);
                    gkbVar.R0.a(num2.intValue());
                    zd9 zd9Var = gkbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    zd9Var.o0 = -1.0f;
                    zd9Var.p0 = z3;
                    zd9Var.invalidate();
                    if (num2.intValue() == -1) {
                        ljb ljbVar2 = gkbVar.C0;
                        if (ljbVar2 != null && ljbVar2.isDual()) {
                            gkbVar.C0.toggleDual();
                        }
                        yl5 yl5Var = gkbVar.m1;
                        if (yl5Var != null) {
                            yl5Var.f(true);
                        }
                        yl5 yl5Var2 = gkbVar.n1;
                        if (yl5Var2 != null) {
                            yl5Var2.f(true);
                        }
                        yl5 yl5Var3 = gkbVar.X0;
                        if (yl5Var3 != null) {
                            yl5Var3.f(true);
                        }
                        gkbVar.B0.o(null);
                        gkbVar.B0.b();
                        gkbVar.J0.setSelected((an2) null);
                        ljb ljbVar3 = gkbVar.C0;
                        if (ljbVar3 != null) {
                            ljbVar3.recordHevc = !gkbVar.B0.i();
                        }
                    }
                    gkbVar.J0.a(false, true);
                    gkbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                zd9 zd9Var2 = gkbVar.P0;
                zd9Var2.o0 = f.floatValue();
                zd9Var2.invalidate();
                gkbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                gkbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                gkbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                gkbVar.Q0.setAlpha(bm.A1(f.floatValue(), 0.0f, -1.0f));
                gkbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                gkbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                gkbVar.Q0.setTranslationY(bm.X1(bm.A1(f.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    gkbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (gkbVar.L1 != null) {
                    wjb wjbVar = gkbVar.d1;
                    if (!wjbVar.O1) {
                        wjbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                gkbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            gkbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        gkbVar.t();
                                        gkbVar.G();
                                        kjb kjbVar = gkbVar.w1;
                                        if (kjbVar != null) {
                                            kjbVar.L0(1);
                                            kjbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    gkbVar.l0(0, false, true);
                                    kjb kjbVar2 = gkbVar.w1;
                                    if (kjbVar2 != null) {
                                        kjbVar2.L0(2);
                                        kjbVar2.P1 = true;
                                        kjbVar2.f0(true);
                                        gkbVar.w1.m0 = true;
                                        break;
                                    }
                                }
                            } else {
                                gkbVar.l0(0, false, true);
                                kjb kjbVar3 = gkbVar.w1;
                                if (kjbVar3 != null) {
                                    kjbVar3.m0 = false;
                                    kjbVar3.L0(0);
                                    kjbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            gkbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = gkbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(gkbVar.h0 == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + gkbVar.d1.getEditTextHeight())));
                }
                cjb cjbVar2 = gkbVar.e1;
                if (cjbVar2 != null) {
                    int i6 = -(bm.M(24.0f) + gkbVar.d1.getEditTextHeight());
                    cjbVar2.setTranslationY(i6 - (gkbVar.a1 == null ? 0 : r1.getContentHeight() - bm.M(5.0f)));
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (gkbVar.d1.p0 && (cjbVar = gkbVar.e1) != null) {
                    cjbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                iib iibVar = (iib) obj;
                pgb pgbVar4 = gkbVar.L1;
                if (pgbVar4 != null) {
                    pgbVar4.E0 = iibVar;
                }
                ArrayList arrayList3 = gkbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((pgb) obj2).E0 = iibVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                pgb pgbVar5 = gkbVar.L1;
                if (pgbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    pgbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = gkbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((pgb) obj3).v0 = gkbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                pgb pgbVar6 = gkbVar.L1;
                if (pgbVar6 != null) {
                    pgbVar6.w0 = hashSet;
                    ArrayList arrayList5 = gkbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((pgb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                pgb pgbVar7 = gkbVar.L1;
                if (pgbVar7 != null) {
                    Bitmap bitmap3 = pgbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    gkbVar.L1.g0 = bitmap2;
                    kib kibVar2 = gkbVar.r0;
                    if (kibVar2 != null) {
                        kibVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                gkbVar.z0 = (iib) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                gaa gaaVar = gkbVar.p0;
                gkbVar.y0 = inputPeer2;
                gaaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                gaa gaaVar2 = gkbVar.p0;
                gkbVar.y0 = inputPeer3;
                gaaVar2.set(inputPeer3);
                break;
        }
    }
}
