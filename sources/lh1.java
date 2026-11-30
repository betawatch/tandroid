// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lh1 extends k99 {
    public final /* synthetic */ yh1 c;

    public lh1(yh1 yh1Var) {
        this.c = yh1Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 5 || i == 6;
    }

    @Override // r99
    public final int b() {
        return this.c.S;
    }

    @Override // r99
    public final int d(int i) {
        yh1 yh1Var = this.c;
        if (i == yh1Var.T) {
            return 0;
        }
        if (i == yh1Var.X) {
            return 2;
        }
        if (i == yh1Var.a0) {
            return 1;
        }
        if (i == yh1Var.U) {
            return 3;
        }
        if (i == yh1Var.c0) {
            return 4;
        }
        if (i == yh1Var.V || i == yh1Var.d0 || i == yh1Var.g0 || i == yh1Var.i0 || i == yh1Var.k0) {
            return 6;
        }
        return (i == yh1Var.Y || i == yh1Var.f0) ? 5 : 7;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        yh1 yh1Var = this.c;
        long j = yh1Var.a;
        int i7 = na9Var.f;
        View view = na9Var.a;
        if (i7 == 1) {
            rh1 rh1Var = (rh1) view;
            k58 k58Var = rh1Var.a;
            qh1 qh1Var = rh1Var.b;
            i2 = ((e) yh1Var).currentAccount;
            k58Var.b(i2, yh1Var.s, false);
            qh1Var.b(yh1Var.s, false);
            qh1Var.d(yh1Var.x, false, false);
            qh1Var.setForum(yh1Var.U0());
            qh1Var.e(fg3.f(yh1Var.E), false, false);
            qh1Var.a(yh1Var.f);
            return;
        }
        if (i7 == 3) {
            ((ph1) view).a(yh1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((c68) view).a(yh1Var.s, false);
            return;
        }
        if (i7 == 5) {
            hnb hnbVar = (hnb) view;
            if (i == yh1Var.f0) {
                hnbVar.k(sc6.M0(2131752286, null), false);
                return;
            }
            hnbVar.k(sc6.M0(yh1Var.S0(), null), false);
            if (yh1Var.b < yh1Var.C0()) {
                hnbVar.j(yh1Var.C0());
                return;
            } else {
                hnbVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                xnb xnbVar = (xnb) view;
                xnbVar.setFixedSize(0);
                if (i == yh1Var.b0) {
                    xnbVar.setFixedSize(12);
                    xnbVar.setText("");
                    return;
                }
                if (i == yh1Var.W) {
                    xnbVar.setText(sc6.M0(2131752268, null));
                    return;
                }
                if (i == yh1Var.Z) {
                    xnbVar.setText(sc6.M0(yh1Var.Q0(), null));
                    return;
                }
                if (i == yh1Var.e0) {
                    xnbVar.setText(sc6.M0(yh1Var.N0(), null));
                    return;
                }
                if (i == yh1Var.h0) {
                    xnbVar.setText(sc6.M0(yh1Var.H0(), null));
                    return;
                }
                if (i == yh1Var.j0) {
                    xnbVar.setText(sc6.M0(yh1Var.D0(), null));
                    return;
                }
                if (i == yh1Var.l0) {
                    xnbVar.setText(sc6.M0(yh1Var.O0(), null));
                    return;
                } else {
                    if (i == 0) {
                        xnbVar.setText("");
                        xnbVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        mh1 mh1Var = (mh1) view;
        mh1Var.e = false;
        qoa qoaVar = mh1Var.a;
        mh1Var.setWillNotDraw(true);
        if (i == yh1Var.V) {
            i6 = ((e) yh1Var).currentAccount;
            mh1Var.a(i6, yh1Var.f, true);
            qoaVar.l(sc6.M0(2131752267, null), false);
            if (yh1Var.b < yh1Var.getMessagesController().l4.d2.f()) {
                mh1Var.e(yh1Var.getMessagesController().l4.d2.f());
            } else {
                mh1Var.e(0);
            }
            mh1Var.c(yh1Var.n, false, false);
            return;
        }
        if (i == yh1Var.d0) {
            i5 = ((e) yh1Var).currentAccount;
            mh1Var.a(i5, yh1Var.s, false);
            qoaVar.l(sc6.M0(2131752281, null), false);
            boolean z = yh1Var.f0 >= 0;
            mh1Var.e = z;
            mh1Var.setWillNotDraw(!z);
            if (yh1Var.b < yh1Var.M0()) {
                mh1Var.e(yh1Var.M0());
            } else {
                mh1Var.e(0);
            }
            mh1Var.c(yh1Var.x, false, false);
            return;
        }
        if (i == yh1Var.g0) {
            i4 = ((e) yh1Var).currentAccount;
            mh1Var.a(i4, yh1Var.s, false);
            qoaVar.l(sc6.M0(yh1Var.J0(), null), false);
            if (yh1Var.b < yh1Var.I0()) {
                mh1Var.e(yh1Var.I0());
            } else {
                mh1Var.e(0);
            }
            mh1Var.c(fg3.f(yh1Var.E), fg3.A(yh1Var.E), false);
            return;
        }
        if (i != yh1Var.i0) {
            if (i == yh1Var.k0) {
                qoaVar.l(sc6.M0(yh1Var.P0(), null), false);
                mh1Var.e(0);
                TLRPC.ChatFull N0 = yh1Var.getMessagesController().N0(-j);
                if (N0 == null || (stickerSet = N0.stickerset) == null) {
                    mh1Var.c(0L, false, false);
                    return;
                } else {
                    mh1Var.d(yh1Var.F0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) yh1Var).currentAccount;
        mh1Var.a(i3, yh1Var.s, false);
        qoaVar.l(sc6.M0(yh1Var.E0(), null), false);
        if (yh1Var.b < yh1Var.K0()) {
            mh1Var.e(yh1Var.K0());
        } else {
            mh1Var.e(0);
        }
        TLRPC.ChatFull N02 = yh1Var.getMessagesController().N0(-j);
        if (N02 == null || (stickerSet2 = N02.emojiset) == null) {
            mh1Var.c(0L, false, false);
        } else {
            mh1Var.c(yh1Var.G0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        int i2;
        kqb kqbVar4;
        int i3;
        kqb kqbVar5;
        FrameLayout frameLayout;
        kqb kqbVar6;
        int i4;
        kqb kqbVar7;
        vl5 vl5Var;
        kqb kqbVar8;
        int i5;
        final byte b = 1;
        yh1 yh1Var = this.c;
        if (i == 0) {
            Activity parentActivity = yh1Var.getParentActivity();
            vl5Var = ((e) yh1Var).parentLayout;
            int L0 = yh1Var.L0();
            long j = yh1Var.a;
            kqbVar8 = ((e) yh1Var).resourceProvider;
            itb itbVar = new itb(parentActivity, vl5Var, L0, j, kqbVar8);
            itbVar.G = true;
            itbVar.setImportantForAccessibility(4);
            itbVar.x = yh1Var;
            Drawable drawable = yh1Var.I;
            i5 = ((e) yh1Var).currentAccount;
            Drawable e = ro8.e(drawable, i5, yh1Var.G, yh1Var.K);
            yh1Var.I = e;
            itbVar.setOverrideBackground(e);
            frameLayout = itbVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = yh1Var.getParentActivity();
                i4 = ((e) yh1Var).currentAccount;
                kqbVar7 = ((e) yh1Var).resourceProvider;
                wh1 wh1Var = new wh1(i4, kqbVar7, parentActivity2);
                wh1Var.setWithRemovedStub(true);
                String h = jf2.h(yh1Var.G);
                if (h == null && yh1Var.G == null && yh1Var.H != null) {
                    h = "❌";
                }
                wh1Var.a(h, false);
                wh1Var.setGalleryWallpaper(yh1Var.H);
                wh1Var.setOnEmoticonSelected(new gfc(this) { // from class: kh1
                    public final /* synthetic */ lh1 b;

                    {
                        this.b = this;
                    }

                    @Override // gfc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        lh1 lh1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                yh1 yh1Var2 = lh1Var.c;
                                if (str == null) {
                                    yh1Var2.G = yh1Var2.H;
                                } else if (str.equals("❌")) {
                                    yh1Var2.G = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    yh1Var2.G = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    yh1Var2.G.settings.emoticon = str;
                                }
                                yh1Var2.d1(true);
                                yh1Var2.g1(true);
                                break;
                            default:
                                yh1 yh1Var3 = lh1Var.c;
                                yh1Var3.s = ((Integer) obj).intValue();
                                if (yh1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                    yh1Var3.E = null;
                                }
                                yh1Var3.d1(true);
                                yh1Var3.h1();
                                yh1Var3.f1(true);
                                break;
                        }
                    }
                });
                frameLayout = wh1Var;
            } else if (i == 5) {
                frameLayout = new hnb(yh1Var.getParentActivity(), yh1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = yh1Var.getParentActivity();
                    kqbVar6 = ((e) yh1Var).resourceProvider;
                    mh1 mh1Var = new mh1(parentActivity3);
                    mh1Var.e = false;
                    mh1Var.d = kqbVar6;
                    qoa qoaVar = new qoa(parentActivity3);
                    mh1Var.a = qoaVar;
                    qoaVar.setTextSize(16);
                    nrb.W(qoaVar, pqb.G6, kqbVar6);
                    mh1Var.addView(qoaVar, que.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    mh1Var.c = new tl(gl.M(24.0f), 13, mh1Var, false);
                    frameLayout = mh1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = yh1Var.getParentActivity();
                    i3 = ((e) yh1Var).currentAccount;
                    kqbVar5 = ((e) yh1Var).resourceProvider;
                    ph1 ph1Var = new ph1(i3, kqbVar5, parentActivity4);
                    ph1Var.b.setOnItemClickListener(new l0(this, ph1Var, b3));
                    frameLayout = ph1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = yh1Var.getParentActivity();
                    i2 = ((e) yh1Var).currentAccount;
                    kqbVar4 = ((e) yh1Var).resourceProvider;
                    c68 c68Var = new c68(0, i2, kqbVar4, parentActivity5);
                    c68Var.setDivider(false);
                    c68Var.setOnColorClick(new gfc(this) { // from class: kh1
                        public final /* synthetic */ lh1 b;

                        {
                            this.b = this;
                        }

                        @Override // gfc
                        public final void a(Object obj) {
                            byte b32 = b;
                            lh1 lh1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    yh1 yh1Var2 = lh1Var.c;
                                    if (str == null) {
                                        yh1Var2.G = yh1Var2.H;
                                    } else if (str.equals("❌")) {
                                        yh1Var2.G = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        yh1Var2.G = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        yh1Var2.G.settings.emoticon = str;
                                    }
                                    yh1Var2.d1(true);
                                    yh1Var2.g1(true);
                                    break;
                                default:
                                    yh1 yh1Var3 = lh1Var.c;
                                    yh1Var3.s = ((Integer) obj).intValue();
                                    if (yh1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                        yh1Var3.E = null;
                                    }
                                    yh1Var3.d1(true);
                                    yh1Var3.h1();
                                    yh1Var3.f1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = c68Var;
                } else if (i == 1) {
                    FrameLayout rh1Var = new rh1(yh1Var, yh1Var.getParentActivity());
                    frameLayout = rh1Var;
                    if (yh1Var.d) {
                        rh1Var.setTag(-33024);
                        frameLayout = rh1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = yh1Var.getParentActivity();
                    kqbVar3 = ((e) yh1Var).resourceProvider;
                    frameLayout = new kg5(parentActivity6, kqbVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = yh1Var.getParentActivity();
                    kqbVar2 = ((e) yh1Var).resourceProvider;
                    frameLayout = new m58(kqbVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = yh1Var.getParentActivity();
                    kqbVar = ((e) yh1Var).resourceProvider;
                    pl4 pl4Var = new pl4(parentActivity8, kqbVar);
                    pl4Var.setIsSingleCell(true);
                    pl4Var.setViewType(35);
                    frameLayout = pl4Var;
                } else {
                    frameLayout = new xnb(yh1Var.getParentActivity());
                }
            }
        }
        return new v89(frameLayout);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        boolean z = view instanceof rh1;
        yh1 yh1Var = this.c;
        if (!z) {
            if (view instanceof itb) {
                ((itb) view).setOverrideBackground(yh1Var.I);
                return;
            } else {
                yh1.e1(view);
                return;
            }
        }
        qh1 qh1Var = ((rh1) view).b;
        TLRPC.EmojiStatus emojiStatus = yh1Var.E;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            qh1Var.c(sd7.a(emojiStatus), false);
            qh1Var.d(((TLRPC.TL_emojiStatusCollectible) yh1Var.E).pattern_document_id, true, false);
        } else {
            qh1Var.b(yh1Var.s, false);
            qh1Var.d(yh1Var.x, false, false);
        }
        qh1Var.e(fg3.f(yh1Var.E), fg3.A(yh1Var.E), false);
        qh1Var.setForum(yh1Var.U0());
        qh1Var.a(yh1Var.f);
    }
}
