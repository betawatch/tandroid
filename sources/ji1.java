// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ji1 extends t99 {
    public final /* synthetic */ wi1 c;

    public ji1(wi1 wi1Var) {
        this.c = wi1Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 5 || i == 6;
    }

    @Override // aa9
    public final int b() {
        return this.c.S;
    }

    @Override // aa9
    public final int d(int i) {
        wi1 wi1Var = this.c;
        if (i == wi1Var.T) {
            return 0;
        }
        if (i == wi1Var.X) {
            return 2;
        }
        if (i == wi1Var.a0) {
            return 1;
        }
        if (i == wi1Var.U) {
            return 3;
        }
        if (i == wi1Var.c0) {
            return 4;
        }
        if (i == wi1Var.V || i == wi1Var.d0 || i == wi1Var.g0 || i == wi1Var.i0 || i == wi1Var.k0) {
            return 6;
        }
        return (i == wi1Var.Y || i == wi1Var.f0) ? 5 : 7;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        wi1 wi1Var = this.c;
        long j = wi1Var.a;
        int i7 = xa9Var.f;
        View view = xa9Var.a;
        if (i7 == 1) {
            pi1 pi1Var = (pi1) view;
            t58 t58Var = pi1Var.a;
            oi1 oi1Var = pi1Var.b;
            i2 = ((e) wi1Var).currentAccount;
            t58Var.b(i2, wi1Var.s, false);
            oi1Var.b(wi1Var.s, false);
            oi1Var.d(wi1Var.x, false, false);
            oi1Var.setForum(wi1Var.V0());
            oi1Var.e(fh3.f(wi1Var.E), false, false);
            oi1Var.a(wi1Var.f);
            return;
        }
        if (i7 == 3) {
            ((ni1) view).a(wi1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((l68) view).a(wi1Var.s, false);
            return;
        }
        if (i7 == 5) {
            tnb tnbVar = (tnb) view;
            if (i == wi1Var.f0) {
                tnbVar.k(nd6.M0(2131752262, null), false);
                return;
            }
            tnbVar.k(nd6.M0(wi1Var.T0(), null), false);
            if (wi1Var.b < wi1Var.D0()) {
                tnbVar.j(wi1Var.D0());
                return;
            } else {
                tnbVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                job jobVar = (job) view;
                jobVar.setFixedSize(0);
                if (i == wi1Var.b0) {
                    jobVar.setFixedSize(12);
                    jobVar.setText("");
                    return;
                }
                if (i == wi1Var.W) {
                    jobVar.setText(nd6.M0(2131752244, null));
                    return;
                }
                if (i == wi1Var.Z) {
                    jobVar.setText(nd6.M0(wi1Var.R0(), null));
                    return;
                }
                if (i == wi1Var.e0) {
                    jobVar.setText(nd6.M0(wi1Var.O0(), null));
                    return;
                }
                if (i == wi1Var.h0) {
                    jobVar.setText(nd6.M0(wi1Var.I0(), null));
                    return;
                }
                if (i == wi1Var.j0) {
                    jobVar.setText(nd6.M0(wi1Var.E0(), null));
                    return;
                }
                if (i == wi1Var.l0) {
                    jobVar.setText(nd6.M0(wi1Var.P0(), null));
                    return;
                } else {
                    if (i == 0) {
                        jobVar.setText("");
                        jobVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ki1 ki1Var = (ki1) view;
        ki1Var.e = false;
        yoa yoaVar = ki1Var.a;
        ki1Var.setWillNotDraw(true);
        if (i == wi1Var.V) {
            i6 = ((e) wi1Var).currentAccount;
            ki1Var.a(i6, wi1Var.f, true);
            yoaVar.l(nd6.M0(2131752243, null), false);
            if (wi1Var.b < wi1Var.getMessagesController().m4.d2.f()) {
                ki1Var.e(wi1Var.getMessagesController().m4.d2.f());
            } else {
                ki1Var.e(0);
            }
            ki1Var.c(wi1Var.n, false, false);
            return;
        }
        if (i == wi1Var.d0) {
            i5 = ((e) wi1Var).currentAccount;
            ki1Var.a(i5, wi1Var.s, false);
            yoaVar.l(nd6.M0(2131752257, null), false);
            boolean z = wi1Var.f0 >= 0;
            ki1Var.e = z;
            ki1Var.setWillNotDraw(!z);
            if (wi1Var.b < wi1Var.N0()) {
                ki1Var.e(wi1Var.N0());
            } else {
                ki1Var.e(0);
            }
            ki1Var.c(wi1Var.x, false, false);
            return;
        }
        if (i == wi1Var.g0) {
            i4 = ((e) wi1Var).currentAccount;
            ki1Var.a(i4, wi1Var.s, false);
            yoaVar.l(nd6.M0(wi1Var.K0(), null), false);
            if (wi1Var.b < wi1Var.J0()) {
                ki1Var.e(wi1Var.J0());
            } else {
                ki1Var.e(0);
            }
            ki1Var.c(fh3.f(wi1Var.E), fh3.A(wi1Var.E), false);
            return;
        }
        if (i != wi1Var.i0) {
            if (i == wi1Var.k0) {
                yoaVar.l(nd6.M0(wi1Var.Q0(), null), false);
                ki1Var.e(0);
                TLRPC.ChatFull O0 = wi1Var.getMessagesController().O0(-j);
                if (O0 == null || (stickerSet = O0.stickerset) == null) {
                    ki1Var.c(0L, false, false);
                    return;
                } else {
                    ki1Var.d(wi1Var.G0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) wi1Var).currentAccount;
        ki1Var.a(i3, wi1Var.s, false);
        yoaVar.l(nd6.M0(wi1Var.F0(), null), false);
        if (wi1Var.b < wi1Var.L0()) {
            ki1Var.e(wi1Var.L0());
        } else {
            ki1Var.e(0);
        }
        TLRPC.ChatFull O02 = wi1Var.getMessagesController().O0(-j);
        if (O02 == null || (stickerSet2 = O02.emojiset) == null) {
            ki1Var.c(0L, false, false);
        } else {
            ki1Var.c(wi1Var.H0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        int i2;
        wqb wqbVar4;
        int i3;
        wqb wqbVar5;
        FrameLayout frameLayout;
        wqb wqbVar6;
        int i4;
        wqb wqbVar7;
        qm5 qm5Var;
        wqb wqbVar8;
        int i5;
        final byte b = 1;
        wi1 wi1Var = this.c;
        if (i == 0) {
            Activity parentActivity = wi1Var.getParentActivity();
            qm5Var = ((e) wi1Var).parentLayout;
            int M0 = wi1Var.M0();
            long j = wi1Var.a;
            wqbVar8 = ((e) wi1Var).resourceProvider;
            vtb vtbVar = new vtb(parentActivity, qm5Var, M0, j, wqbVar8);
            vtbVar.G = true;
            vtbVar.setImportantForAccessibility(4);
            vtbVar.x = wi1Var;
            Drawable drawable = wi1Var.I;
            i5 = ((e) wi1Var).currentAccount;
            Drawable e = ap8.e(drawable, i5, wi1Var.G, wi1Var.K);
            wi1Var.I = e;
            vtbVar.setOverrideBackground(e);
            frameLayout = vtbVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = wi1Var.getParentActivity();
                i4 = ((e) wi1Var).currentAccount;
                wqbVar7 = ((e) wi1Var).resourceProvider;
                ui1 ui1Var = new ui1(i4, wqbVar7, parentActivity2);
                ui1Var.setWithRemovedStub(true);
                String h = gg2.h(wi1Var.G);
                if (h == null && wi1Var.G == null && wi1Var.H != null) {
                    h = "❌";
                }
                ui1Var.a(h, false);
                ui1Var.setGalleryWallpaper(wi1Var.H);
                ui1Var.setOnEmoticonSelected(new rfc(this) { // from class: ii1
                    public final /* synthetic */ ji1 b;

                    {
                        this.b = this;
                    }

                    @Override // rfc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        ji1 ji1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                wi1 wi1Var2 = ji1Var.c;
                                if (str == null) {
                                    wi1Var2.G = wi1Var2.H;
                                } else if (str.equals("❌")) {
                                    wi1Var2.G = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    wi1Var2.G = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    wi1Var2.G.settings.emoticon = str;
                                }
                                wi1Var2.e1(true);
                                wi1Var2.h1(true);
                                break;
                            default:
                                wi1 wi1Var3 = ji1Var.c;
                                wi1Var3.s = ((Integer) obj).intValue();
                                if (wi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                    wi1Var3.E = null;
                                }
                                wi1Var3.e1(true);
                                wi1Var3.i1();
                                wi1Var3.g1(true);
                                break;
                        }
                    }
                });
                frameLayout = ui1Var;
            } else if (i == 5) {
                frameLayout = new tnb(wi1Var.getParentActivity(), wi1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = wi1Var.getParentActivity();
                    wqbVar6 = ((e) wi1Var).resourceProvider;
                    ki1 ki1Var = new ki1(parentActivity3);
                    ki1Var.e = false;
                    ki1Var.d = wqbVar6;
                    yoa yoaVar = new yoa(parentActivity3);
                    ki1Var.a = yoaVar;
                    yoaVar.setTextSize(16);
                    asb.W(yoaVar, brb.G6, wqbVar6);
                    ki1Var.addView(yoaVar, dve.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    ki1Var.c = new um(hm.L(24.0f), 13, ki1Var, false);
                    frameLayout = ki1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = wi1Var.getParentActivity();
                    i3 = ((e) wi1Var).currentAccount;
                    wqbVar5 = ((e) wi1Var).resourceProvider;
                    ni1 ni1Var = new ni1(i3, wqbVar5, parentActivity4);
                    ni1Var.b.setOnItemClickListener(new l0(this, ni1Var, b3));
                    frameLayout = ni1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = wi1Var.getParentActivity();
                    i2 = ((e) wi1Var).currentAccount;
                    wqbVar4 = ((e) wi1Var).resourceProvider;
                    l68 l68Var = new l68(0, i2, wqbVar4, parentActivity5);
                    l68Var.setDivider(false);
                    l68Var.setOnColorClick(new rfc(this) { // from class: ii1
                        public final /* synthetic */ ji1 b;

                        {
                            this.b = this;
                        }

                        @Override // rfc
                        public final void a(Object obj) {
                            byte b32 = b;
                            ji1 ji1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    wi1 wi1Var2 = ji1Var.c;
                                    if (str == null) {
                                        wi1Var2.G = wi1Var2.H;
                                    } else if (str.equals("❌")) {
                                        wi1Var2.G = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        wi1Var2.G = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        wi1Var2.G.settings.emoticon = str;
                                    }
                                    wi1Var2.e1(true);
                                    wi1Var2.h1(true);
                                    break;
                                default:
                                    wi1 wi1Var3 = ji1Var.c;
                                    wi1Var3.s = ((Integer) obj).intValue();
                                    if (wi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                        wi1Var3.E = null;
                                    }
                                    wi1Var3.e1(true);
                                    wi1Var3.i1();
                                    wi1Var3.g1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = l68Var;
                } else if (i == 1) {
                    FrameLayout pi1Var = new pi1(wi1Var, wi1Var.getParentActivity());
                    frameLayout = pi1Var;
                    if (wi1Var.d) {
                        pi1Var.setTag(-33024);
                        frameLayout = pi1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = wi1Var.getParentActivity();
                    wqbVar3 = ((e) wi1Var).resourceProvider;
                    frameLayout = new fh5(parentActivity6, wqbVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = wi1Var.getParentActivity();
                    wqbVar2 = ((e) wi1Var).resourceProvider;
                    frameLayout = new v58(wqbVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = wi1Var.getParentActivity();
                    wqbVar = ((e) wi1Var).resourceProvider;
                    xl4 xl4Var = new xl4(parentActivity8, wqbVar);
                    xl4Var.setIsSingleCell(true);
                    xl4Var.setViewType(35);
                    frameLayout = xl4Var;
                } else {
                    frameLayout = new job(wi1Var.getParentActivity());
                }
            }
        }
        return new e99(frameLayout);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        boolean z = view instanceof pi1;
        wi1 wi1Var = this.c;
        if (!z) {
            if (view instanceof vtb) {
                ((vtb) view).setOverrideBackground(wi1Var.I);
                return;
            } else {
                wi1.f1(view);
                return;
            }
        }
        oi1 oi1Var = ((pi1) view).b;
        TLRPC.EmojiStatus emojiStatus = wi1Var.E;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            oi1Var.c(oe7.a(emojiStatus), false);
            oi1Var.d(((TLRPC.TL_emojiStatusCollectible) wi1Var.E).pattern_document_id, true, false);
        } else {
            oi1Var.b(wi1Var.s, false);
            oi1Var.d(wi1Var.x, false, false);
        }
        oi1Var.e(fh3.f(wi1Var.E), fh3.A(wi1Var.E), false);
        oi1Var.setForum(wi1Var.V0());
        oi1Var.a(wi1Var.f);
    }
}
