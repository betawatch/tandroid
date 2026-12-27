// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gk1 extends on9 {
    public final /* synthetic */ tk1 c;

    public gk1(tk1 tk1Var) {
        this.c = tk1Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 5 || i == 6;
    }

    @Override // un9
    public final int b() {
        return this.c.V;
    }

    @Override // un9
    public final int d(int i) {
        tk1 tk1Var = this.c;
        if (i == tk1Var.W) {
            return 0;
        }
        if (i == tk1Var.a0) {
            return 2;
        }
        if (i == tk1Var.d0) {
            return 1;
        }
        if (i == tk1Var.X) {
            return 3;
        }
        if (i == tk1Var.f0) {
            return 4;
        }
        if (i == tk1Var.Y || i == tk1Var.g0 || i == tk1Var.j0 || i == tk1Var.l0 || i == tk1Var.n0) {
            return 6;
        }
        return (i == tk1Var.b0 || i == tk1Var.i0) ? 5 : 7;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        tk1 tk1Var = this.c;
        long j = tk1Var.a;
        int i7 = qo9Var.f;
        View view = qo9Var.a;
        if (i7 == 1) {
            mk1 mk1Var = (mk1) view;
            bj8 bj8Var = mk1Var.a;
            lk1 lk1Var = mk1Var.b;
            i2 = ((e) tk1Var).currentAccount;
            bj8Var.b(i2, tk1Var.s, false);
            lk1Var.b(tk1Var.s, false);
            lk1Var.d(tk1Var.x, false, false);
            lk1Var.setForum(tk1Var.d1());
            lk1Var.e(cm3.f(tk1Var.H), false, false);
            lk1Var.a(tk1Var.f);
            return;
        }
        if (i7 == 3) {
            ((kk1) view).a(tk1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((tj8) view).a(tk1Var.s, false);
            return;
        }
        if (i7 == 5) {
            ymd ymdVar = (ymd) view;
            if (i == tk1Var.i0) {
                ymdVar.k(oo6.M0(2131752253, null), false);
                return;
            }
            ymdVar.k(oo6.M0(tk1Var.b1(), null), false);
            if (tk1Var.b < tk1Var.L0()) {
                ymdVar.j(tk1Var.L0());
                return;
            } else {
                ymdVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                ond ondVar = (ond) view;
                ondVar.setFixedSize(0);
                if (i == tk1Var.e0) {
                    ondVar.setFixedSize(12);
                    ondVar.setText("");
                    return;
                }
                if (i == tk1Var.Z) {
                    ondVar.setText(oo6.M0(2131752235, null));
                    return;
                }
                if (i == tk1Var.c0) {
                    ondVar.setText(oo6.M0(tk1Var.Z0(), null));
                    return;
                }
                if (i == tk1Var.h0) {
                    ondVar.setText(oo6.M0(tk1Var.W0(), null));
                    return;
                }
                if (i == tk1Var.k0) {
                    ondVar.setText(oo6.M0(tk1Var.Q0(), null));
                    return;
                }
                if (i == tk1Var.m0) {
                    ondVar.setText(oo6.M0(tk1Var.M0(), null));
                    return;
                }
                if (i == tk1Var.o0) {
                    ondVar.setText(oo6.M0(tk1Var.X0(), null));
                    return;
                } else {
                    if (i == 0) {
                        ondVar.setText("");
                        ondVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        hk1 hk1Var = (hk1) view;
        hk1Var.e = false;
        j4b j4bVar = hk1Var.a;
        hk1Var.setWillNotDraw(true);
        if (i == tk1Var.Y) {
            i6 = ((e) tk1Var).currentAccount;
            hk1Var.a(i6, tk1Var.f, true);
            j4bVar.l(oo6.M0(2131752234, null), false);
            if (tk1Var.b < tk1Var.getMessagesController().r4.l2.f()) {
                hk1Var.e(tk1Var.getMessagesController().r4.l2.f());
            } else {
                hk1Var.e(0);
            }
            hk1Var.c(tk1Var.n, false, false);
            return;
        }
        if (i == tk1Var.g0) {
            i5 = ((e) tk1Var).currentAccount;
            hk1Var.a(i5, tk1Var.s, false);
            j4bVar.l(oo6.M0(2131752248, null), false);
            boolean z = tk1Var.i0 >= 0;
            hk1Var.e = z;
            hk1Var.setWillNotDraw(!z);
            if (tk1Var.b < tk1Var.V0()) {
                hk1Var.e(tk1Var.V0());
            } else {
                hk1Var.e(0);
            }
            hk1Var.c(tk1Var.x, false, false);
            return;
        }
        if (i == tk1Var.j0) {
            i4 = ((e) tk1Var).currentAccount;
            hk1Var.a(i4, tk1Var.s, false);
            j4bVar.l(oo6.M0(tk1Var.S0(), null), false);
            if (tk1Var.b < tk1Var.R0()) {
                hk1Var.e(tk1Var.R0());
            } else {
                hk1Var.e(0);
            }
            hk1Var.c(cm3.f(tk1Var.H), cm3.A(tk1Var.H), false);
            return;
        }
        if (i != tk1Var.l0) {
            if (i == tk1Var.n0) {
                j4bVar.l(oo6.M0(tk1Var.Y0(), null), false);
                hk1Var.e(0);
                TLRPC.ChatFull P0 = tk1Var.getMessagesController().P0(-j);
                if (P0 == null || (stickerSet = P0.stickerset) == null) {
                    hk1Var.c(0L, false, false);
                    return;
                } else {
                    hk1Var.d(tk1Var.O0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) tk1Var).currentAccount;
        hk1Var.a(i3, tk1Var.s, false);
        j4bVar.l(oo6.M0(tk1Var.N0(), null), false);
        if (tk1Var.b < tk1Var.T0()) {
            hk1Var.e(tk1Var.T0());
        } else {
            hk1Var.e(0);
        }
        TLRPC.ChatFull P02 = tk1Var.getMessagesController().P0(-j);
        if (P02 == null || (stickerSet2 = P02.emojiset) == null) {
            hk1Var.c(0L, false, false);
        } else {
            hk1Var.c(tk1Var.P0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3;
        int i2;
        bqd bqdVar4;
        int i3;
        bqd bqdVar5;
        FrameLayout frameLayout;
        bqd bqdVar6;
        int i4;
        bqd bqdVar7;
        ww5 ww5Var;
        bqd bqdVar8;
        int i5;
        final byte b = 1;
        tk1 tk1Var = this.c;
        if (i == 0) {
            Activity parentActivity = tk1Var.getParentActivity();
            ww5Var = ((e) tk1Var).parentLayout;
            int U0 = tk1Var.U0();
            long j = tk1Var.a;
            bqdVar8 = ((e) tk1Var).resourceProvider;
            ftd ftdVar = new ftd(parentActivity, ww5Var, U0, j, bqdVar8);
            ftdVar.L = true;
            ftdVar.setImportantForAccessibility(4);
            ftdVar.y = tk1Var;
            Drawable drawable = tk1Var.L;
            i5 = ((e) tk1Var).currentAccount;
            Drawable e = n29.e(drawable, i5, tk1Var.J, tk1Var.N);
            tk1Var.L = e;
            ftdVar.setOverrideBackground(e);
            frameLayout = ftdVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = tk1Var.getParentActivity();
                i4 = ((e) tk1Var).currentAccount;
                bqdVar7 = ((e) tk1Var).resourceProvider;
                rk1 rk1Var = new rk1(i4, bqdVar7, parentActivity2);
                rk1Var.setWithRemovedStub(true);
                String h = ej2.h(tk1Var.J);
                if (h == null && tk1Var.J == null && tk1Var.K != null) {
                    h = "❌";
                }
                rk1Var.a(h, false);
                rk1Var.setGalleryWallpaper(tk1Var.K);
                rk1Var.setOnEmoticonSelected(new ege(this) { // from class: fk1
                    public final /* synthetic */ gk1 b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b3 = b2;
                        gk1 gk1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                tk1 tk1Var2 = gk1Var.c;
                                if (str == null) {
                                    tk1Var2.J = tk1Var2.K;
                                } else if (str.equals("❌")) {
                                    tk1Var2.J = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    tk1Var2.J = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    tk1Var2.J.settings.emoticon = str;
                                }
                                tk1Var2.m1(true);
                                tk1Var2.p1(true);
                                break;
                            default:
                                tk1 tk1Var3 = gk1Var.c;
                                tk1Var3.s = ((Integer) obj).intValue();
                                if (tk1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                    tk1Var3.H = null;
                                }
                                tk1Var3.m1(true);
                                tk1Var3.q1();
                                tk1Var3.o1(true);
                                break;
                        }
                    }
                });
                frameLayout = rk1Var;
            } else if (i == 5) {
                frameLayout = new ymd(tk1Var.getParentActivity(), tk1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = tk1Var.getParentActivity();
                    bqdVar6 = ((e) tk1Var).resourceProvider;
                    hk1 hk1Var = new hk1(parentActivity3);
                    hk1Var.e = false;
                    hk1Var.d = bqdVar6;
                    j4b j4bVar = new j4b(parentActivity3);
                    hk1Var.a = j4bVar;
                    j4bVar.setTextSize(16);
                    hrd.W(j4bVar, fqd.A6, bqdVar6);
                    hk1Var.addView(j4bVar, hyg.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    hk1Var.c = new nn(an.M(24.0f), 13, hk1Var, false);
                    frameLayout = hk1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = tk1Var.getParentActivity();
                    i3 = ((e) tk1Var).currentAccount;
                    bqdVar5 = ((e) tk1Var).resourceProvider;
                    kk1 kk1Var = new kk1(i3, bqdVar5, parentActivity4);
                    kk1Var.b.setOnItemClickListener(new k0(this, kk1Var, b3));
                    frameLayout = kk1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = tk1Var.getParentActivity();
                    i2 = ((e) tk1Var).currentAccount;
                    bqdVar4 = ((e) tk1Var).resourceProvider;
                    tj8 tj8Var = new tj8(0, i2, bqdVar4, parentActivity5);
                    tj8Var.setDivider(false);
                    tj8Var.setOnColorClick(new ege(this) { // from class: fk1
                        public final /* synthetic */ gk1 b;

                        {
                            this.b = this;
                        }

                        @Override // ege
                        public final void a(Object obj) {
                            byte b32 = b;
                            gk1 gk1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    tk1 tk1Var2 = gk1Var.c;
                                    if (str == null) {
                                        tk1Var2.J = tk1Var2.K;
                                    } else if (str.equals("❌")) {
                                        tk1Var2.J = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        tk1Var2.J = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        tk1Var2.J.settings.emoticon = str;
                                    }
                                    tk1Var2.m1(true);
                                    tk1Var2.p1(true);
                                    break;
                                default:
                                    tk1 tk1Var3 = gk1Var.c;
                                    tk1Var3.s = ((Integer) obj).intValue();
                                    if (tk1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                        tk1Var3.H = null;
                                    }
                                    tk1Var3.m1(true);
                                    tk1Var3.q1();
                                    tk1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = tj8Var;
                } else if (i == 1) {
                    FrameLayout mk1Var = new mk1(tk1Var, tk1Var.getParentActivity());
                    frameLayout = mk1Var;
                    if (tk1Var.d) {
                        mk1Var.setTag(-33024);
                        frameLayout = mk1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = tk1Var.getParentActivity();
                    bqdVar3 = ((e) tk1Var).resourceProvider;
                    frameLayout = new mr5(parentActivity6, bqdVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = tk1Var.getParentActivity();
                    bqdVar2 = ((e) tk1Var).resourceProvider;
                    frameLayout = new dj8(bqdVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = tk1Var.getParentActivity();
                    bqdVar = ((e) tk1Var).resourceProvider;
                    ht4 ht4Var = new ht4(parentActivity8, bqdVar);
                    ht4Var.setIsSingleCell(true);
                    ht4Var.setViewType(35);
                    frameLayout = ht4Var;
                } else {
                    frameLayout = new ond(tk1Var.getParentActivity());
                }
            }
        }
        return new zm9(frameLayout);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        View view = qo9Var.a;
        boolean z = view instanceof mk1;
        tk1 tk1Var = this.c;
        if (!z) {
            if (view instanceof ftd) {
                ((ftd) view).setOverrideBackground(tk1Var.L);
                return;
            } else {
                tk1.n1(view);
                return;
            }
        }
        lk1 lk1Var = ((mk1) view).b;
        TLRPC.EmojiStatus emojiStatus = tk1Var.H;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            lk1Var.c(mp7.a(emojiStatus), false);
            lk1Var.d(((TLRPC.TL_emojiStatusCollectible) tk1Var.H).pattern_document_id, true, false);
        } else {
            lk1Var.b(tk1Var.s, false);
            lk1Var.d(tk1Var.x, false, false);
        }
        lk1Var.e(cm3.f(tk1Var.H), cm3.A(tk1Var.H), false);
        lk1Var.setForum(tk1Var.d1());
        lk1Var.a(tk1Var.f);
    }
}
