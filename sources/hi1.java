// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hi1 extends qb9 {
    public final /* synthetic */ ti1 c;

    public hi1(ti1 ti1Var) {
        this.c = ti1Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 5 || i == 6;
    }

    @Override // vb9
    public final int b() {
        return this.c.V;
    }

    @Override // vb9
    public final int d(int i) {
        ti1 ti1Var = this.c;
        if (i == ti1Var.W) {
            return 0;
        }
        if (i == ti1Var.a0) {
            return 2;
        }
        if (i == ti1Var.d0) {
            return 1;
        }
        if (i == ti1Var.X) {
            return 3;
        }
        if (i == ti1Var.f0) {
            return 4;
        }
        if (i == ti1Var.Y || i == ti1Var.g0 || i == ti1Var.j0 || i == ti1Var.l0 || i == ti1Var.n0) {
            return 6;
        }
        return (i == ti1Var.b0 || i == ti1Var.i0) ? 5 : 7;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2;
        rzc rzcVar;
        int i3;
        rzc rzcVar2;
        int i4;
        int i5;
        int i6;
        ti1 ti1Var = this.c;
        long j = ti1Var.a;
        int i7 = rc9Var.f;
        View view = rc9Var.a;
        if (i7 == 1) {
            ni1 ni1Var = (ni1) view;
            c98 c98Var = ni1Var.a;
            mi1 mi1Var = ni1Var.b;
            i2 = ((e) ti1Var).currentAccount;
            c98Var.b(i2, ti1Var.s, false);
            mi1Var.b(ti1Var.s, false);
            mi1Var.d(ti1Var.x, false, false);
            mi1Var.setForum(ti1Var.d1());
            mi1Var.e(nth.f(ti1Var.H), false, false);
            mi1Var.a(ti1Var.f);
            return;
        }
        if (i7 == 3) {
            ((li1) view).a(ti1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((r98) view).a(ti1Var.s, false);
            return;
        }
        if (i7 == 5) {
            rre rreVar = (rre) view;
            if (i == ti1Var.i0) {
                rreVar.k(rf6.M0(2131752253, null), false);
                return;
            }
            rreVar.k(rf6.M0(ti1Var.b1(), null), false);
            if (ti1Var.b < ti1Var.L0()) {
                rreVar.j(ti1Var.L0());
                return;
            } else {
                rreVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                hse hseVar = (hse) view;
                hseVar.setFixedSize(0);
                if (i == ti1Var.e0) {
                    hseVar.setFixedSize(12);
                    hseVar.setText("");
                    return;
                }
                if (i == ti1Var.Z) {
                    hseVar.setText(rf6.M0(2131752235, null));
                    return;
                }
                if (i == ti1Var.c0) {
                    hseVar.setText(rf6.M0(ti1Var.Z0(), null));
                    return;
                }
                if (i == ti1Var.h0) {
                    hseVar.setText(rf6.M0(ti1Var.W0(), null));
                    return;
                }
                if (i == ti1Var.k0) {
                    hseVar.setText(rf6.M0(ti1Var.Q0(), null));
                    return;
                }
                if (i == ti1Var.m0) {
                    hseVar.setText(rf6.M0(ti1Var.M0(), null));
                    return;
                }
                if (i == ti1Var.o0) {
                    hseVar.setText(rf6.M0(ti1Var.X0(), null));
                    return;
                } else {
                    if (i == 0) {
                        hseVar.setText("");
                        hseVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ii1 ii1Var = (ii1) view;
        ii1Var.e = false;
        kpa kpaVar = ii1Var.a;
        ii1Var.setWillNotDraw(true);
        if (i == ti1Var.Y) {
            i6 = ((e) ti1Var).currentAccount;
            ii1Var.a(i6, ti1Var.f, true);
            kpaVar.l(rf6.M0(2131752234, null), false);
            if (ti1Var.b < ti1Var.getMessagesController().r4.n2.f()) {
                ii1Var.e(ti1Var.getMessagesController().r4.n2.f());
            } else {
                ii1Var.e(0);
            }
            ii1Var.c(ti1Var.n, false, false);
            return;
        }
        if (i == ti1Var.g0) {
            i5 = ((e) ti1Var).currentAccount;
            ii1Var.a(i5, ti1Var.s, false);
            kpaVar.l(rf6.M0(2131752248, null), false);
            boolean z = ti1Var.i0 >= 0;
            ii1Var.e = z;
            ii1Var.setWillNotDraw(!z);
            if (ti1Var.b < ti1Var.V0()) {
                ii1Var.e(ti1Var.V0());
            } else {
                ii1Var.e(0);
            }
            ii1Var.c(ti1Var.x, false, false);
            return;
        }
        if (i == ti1Var.j0) {
            i4 = ((e) ti1Var).currentAccount;
            ii1Var.a(i4, ti1Var.s, false);
            kpaVar.l(rf6.M0(ti1Var.S0(), null), false);
            if (ti1Var.b < ti1Var.R0()) {
                ii1Var.e(ti1Var.R0());
            } else {
                ii1Var.e(0);
            }
            ii1Var.c(nth.f(ti1Var.H), nth.A(ti1Var.H), false);
            return;
        }
        if (i != ti1Var.l0) {
            if (i == ti1Var.n0) {
                kpaVar.l(rf6.M0(ti1Var.Y0(), null), false);
                ii1Var.e(0);
                lqb P0 = ti1Var.getMessagesController().P0(-j);
                if (P0 == null || (rzcVar = P0.stickerset) == null) {
                    ii1Var.c(0L, false, false);
                    return;
                } else {
                    ii1Var.d(ti1Var.O0(rzcVar));
                    return;
                }
            }
            return;
        }
        i3 = ((e) ti1Var).currentAccount;
        ii1Var.a(i3, ti1Var.s, false);
        kpaVar.l(rf6.M0(ti1Var.N0(), null), false);
        if (ti1Var.b < ti1Var.T0()) {
            ii1Var.e(ti1Var.T0());
        } else {
            ii1Var.e(0);
        }
        lqb P02 = ti1Var.getMessagesController().P0(-j);
        if (P02 == null || (rzcVar2 = P02.emojiset) == null) {
            ii1Var.c(0L, false, false);
        } else {
            ii1Var.c(ti1Var.P0(rzcVar2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        int i2;
        wue wueVar4;
        int i3;
        wue wueVar5;
        FrameLayout frameLayout;
        wue wueVar6;
        int i4;
        wue wueVar7;
        fo5 fo5Var;
        wue wueVar8;
        int i5;
        final byte b = 1;
        ti1 ti1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ti1Var.getParentActivity();
            fo5Var = ((e) ti1Var).parentLayout;
            int U0 = ti1Var.U0();
            long j = ti1Var.a;
            wueVar8 = ((e) ti1Var).resourceProvider;
            pxe pxeVar = new pxe(parentActivity, fo5Var, U0, j, wueVar8);
            pxeVar.L = true;
            pxeVar.setImportantForAccessibility(4);
            pxeVar.y = ti1Var;
            Drawable drawable = ti1Var.L;
            i5 = ((e) ti1Var).currentAccount;
            Drawable e = ur8.e(drawable, i5, ti1Var.J, ti1Var.N);
            ti1Var.L = e;
            pxeVar.setOverrideBackground(e);
            frameLayout = pxeVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = ti1Var.getParentActivity();
                i4 = ((e) ti1Var).currentAccount;
                wueVar7 = ((e) ti1Var).resourceProvider;
                ri1 ri1Var = new ri1(i4, wueVar7, parentActivity2);
                ri1Var.setWithRemovedStub(true);
                String h = gf2.h(ti1Var.J);
                if (h == null && ti1Var.J == null && ti1Var.K != null) {
                    h = "❌";
                }
                ri1Var.a(h, false);
                ri1Var.setGalleryWallpaper(ti1Var.K);
                ri1Var.setOnEmoticonSelected(new yjf(this) { // from class: gi1
                    public final /* synthetic */ hi1 b;

                    {
                        this.b = this;
                    }

                    @Override // yjf
                    public final void a(Object obj) {
                        byte b3 = b2;
                        hi1 hi1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                ti1 ti1Var2 = hi1Var.c;
                                if (str == null) {
                                    ti1Var2.J = ti1Var2.K;
                                } else if (str.equals("❌")) {
                                    ti1Var2.J = null;
                                } else {
                                    nbd nbdVar = new nbd();
                                    ti1Var2.J = nbdVar;
                                    nbdVar.id = 0L;
                                    nbdVar.flags |= 4;
                                    nbdVar.settings = new kbd();
                                    ti1Var2.J.settings.emoticon = str;
                                }
                                ti1Var2.m1(true);
                                ti1Var2.p1(true);
                                break;
                            default:
                                ti1 ti1Var3 = hi1Var.c;
                                ti1Var3.s = ((Integer) obj).intValue();
                                if (ti1Var3.H instanceof twb) {
                                    ti1Var3.H = null;
                                }
                                ti1Var3.m1(true);
                                ti1Var3.q1();
                                ti1Var3.o1(true);
                                break;
                        }
                    }
                });
                frameLayout = ri1Var;
            } else if (i == 5) {
                frameLayout = new rre(ti1Var.getParentActivity(), ti1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = ti1Var.getParentActivity();
                    wueVar6 = ((e) ti1Var).resourceProvider;
                    ii1 ii1Var = new ii1(parentActivity3);
                    ii1Var.e = false;
                    ii1Var.d = wueVar6;
                    kpa kpaVar = new kpa(parentActivity3);
                    ii1Var.a = kpaVar;
                    kpaVar.setTextSize(16);
                    bwe.W(kpaVar, ave.A6, wueVar6);
                    ii1Var.addView(kpaVar, g2i.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    ii1Var.c = new cn(pm.M(24.0f), 13, ii1Var, false);
                    frameLayout = ii1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = ti1Var.getParentActivity();
                    i3 = ((e) ti1Var).currentAccount;
                    wueVar5 = ((e) ti1Var).resourceProvider;
                    li1 li1Var = new li1(i3, wueVar5, parentActivity4);
                    li1Var.b.setOnItemClickListener(new k0(this, li1Var, b3));
                    frameLayout = li1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = ti1Var.getParentActivity();
                    i2 = ((e) ti1Var).currentAccount;
                    wueVar4 = ((e) ti1Var).resourceProvider;
                    r98 r98Var = new r98(0, i2, wueVar4, parentActivity5);
                    r98Var.setDivider(false);
                    r98Var.setOnColorClick(new yjf(this) { // from class: gi1
                        public final /* synthetic */ hi1 b;

                        {
                            this.b = this;
                        }

                        @Override // yjf
                        public final void a(Object obj) {
                            byte b32 = b;
                            hi1 hi1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    ti1 ti1Var2 = hi1Var.c;
                                    if (str == null) {
                                        ti1Var2.J = ti1Var2.K;
                                    } else if (str.equals("❌")) {
                                        ti1Var2.J = null;
                                    } else {
                                        nbd nbdVar = new nbd();
                                        ti1Var2.J = nbdVar;
                                        nbdVar.id = 0L;
                                        nbdVar.flags |= 4;
                                        nbdVar.settings = new kbd();
                                        ti1Var2.J.settings.emoticon = str;
                                    }
                                    ti1Var2.m1(true);
                                    ti1Var2.p1(true);
                                    break;
                                default:
                                    ti1 ti1Var3 = hi1Var.c;
                                    ti1Var3.s = ((Integer) obj).intValue();
                                    if (ti1Var3.H instanceof twb) {
                                        ti1Var3.H = null;
                                    }
                                    ti1Var3.m1(true);
                                    ti1Var3.q1();
                                    ti1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = r98Var;
                } else if (i == 1) {
                    FrameLayout ni1Var = new ni1(ti1Var, ti1Var.getParentActivity());
                    frameLayout = ni1Var;
                    if (ti1Var.d) {
                        ni1Var.setTag(-33024);
                        frameLayout = ni1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = ti1Var.getParentActivity();
                    wueVar3 = ((e) ti1Var).resourceProvider;
                    frameLayout = new xi5(parentActivity6, wueVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = ti1Var.getParentActivity();
                    wueVar2 = ((e) ti1Var).resourceProvider;
                    frameLayout = new e98(wueVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = ti1Var.getParentActivity();
                    wueVar = ((e) ti1Var).resourceProvider;
                    zm4 zm4Var = new zm4(parentActivity8, wueVar);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.setViewType(35);
                    frameLayout = zm4Var;
                } else {
                    frameLayout = new hse(ti1Var.getParentActivity());
                }
            }
        }
        return new bb9(frameLayout);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        boolean z = view instanceof ni1;
        ti1 ti1Var = this.c;
        if (!z) {
            if (view instanceof pxe) {
                ((pxe) view).setOverrideBackground(ti1Var.L);
                return;
            } else {
                ti1.n1(view);
                return;
            }
        }
        mi1 mi1Var = ((ni1) view).b;
        rwb rwbVar = ti1Var.H;
        if (rwbVar instanceof twb) {
            mi1Var.c(wf7.a(rwbVar), false);
            mi1Var.d(((twb) ti1Var.H).pattern_document_id, true, false);
        } else {
            mi1Var.b(ti1Var.s, false);
            mi1Var.d(ti1Var.x, false, false);
        }
        mi1Var.e(nth.f(ti1Var.H), nth.A(ti1Var.H), false);
        mi1Var.setForum(ti1Var.d1());
        mi1Var.a(ti1Var.f);
    }
}
