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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aeb implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    public /* synthetic */ aeb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        boolean z;
        hwb hwbVar;
        meb mebVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                sl4 sl4Var = qfbVar.s;
                float floatValue = ((Float) obj).floatValue();
                sl4Var.o = floatValue;
                sl4Var.n = sl4.f(floatValue);
                sl4Var.g();
                break;
            case 1:
                sl4 sl4Var2 = qfbVar.s;
                sl4Var2.p = ((Float) obj).floatValue();
                sl4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                zbb zbbVar = qfbVar.L1;
                if (zbbVar != null) {
                    hl.x2(zbbVar.g0);
                    qfbVar.L1.g0 = bitmap;
                    udb udbVar = qfbVar.r0;
                    if (udbVar != null) {
                        udbVar.P0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                zbb zbbVar2 = (zbb) obj;
                qfbVar.W(zbbVar2, false);
                int i2 = qfbVar.c;
                z9b O1 = ef7.s1(i2).O1();
                ik6 ik6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                y9b y9bVar = new y9b(O1, zbbVar2);
                boolean z2 = zbbVar2.g;
                long j = y9bVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) ik6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        ik6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(zbbVar2.f), y9bVar);
                } else {
                    O1.c(j, y9bVar, O1.b, false);
                }
                O1.c(j, y9bVar, O1.c, true);
                if (j != wec.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (ig3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (ig3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = ef7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                y9bVar.d();
                lq7.f(i3).k(lq7.y5, new Object[0]);
                if (zbbVar2.c && !zbbVar2.g) {
                    ef7.s1(i2).O1().w.b(zbbVar2);
                }
                if (zbbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(zbbVar2.a).cancelRequest(zbbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                b29 b29Var = (b29) obj;
                if (qfbVar.D0 != null) {
                    qfbVar.E0.setLink(b29Var == null ? null : b29Var.a);
                    efb efbVar = qfbVar.B0;
                    if (efbVar != null) {
                        efbVar.c.b(qfbVar.E0.E ? (b29) qfbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                zbb zbbVar3 = qfbVar.L1;
                if (zbbVar3 != null) {
                    zbbVar3.I0 = num.intValue();
                    ef7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                j63 j63Var = qfbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o11 o11Var = new p11(qfbVar.b, new oy(b2)).a;
                WindowManager.LayoutParams layout = o11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = qfbVar.r.getWidth();
                    layout.y = (int) (qfbVar.r.getY() + hl.M(56.0f));
                    p11 p11Var = o11Var.a;
                    p11Var.getWindow().setAttributes(p11Var.b);
                }
                o11Var.setTouchable(true);
                new e31(o11Var, j63Var).G(R.raw.fire_on, 3, hl.O2(xd6.G(intValue, "StoryPeriodPremium", new Object[0]), xrb.Xc, 0, new keb(qfbVar, (byte) 1), j63Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (hwbVar = qfbVar.a1) != null && hwbVar.Q) {
                    hwbVar.Q = false;
                    if (hwbVar.F && hwbVar.h == null) {
                        hwbVar.H = true;
                        bwb bwbVar = hwbVar.a;
                        if (bwbVar != null) {
                            bwbVar.e1(true);
                        }
                    }
                }
                qfbVar.Y0.x(2, bool.booleanValue());
                qfbVar.Z0.clearAnimation();
                tn8.s(qfbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                w21 w21Var = w21.x;
                if (w21Var != null && w21Var.a == 2) {
                    w21Var.l();
                    break;
                }
                break;
            case 8:
                qfbVar.j();
                qfbVar.k();
                qfbVar.g((Runnable) obj);
                break;
            case 9:
                kl2 kl2Var = (kl2) obj;
                efb efbVar2 = qfbVar.B0;
                qfbVar.A0 = kl2Var;
                efbVar2.o(kl2Var);
                qfbVar.J0.setSelected(kl2Var);
                veb vebVar = qfbVar.C0;
                if (vebVar != null) {
                    vebVar.recordHevc = !qfbVar.B0.i();
                }
                qfbVar.H0.setDrawable(new ll2(kl2Var, false));
                qfbVar.c0(qfbVar.I0, qfbVar.J0.e, true);
                qfbVar.P0.e(true, qfbVar.B0.i() ? qfbVar.B0.getFilledProgress() : 0.0f);
                jv4 jv4Var = qfbVar.N0;
                if (jv4Var != null) {
                    jv4Var.setMultipleOnClick(qfbVar.B0.i());
                    qfbVar.N0.setMaxCount(Math.min(10, kl2.b() - qfbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                qfbVar.P = true;
                qfbVar.p(true);
                hl.e3(new jn0((ngc) obj, b2), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!qfbVar.Q1 && !qfbVar.R1) {
                    int intValue2 = num2.intValue();
                    qfbVar.P1 = intValue2;
                    qfbVar.p0.a(intValue2 == -1, true);
                    qfbVar.i0(qfbVar.P1 == 1 && !qfbVar.J0.e, true);
                    qfbVar.R0.a(num2.intValue());
                    i99 i99Var = qfbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    i99Var.o0 = -1.0f;
                    i99Var.p0 = z3;
                    i99Var.invalidate();
                    if (num2.intValue() == -1) {
                        veb vebVar2 = qfbVar.C0;
                        if (vebVar2 != null && vebVar2.isDual()) {
                            qfbVar.C0.toggleDual();
                        }
                        ni5 ni5Var = qfbVar.m1;
                        if (ni5Var != null) {
                            ni5Var.f(true);
                        }
                        ni5 ni5Var2 = qfbVar.n1;
                        if (ni5Var2 != null) {
                            ni5Var2.f(true);
                        }
                        ni5 ni5Var3 = qfbVar.X0;
                        if (ni5Var3 != null) {
                            ni5Var3.f(true);
                        }
                        qfbVar.B0.o(null);
                        qfbVar.B0.b();
                        qfbVar.J0.setSelected((kl2) null);
                        veb vebVar3 = qfbVar.C0;
                        if (vebVar3 != null) {
                            vebVar3.recordHevc = !qfbVar.B0.i();
                        }
                    }
                    qfbVar.J0.a(false, true);
                    qfbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                i99 i99Var2 = qfbVar.P0;
                i99Var2.o0 = f.floatValue();
                i99Var2.invalidate();
                qfbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                qfbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                qfbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                qfbVar.Q0.setAlpha(hl.y1(f.floatValue(), 0.0f, -1.0f));
                qfbVar.Q0.setScaleX(hl.S1(0.8f, 1.0f, hl.y1(f.floatValue(), 0.0f, -1.0f)));
                qfbVar.Q0.setScaleY(hl.S1(0.8f, 1.0f, hl.y1(f.floatValue(), 0.0f, -1.0f)));
                qfbVar.Q0.setTranslationY(hl.V1(hl.y1(f.floatValue(), 0.0f, -1.0f), hl.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    qfbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (qfbVar.L1 != null) {
                    gfb gfbVar = qfbVar.d1;
                    if (!gfbVar.O1) {
                        gfbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                qfbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            qfbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        qfbVar.t();
                                        qfbVar.G();
                                        ueb uebVar = qfbVar.w1;
                                        if (uebVar != null) {
                                            uebVar.Q0(1);
                                            uebVar.z0();
                                            break;
                                        }
                                    }
                                } else {
                                    qfbVar.l0(0, false, true);
                                    ueb uebVar2 = qfbVar.w1;
                                    if (uebVar2 != null) {
                                        uebVar2.Q0(2);
                                        uebVar2.f2 = true;
                                        uebVar2.l0(true);
                                        qfbVar.w1.C0 = true;
                                        break;
                                    }
                                }
                            } else {
                                qfbVar.l0(0, false, true);
                                ueb uebVar3 = qfbVar.w1;
                                if (uebVar3 != null) {
                                    uebVar3.C0 = false;
                                    uebVar3.Q0(0);
                                    uebVar3.C0(null, true);
                                    break;
                                }
                            }
                        } else {
                            qfbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = qfbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(qfbVar.h0 == 2 ? hl.M(68.0f) : hl.M(64.0f) + (-(hl.M(12.0f) + qfbVar.d1.getEditTextHeight())));
                }
                meb mebVar2 = qfbVar.e1;
                if (mebVar2 != null) {
                    int i6 = -(hl.M(24.0f) + qfbVar.d1.getEditTextHeight());
                    mebVar2.setTranslationY(i6 - (qfbVar.a1 == null ? 0 : r1.getContentHeight() - hl.M(5.0f)));
                }
                w21 w21Var2 = w21.x;
                if (w21Var2 != null && w21Var2.a == 2) {
                    w21Var2.l();
                }
                if (qfbVar.d1.p0 && (mebVar = qfbVar.e1) != null) {
                    mebVar.d(false, true);
                    break;
                }
                break;
            case 15:
                sdb sdbVar = (sdb) obj;
                zbb zbbVar4 = qfbVar.L1;
                if (zbbVar4 != null) {
                    zbbVar4.E0 = sdbVar;
                }
                ArrayList arrayList3 = qfbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((zbb) obj2).E0 = sdbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                zbb zbbVar5 = qfbVar.L1;
                if (zbbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    zbbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = qfbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((zbb) obj3).v0 = qfbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                zbb zbbVar6 = qfbVar.L1;
                if (zbbVar6 != null) {
                    zbbVar6.w0 = hashSet;
                    ArrayList arrayList5 = qfbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((zbb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                zbb zbbVar7 = qfbVar.L1;
                if (zbbVar7 != null) {
                    Bitmap bitmap3 = zbbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    qfbVar.L1.g0 = bitmap2;
                    udb udbVar2 = qfbVar.r0;
                    if (udbVar2 != null) {
                        udbVar2.P0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                qfbVar.z0 = (sdb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a6a a6aVar = qfbVar.p0;
                qfbVar.y0 = inputPeer2;
                a6aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a6a a6aVar2 = qfbVar.p0;
                qfbVar.y0 = inputPeer3;
                a6aVar2.set(inputPeer3);
                break;
        }
    }
}
