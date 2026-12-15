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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jkb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ jkb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        boolean z;
        w2c w2cVar;
        vkb vkbVar;
        byte b = this.a;
        int i = 0;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                po4 po4Var = zlbVar.s;
                float floatValue = ((Float) obj).floatValue();
                po4Var.o = floatValue;
                po4Var.n = po4.f(floatValue);
                po4Var.g();
                break;
            case 1:
                po4 po4Var2 = zlbVar.s;
                po4Var2.p = ((Float) obj).floatValue();
                po4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                iib iibVar = zlbVar.L1;
                if (iibVar != null) {
                    bm.z2(iibVar.g0);
                    zlbVar.L1.g0 = bitmap;
                    dkb dkbVar = zlbVar.r0;
                    if (dkbVar != null) {
                        dkbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                iib iibVar2 = (iib) obj;
                zlbVar.W(iibVar2, false);
                int i2 = zlbVar.c;
                egb O1 = oj7.s1(i2).O1();
                wo6 wo6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                dgb dgbVar = new dgb(O1, iibVar2);
                boolean z2 = iibVar2.g;
                long j = dgbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) wo6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        wo6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(iibVar2.f), dgbVar);
                } else {
                    O1.c(j, dgbVar, O1.b, false);
                }
                O1.c(j, dgbVar, O1.c, true);
                if (j != ilc.h(i3).n) {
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
                        tL_peerStories.peer = oj7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                dgbVar.d();
                uv7.f(i3).k(uv7.A5, new Object[0]);
                if (iibVar2.c && !iibVar2.g) {
                    oj7.s1(i2).O1().w.b(iibVar2);
                }
                if (iibVar2.e1 != 0) {
                    ConnectionsManager.getInstance(iibVar2.a).cancelRequest(iibVar2.e1, true);
                    break;
                }
                break;
            case 4:
                t79 t79Var = (t79) obj;
                if (zlbVar.D0 != null) {
                    zlbVar.E0.setLink(t79Var == null ? null : t79Var.a);
                    nlb nlbVar = zlbVar.B0;
                    if (nlbVar != null) {
                        nlbVar.c.b(zlbVar.E0.E ? (t79) zlbVar.D0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                iib iibVar3 = zlbVar.L1;
                if (iibVar3 != null) {
                    iibVar3.I0 = num.intValue();
                    oj7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                s83 s83Var = zlbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(zlbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = zlbVar.r.getWidth();
                    layout.y = (int) (zlbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(R.raw.fire_on, 3, bm.Q2(ki6.G(intValue, "StoryPeriodPremium", new Object[0]), gyb.Rc, 0, new tkb(zlbVar, (byte) 1), s83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (w2cVar = zlbVar.a1) != null && w2cVar.Q) {
                    w2cVar.Q = false;
                    if (w2cVar.F && w2cVar.h == null) {
                        w2cVar.H = true;
                        q2c q2cVar = w2cVar.a;
                        if (q2cVar != null) {
                            q2cVar.Q(true);
                        }
                    }
                }
                zlbVar.Y0.x(2, bool.booleanValue());
                zlbVar.Z0.clearAnimation();
                ft8.t(zlbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    break;
                }
                break;
            case 8:
                zlbVar.j();
                zlbVar.k();
                zlbVar.g((Runnable) obj);
                break;
            case 9:
                mn2 mn2Var = (mn2) obj;
                nlb nlbVar2 = zlbVar.B0;
                zlbVar.A0 = mn2Var;
                nlbVar2.o(mn2Var);
                zlbVar.J0.setSelected(mn2Var);
                elb elbVar = zlbVar.C0;
                if (elbVar != null) {
                    elbVar.recordHevc = !zlbVar.B0.i();
                }
                zlbVar.H0.setDrawable(new nn2(mn2Var, false));
                zlbVar.c0(zlbVar.I0, zlbVar.J0.e, true);
                zlbVar.P0.e(true, zlbVar.B0.i() ? zlbVar.B0.getFilledProgress() : 0.0f);
                ky4 ky4Var = zlbVar.N0;
                if (ky4Var != null) {
                    ky4Var.setMultipleOnClick(zlbVar.B0.i());
                    zlbVar.N0.setMaxCount(Math.min(10, mn2.b() - zlbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                zlbVar.P = true;
                zlbVar.p(true);
                bm.g3(new so0((cnc) obj, (byte) 13), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!zlbVar.Q1 && !zlbVar.R1) {
                    int intValue2 = num2.intValue();
                    zlbVar.P1 = intValue2;
                    zlbVar.p0.a(intValue2 == -1, true);
                    zlbVar.i0(zlbVar.P1 == 1 && !zlbVar.J0.e, true);
                    zlbVar.R0.a(num2.intValue());
                    ye9 ye9Var = zlbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    ye9Var.o0 = -1.0f;
                    ye9Var.p0 = z3;
                    ye9Var.invalidate();
                    if (num2.intValue() == -1) {
                        elb elbVar2 = zlbVar.C0;
                        if (elbVar2 != null && elbVar2.isDual()) {
                            zlbVar.C0.toggleDual();
                        }
                        xm5 xm5Var = zlbVar.m1;
                        if (xm5Var != null) {
                            xm5Var.f(true);
                        }
                        xm5 xm5Var2 = zlbVar.n1;
                        if (xm5Var2 != null) {
                            xm5Var2.f(true);
                        }
                        xm5 xm5Var3 = zlbVar.X0;
                        if (xm5Var3 != null) {
                            xm5Var3.f(true);
                        }
                        zlbVar.B0.o(null);
                        zlbVar.B0.b();
                        zlbVar.J0.setSelected((mn2) null);
                        elb elbVar3 = zlbVar.C0;
                        if (elbVar3 != null) {
                            elbVar3.recordHevc = !zlbVar.B0.i();
                        }
                    }
                    zlbVar.J0.a(false, true);
                    zlbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                ye9 ye9Var2 = zlbVar.P0;
                ye9Var2.o0 = f.floatValue();
                ye9Var2.invalidate();
                zlbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                zlbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                zlbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                zlbVar.Q0.setAlpha(bm.A1(f.floatValue(), 0.0f, -1.0f));
                zlbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                zlbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f.floatValue(), 0.0f, -1.0f)));
                zlbVar.Q0.setTranslationY(bm.X1(bm.A1(f.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    zlbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (zlbVar.L1 != null) {
                    plb plbVar = zlbVar.d1;
                    if (!plbVar.O1) {
                        plbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                zlbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            zlbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        zlbVar.t();
                                        zlbVar.G();
                                        dlb dlbVar = zlbVar.w1;
                                        if (dlbVar != null) {
                                            dlbVar.L0(1);
                                            dlbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    zlbVar.l0(0, false, true);
                                    dlb dlbVar2 = zlbVar.w1;
                                    if (dlbVar2 != null) {
                                        dlbVar2.L0(2);
                                        dlbVar2.Q1 = true;
                                        dlbVar2.f0(true);
                                        zlbVar.w1.n0 = true;
                                        break;
                                    }
                                }
                            } else {
                                zlbVar.l0(0, false, true);
                                dlb dlbVar3 = zlbVar.w1;
                                if (dlbVar3 != null) {
                                    dlbVar3.n0 = false;
                                    dlbVar3.L0(0);
                                    dlbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            zlbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = zlbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(zlbVar.h0 == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + zlbVar.d1.getEditTextHeight())));
                }
                vkb vkbVar2 = zlbVar.e1;
                if (vkbVar2 != null) {
                    int i6 = -(bm.M(24.0f) + zlbVar.d1.getEditTextHeight());
                    vkbVar2.setTranslationY(i6 - (zlbVar.a1 == null ? 0 : r1.getContentHeight() - bm.M(5.0f)));
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (zlbVar.d1.p0 && (vkbVar = zlbVar.e1) != null) {
                    vkbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                bkb bkbVar = (bkb) obj;
                iib iibVar4 = zlbVar.L1;
                if (iibVar4 != null) {
                    iibVar4.E0 = bkbVar;
                }
                ArrayList arrayList3 = zlbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((iib) obj2).E0 = bkbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                iib iibVar5 = zlbVar.L1;
                if (iibVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    iibVar5.v0 = inputPeer;
                    ArrayList arrayList4 = zlbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((iib) obj3).v0 = zlbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                iib iibVar6 = zlbVar.L1;
                if (iibVar6 != null) {
                    iibVar6.w0 = hashSet;
                    ArrayList arrayList5 = zlbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((iib) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                iib iibVar7 = zlbVar.L1;
                if (iibVar7 != null) {
                    Bitmap bitmap3 = iibVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    zlbVar.L1.g0 = bitmap2;
                    dkb dkbVar2 = zlbVar.r0;
                    if (dkbVar2 != null) {
                        dkbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                zlbVar.z0 = (bkb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                jba jbaVar = zlbVar.p0;
                zlbVar.y0 = inputPeer2;
                jbaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                jba jbaVar2 = zlbVar.p0;
                zlbVar.y0 = inputPeer3;
                jbaVar2.set(inputPeer3);
                break;
        }
    }
}
