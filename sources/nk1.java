// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nk1 extends to9 {
    public final /* synthetic */ al1 c;

    public nk1(al1 al1Var) {
        this.c = al1Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 5 || i == 6;
    }

    @Override // zo9
    public final int b() {
        return this.c.V;
    }

    @Override // zo9
    public final int d(int i) {
        al1 al1Var = this.c;
        if (i == al1Var.W) {
            return 0;
        }
        if (i == al1Var.a0) {
            return 2;
        }
        if (i == al1Var.d0) {
            return 1;
        }
        if (i == al1Var.X) {
            return 3;
        }
        if (i == al1Var.f0) {
            return 4;
        }
        if (i == al1Var.Y || i == al1Var.g0 || i == al1Var.j0 || i == al1Var.l0 || i == al1Var.n0) {
            return 6;
        }
        return (i == al1Var.b0 || i == al1Var.i0) ? 5 : 7;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        al1 al1Var = this.c;
        long j = al1Var.a;
        int i7 = vp9Var.f;
        View view = vp9Var.a;
        if (i7 == 1) {
            tk1 tk1Var = (tk1) view;
            ik8 ik8Var = tk1Var.a;
            sk1 sk1Var = tk1Var.b;
            i2 = ((e) al1Var).currentAccount;
            ik8Var.b(i2, al1Var.s, false);
            sk1Var.b(al1Var.s, false);
            sk1Var.d(al1Var.x, false, false);
            sk1Var.setForum(al1Var.d1());
            sk1Var.e(km3.f(al1Var.H), false, false);
            sk1Var.a(al1Var.f);
            return;
        }
        if (i7 == 3) {
            ((rk1) view).a(al1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((zk8) view).a(al1Var.s, false);
            return;
        }
        if (i7 == 5) {
            c5c c5cVar = (c5c) view;
            if (i == al1Var.i0) {
                c5cVar.k(xo6.M0(2131752253, null), false);
                return;
            }
            c5cVar.k(xo6.M0(al1Var.b1(), null), false);
            if (al1Var.b < al1Var.L0()) {
                c5cVar.j(al1Var.L0());
                return;
            } else {
                c5cVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                s5c s5cVar = (s5c) view;
                s5cVar.setFixedSize(0);
                if (i == al1Var.e0) {
                    s5cVar.setFixedSize(12);
                    s5cVar.setText("");
                    return;
                }
                if (i == al1Var.Z) {
                    s5cVar.setText(xo6.M0(2131752235, null));
                    return;
                }
                if (i == al1Var.c0) {
                    s5cVar.setText(xo6.M0(al1Var.Z0(), null));
                    return;
                }
                if (i == al1Var.h0) {
                    s5cVar.setText(xo6.M0(al1Var.W0(), null));
                    return;
                }
                if (i == al1Var.k0) {
                    s5cVar.setText(xo6.M0(al1Var.Q0(), null));
                    return;
                }
                if (i == al1Var.m0) {
                    s5cVar.setText(xo6.M0(al1Var.M0(), null));
                    return;
                }
                if (i == al1Var.o0) {
                    s5cVar.setText(xo6.M0(al1Var.X0(), null));
                    return;
                } else {
                    if (i == 0) {
                        s5cVar.setText("");
                        s5cVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ok1 ok1Var = (ok1) view;
        ok1Var.e = false;
        p5b p5bVar = ok1Var.a;
        ok1Var.setWillNotDraw(true);
        if (i == al1Var.Y) {
            i6 = ((e) al1Var).currentAccount;
            ok1Var.a(i6, al1Var.f, true);
            p5bVar.l(xo6.M0(2131752234, null), false);
            if (al1Var.b < al1Var.getMessagesController().r4.k2.f()) {
                ok1Var.e(al1Var.getMessagesController().r4.k2.f());
            } else {
                ok1Var.e(0);
            }
            ok1Var.c(al1Var.n, false, false);
            return;
        }
        if (i == al1Var.g0) {
            i5 = ((e) al1Var).currentAccount;
            ok1Var.a(i5, al1Var.s, false);
            p5bVar.l(xo6.M0(2131752248, null), false);
            boolean z = al1Var.i0 >= 0;
            ok1Var.e = z;
            ok1Var.setWillNotDraw(!z);
            if (al1Var.b < al1Var.V0()) {
                ok1Var.e(al1Var.V0());
            } else {
                ok1Var.e(0);
            }
            ok1Var.c(al1Var.x, false, false);
            return;
        }
        if (i == al1Var.j0) {
            i4 = ((e) al1Var).currentAccount;
            ok1Var.a(i4, al1Var.s, false);
            p5bVar.l(xo6.M0(al1Var.S0(), null), false);
            if (al1Var.b < al1Var.R0()) {
                ok1Var.e(al1Var.R0());
            } else {
                ok1Var.e(0);
            }
            ok1Var.c(km3.f(al1Var.H), km3.A(al1Var.H), false);
            return;
        }
        if (i != al1Var.l0) {
            if (i == al1Var.n0) {
                p5bVar.l(xo6.M0(al1Var.Y0(), null), false);
                ok1Var.e(0);
                TLRPC.ChatFull O0 = al1Var.getMessagesController().O0(-j);
                if (O0 == null || (stickerSet = O0.stickerset) == null) {
                    ok1Var.c(0L, false, false);
                    return;
                } else {
                    ok1Var.d(al1Var.O0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) al1Var).currentAccount;
        ok1Var.a(i3, al1Var.s, false);
        p5bVar.l(xo6.M0(al1Var.N0(), null), false);
        if (al1Var.b < al1Var.T0()) {
            ok1Var.e(al1Var.T0());
        } else {
            ok1Var.e(0);
        }
        TLRPC.ChatFull O02 = al1Var.getMessagesController().O0(-j);
        if (O02 == null || (stickerSet2 = O02.emojiset) == null) {
            ok1Var.c(0L, false, false);
        } else {
            ok1Var.c(al1Var.P0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        int i2;
        h8c h8cVar4;
        int i3;
        h8c h8cVar5;
        FrameLayout frameLayout;
        h8c h8cVar6;
        int i4;
        h8c h8cVar7;
        hx5 hx5Var;
        h8c h8cVar8;
        int i5;
        final byte b = 1;
        al1 al1Var = this.c;
        if (i == 0) {
            Activity parentActivity = al1Var.getParentActivity();
            hx5Var = ((e) al1Var).parentLayout;
            int U0 = al1Var.U0();
            long j = al1Var.a;
            h8cVar8 = ((e) al1Var).resourceProvider;
            mbc mbcVar = new mbc(parentActivity, hx5Var, U0, j, h8cVar8);
            mbcVar.L = true;
            mbcVar.setImportantForAccessibility(4);
            mbcVar.y = al1Var;
            Drawable drawable = al1Var.L;
            i5 = ((e) al1Var).currentAccount;
            Drawable e = s39.e(drawable, i5, al1Var.J, al1Var.N);
            al1Var.L = e;
            mbcVar.setOverrideBackground(e);
            frameLayout = mbcVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = al1Var.getParentActivity();
                i4 = ((e) al1Var).currentAccount;
                h8cVar7 = ((e) al1Var).resourceProvider;
                yk1 yk1Var = new yk1(i4, h8cVar7, parentActivity2);
                yk1Var.setWithRemovedStub(true);
                String h = oj2.h(al1Var.J);
                if (h == null && al1Var.J == null && al1Var.K != null) {
                    h = "❌";
                }
                yk1Var.a(h, false);
                yk1Var.setGalleryWallpaper(al1Var.K);
                yk1Var.setOnEmoticonSelected(new kyc(this) { // from class: mk1
                    public final /* synthetic */ nk1 b;

                    {
                        this.b = this;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        nk1 nk1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                al1 al1Var2 = nk1Var.c;
                                if (str == null) {
                                    al1Var2.J = al1Var2.K;
                                } else if (str.equals("❌")) {
                                    al1Var2.J = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    al1Var2.J = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    al1Var2.J.settings.emoticon = str;
                                }
                                al1Var2.m1(true);
                                al1Var2.p1(true);
                                break;
                            default:
                                al1 al1Var3 = nk1Var.c;
                                al1Var3.s = ((Integer) obj).intValue();
                                if (al1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                    al1Var3.H = null;
                                }
                                al1Var3.m1(true);
                                al1Var3.q1();
                                al1Var3.o1(true);
                                break;
                        }
                    }
                });
                frameLayout = yk1Var;
            } else if (i == 5) {
                frameLayout = new c5c(al1Var.getParentActivity(), al1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = al1Var.getParentActivity();
                    h8cVar6 = ((e) al1Var).resourceProvider;
                    ok1 ok1Var = new ok1(parentActivity3);
                    ok1Var.e = false;
                    ok1Var.d = h8cVar6;
                    p5b p5bVar = new p5b(parentActivity3);
                    ok1Var.a = p5bVar;
                    p5bVar.setTextSize(16);
                    n9c.W(p5bVar, l8c.A6, h8cVar6);
                    ok1Var.addView(p5bVar, mgf.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    ok1Var.c = new pn(cn.M(24.0f), 13, ok1Var, false);
                    frameLayout = ok1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = al1Var.getParentActivity();
                    i3 = ((e) al1Var).currentAccount;
                    h8cVar5 = ((e) al1Var).resourceProvider;
                    rk1 rk1Var = new rk1(i3, h8cVar5, parentActivity4);
                    rk1Var.b.setOnItemClickListener(new k0(this, rk1Var, b3));
                    frameLayout = rk1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = al1Var.getParentActivity();
                    i2 = ((e) al1Var).currentAccount;
                    h8cVar4 = ((e) al1Var).resourceProvider;
                    zk8 zk8Var = new zk8(0, i2, h8cVar4, parentActivity5);
                    zk8Var.setDivider(false);
                    zk8Var.setOnColorClick(new kyc(this) { // from class: mk1
                        public final /* synthetic */ nk1 b;

                        {
                            this.b = this;
                        }

                        @Override // kyc
                        public final void a(Object obj) {
                            byte b32 = b;
                            nk1 nk1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    al1 al1Var2 = nk1Var.c;
                                    if (str == null) {
                                        al1Var2.J = al1Var2.K;
                                    } else if (str.equals("❌")) {
                                        al1Var2.J = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        al1Var2.J = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        al1Var2.J.settings.emoticon = str;
                                    }
                                    al1Var2.m1(true);
                                    al1Var2.p1(true);
                                    break;
                                default:
                                    al1 al1Var3 = nk1Var.c;
                                    al1Var3.s = ((Integer) obj).intValue();
                                    if (al1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                        al1Var3.H = null;
                                    }
                                    al1Var3.m1(true);
                                    al1Var3.q1();
                                    al1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = zk8Var;
                } else if (i == 1) {
                    FrameLayout tk1Var = new tk1(al1Var, al1Var.getParentActivity());
                    frameLayout = tk1Var;
                    if (al1Var.d) {
                        tk1Var.setTag(-33024);
                        frameLayout = tk1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = al1Var.getParentActivity();
                    h8cVar3 = ((e) al1Var).resourceProvider;
                    frameLayout = new xr5(parentActivity6, h8cVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = al1Var.getParentActivity();
                    h8cVar2 = ((e) al1Var).resourceProvider;
                    frameLayout = new kk8(h8cVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = al1Var.getParentActivity();
                    h8cVar = ((e) al1Var).resourceProvider;
                    pt4 pt4Var = new pt4(parentActivity8, h8cVar);
                    pt4Var.setIsSingleCell(true);
                    pt4Var.setViewType(35);
                    frameLayout = pt4Var;
                } else {
                    frameLayout = new s5c(al1Var.getParentActivity());
                }
            }
        }
        return new eo9(frameLayout);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        boolean z = view instanceof tk1;
        al1 al1Var = this.c;
        if (!z) {
            if (view instanceof mbc) {
                ((mbc) view).setOverrideBackground(al1Var.L);
                return;
            } else {
                al1.n1(view);
                return;
            }
        }
        sk1 sk1Var = ((tk1) view).b;
        TLRPC.EmojiStatus emojiStatus = al1Var.H;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            sk1Var.c(fq7.a(emojiStatus), false);
            sk1Var.d(((TLRPC.TL_emojiStatusCollectible) al1Var.H).pattern_document_id, true, false);
        } else {
            sk1Var.b(al1Var.s, false);
            sk1Var.d(al1Var.x, false, false);
        }
        sk1Var.e(km3.f(al1Var.H), km3.A(al1Var.H), false);
        sk1Var.setForum(al1Var.d1());
        sk1Var.a(al1Var.f);
    }
}
