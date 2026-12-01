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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gfb implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;

    public /* synthetic */ gfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        boolean z;
        pxb pxbVar;
        rfb rfbVar;
        byte b = this.a;
        int i = 0;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                pm4 pm4Var = vgbVar.s;
                float floatValue = ((Float) obj).floatValue();
                pm4Var.o = floatValue;
                pm4Var.n = pm4.f(floatValue);
                pm4Var.g();
                break;
            case 1:
                pm4 pm4Var2 = vgbVar.s;
                pm4Var2.p = ((Float) obj).floatValue();
                pm4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                ddb ddbVar = vgbVar.L1;
                if (ddbVar != null) {
                    gl.x2(ddbVar.g0);
                    vgbVar.L1.g0 = bitmap;
                    zeb zebVar = vgbVar.r0;
                    if (zebVar != null) {
                        zebVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                ddb ddbVar2 = (ddb) obj;
                vgbVar.W(ddbVar2, false);
                int i2 = vgbVar.c;
                ebb O1 = fg7.s1(i2).O1();
                fl6 fl6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                dbb dbbVar = new dbb(O1, ddbVar2);
                boolean z2 = ddbVar2.g;
                long j = dbbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) fl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        fl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(ddbVar2.f), dbbVar);
                } else {
                    O1.c(j, dbbVar, O1.b, false);
                }
                O1.c(j, dbbVar, O1.c, true);
                if (j != dgc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (bh3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (bh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = fg7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                dbbVar.d();
                or7.f(i3).k(or7.y5, new Object[0]);
                if (ddbVar2.c && !ddbVar2.g) {
                    fg7.s1(i2).O1().w.b(ddbVar2);
                }
                if (ddbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(ddbVar2.a).cancelRequest(ddbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                f39 f39Var = (f39) obj;
                if (vgbVar.D0 != null) {
                    vgbVar.E0.setLink(f39Var == null ? null : f39Var.a);
                    jgb jgbVar = vgbVar.B0;
                    if (jgbVar != null) {
                        jgbVar.c.b(vgbVar.E0.E ? (f39) vgbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                ddb ddbVar3 = vgbVar.L1;
                if (ddbVar3 != null) {
                    ddbVar3.I0 = num.intValue();
                    fg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                d73 d73Var = vgbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                z11 z11Var = new a21(vgbVar.b, new az((byte) 15)).a;
                WindowManager.LayoutParams layout = z11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = vgbVar.r.getWidth();
                    layout.y = (int) (vgbVar.r.getY() + gl.M(56.0f));
                    a21 a21Var = z11Var.a;
                    a21Var.getWindow().setAttributes(a21Var.b);
                }
                z11Var.setTouchable(true);
                new p31(z11Var, d73Var).G(R.raw.fire_on, 3, gl.O2(ue6.G(intValue, "StoryPeriodPremium", new Object[0]), etb.Xc, 0, new pfb(vgbVar, (byte) 2), d73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (pxbVar = vgbVar.a1) != null && pxbVar.Q) {
                    pxbVar.Q = false;
                    if (pxbVar.F && pxbVar.h == null) {
                        pxbVar.H = true;
                        jxb jxbVar = pxbVar.a;
                        if (jxbVar != null) {
                            jxbVar.h1(true);
                        }
                    }
                }
                vgbVar.Y0.x(2, bool.booleanValue());
                vgbVar.Z0.clearAnimation();
                zo8.s(vgbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                h31 h31Var = h31.x;
                if (h31Var != null && h31Var.a == 2) {
                    h31Var.l();
                    break;
                }
                break;
            case 8:
                vgbVar.j();
                vgbVar.k();
                vgbVar.g((Runnable) obj);
                break;
            case 9:
                dm2 dm2Var = (dm2) obj;
                jgb jgbVar2 = vgbVar.B0;
                vgbVar.A0 = dm2Var;
                jgbVar2.o(dm2Var);
                vgbVar.J0.setSelected(dm2Var);
                agb agbVar = vgbVar.C0;
                if (agbVar != null) {
                    agbVar.recordHevc = !vgbVar.B0.i();
                }
                vgbVar.H0.setDrawable(new em2(dm2Var, false));
                vgbVar.c0(vgbVar.I0, vgbVar.J0.e, true);
                vgbVar.P0.e(true, vgbVar.B0.i() ? vgbVar.B0.getFilledProgress() : 0.0f);
                fw4 fw4Var = vgbVar.N0;
                if (fw4Var != null) {
                    fw4Var.setMultipleOnClick(vgbVar.B0.i());
                    vgbVar.N0.setMaxCount(Math.min(10, dm2.b() - vgbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                vgbVar.P = true;
                vgbVar.p(true);
                gl.e3(new un0((vhc) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!vgbVar.Q1 && !vgbVar.R1) {
                    int intValue2 = num2.intValue();
                    vgbVar.P1 = intValue2;
                    vgbVar.p0.a(intValue2 == -1, true);
                    vgbVar.i0(vgbVar.P1 == 1 && !vgbVar.J0.e, true);
                    vgbVar.R0.a(num2.intValue());
                    ma9 ma9Var = vgbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    ma9Var.o0 = -1.0f;
                    ma9Var.p0 = z3;
                    ma9Var.invalidate();
                    if (num2.intValue() == -1) {
                        agb agbVar2 = vgbVar.C0;
                        if (agbVar2 != null && agbVar2.isDual()) {
                            vgbVar.C0.toggleDual();
                        }
                        kj5 kj5Var = vgbVar.m1;
                        if (kj5Var != null) {
                            kj5Var.f(true);
                        }
                        kj5 kj5Var2 = vgbVar.n1;
                        if (kj5Var2 != null) {
                            kj5Var2.f(true);
                        }
                        kj5 kj5Var3 = vgbVar.X0;
                        if (kj5Var3 != null) {
                            kj5Var3.f(true);
                        }
                        vgbVar.B0.o(null);
                        vgbVar.B0.b();
                        vgbVar.J0.setSelected((dm2) null);
                        agb agbVar3 = vgbVar.C0;
                        if (agbVar3 != null) {
                            agbVar3.recordHevc = !vgbVar.B0.i();
                        }
                    }
                    vgbVar.J0.a(false, true);
                    vgbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                ma9 ma9Var2 = vgbVar.P0;
                ma9Var2.o0 = f.floatValue();
                ma9Var2.invalidate();
                vgbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                vgbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                vgbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                vgbVar.Q0.setAlpha(gl.y1(f.floatValue(), 0.0f, -1.0f));
                vgbVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f.floatValue(), 0.0f, -1.0f)));
                vgbVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f.floatValue(), 0.0f, -1.0f)));
                vgbVar.Q0.setTranslationY(gl.V1(gl.y1(f.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    vgbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (vgbVar.L1 != null) {
                    lgb lgbVar = vgbVar.d1;
                    if (!lgbVar.O1) {
                        lgbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                vgbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            vgbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        vgbVar.t();
                                        vgbVar.G();
                                        zfb zfbVar = vgbVar.w1;
                                        if (zfbVar != null) {
                                            zfbVar.Q0(1);
                                            zfbVar.z0();
                                            break;
                                        }
                                    }
                                } else {
                                    vgbVar.l0(0, false, true);
                                    zfb zfbVar2 = vgbVar.w1;
                                    if (zfbVar2 != null) {
                                        zfbVar2.Q0(2);
                                        zfbVar2.f2 = true;
                                        zfbVar2.l0(true);
                                        vgbVar.w1.C0 = true;
                                        break;
                                    }
                                }
                            } else {
                                vgbVar.l0(0, false, true);
                                zfb zfbVar3 = vgbVar.w1;
                                if (zfbVar3 != null) {
                                    zfbVar3.C0 = false;
                                    zfbVar3.Q0(0);
                                    zfbVar3.C0(null, true);
                                    break;
                                }
                            }
                        } else {
                            vgbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = vgbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(vgbVar.h0 == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + vgbVar.d1.getEditTextHeight())));
                }
                rfb rfbVar2 = vgbVar.e1;
                if (rfbVar2 != null) {
                    int i6 = -(gl.M(24.0f) + vgbVar.d1.getEditTextHeight());
                    rfbVar2.setTranslationY(i6 - (vgbVar.a1 == null ? 0 : r1.getContentHeight() - gl.M(5.0f)));
                }
                h31 h31Var2 = h31.x;
                if (h31Var2 != null && h31Var2.a == 2) {
                    h31Var2.l();
                }
                if (vgbVar.d1.p0 && (rfbVar = vgbVar.e1) != null) {
                    rfbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                xeb xebVar = (xeb) obj;
                ddb ddbVar4 = vgbVar.L1;
                if (ddbVar4 != null) {
                    ddbVar4.E0 = xebVar;
                }
                ArrayList arrayList3 = vgbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((ddb) obj2).E0 = xebVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ddb ddbVar5 = vgbVar.L1;
                if (ddbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    ddbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = vgbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((ddb) obj3).v0 = vgbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                ddb ddbVar6 = vgbVar.L1;
                if (ddbVar6 != null) {
                    ddbVar6.w0 = hashSet;
                    ArrayList arrayList5 = vgbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((ddb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                ddb ddbVar7 = vgbVar.L1;
                if (ddbVar7 != null) {
                    Bitmap bitmap3 = ddbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    vgbVar.L1.g0 = bitmap2;
                    zeb zebVar2 = vgbVar.r0;
                    if (zebVar2 != null) {
                        zebVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                vgbVar.z0 = (xeb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                e7a e7aVar = vgbVar.p0;
                vgbVar.y0 = inputPeer2;
                e7aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                e7a e7aVar2 = vgbVar.p0;
                vgbVar.y0 = inputPeer3;
                e7aVar2.set(inputPeer3);
                break;
        }
    }
}
