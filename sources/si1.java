// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class si1 extends xe9 {
    public final /* synthetic */ fj1 c;

    public si1(fj1 fj1Var) {
        this.c = fj1Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 5 || i == 6;
    }

    @Override // df9
    public final int b() {
        return this.c.S;
    }

    @Override // df9
    public final int d(int i) {
        fj1 fj1Var = this.c;
        if (i == fj1Var.T) {
            return 0;
        }
        if (i == fj1Var.X) {
            return 2;
        }
        if (i == fj1Var.a0) {
            return 1;
        }
        if (i == fj1Var.U) {
            return 3;
        }
        if (i == fj1Var.c0) {
            return 4;
        }
        if (i == fj1Var.V || i == fj1Var.d0 || i == fj1Var.g0 || i == fj1Var.i0 || i == fj1Var.k0) {
            return 6;
        }
        return (i == fj1Var.Y || i == fj1Var.f0) ? 5 : 7;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        fj1 fj1Var = this.c;
        long j = fj1Var.a;
        int i7 = zf9Var.f;
        View view = zf9Var.a;
        if (i7 == 1) {
            yi1 yi1Var = (yi1) view;
            wa8 wa8Var = yi1Var.a;
            xi1 xi1Var = yi1Var.b;
            i2 = ((e) fj1Var).currentAccount;
            wa8Var.b(i2, fj1Var.s, false);
            xi1Var.b(fj1Var.s, false);
            xi1Var.d(fj1Var.x, false, false);
            xi1Var.setForum(fj1Var.W0());
            xi1Var.e(fi3.f(fj1Var.E), false, false);
            xi1Var.a(fj1Var.f);
            return;
        }
        if (i7 == 3) {
            ((wi1) view).a(fj1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((ob8) view).a(fj1Var.s, false);
            return;
        }
        if (i7 == 5) {
            btb btbVar = (btb) view;
            if (i == fj1Var.f0) {
                btbVar.k(jh6.M0(2131752288, null), false);
                return;
            }
            btbVar.k(jh6.M0(fj1Var.U0(), null), false);
            if (fj1Var.b < fj1Var.E0()) {
                btbVar.j(fj1Var.E0());
                return;
            } else {
                btbVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                rtb rtbVar = (rtb) view;
                rtbVar.setFixedSize(0);
                if (i == fj1Var.b0) {
                    rtbVar.setFixedSize(12);
                    rtbVar.setText("");
                    return;
                }
                if (i == fj1Var.W) {
                    rtbVar.setText(jh6.M0(2131752270, null));
                    return;
                }
                if (i == fj1Var.Z) {
                    rtbVar.setText(jh6.M0(fj1Var.S0(), null));
                    return;
                }
                if (i == fj1Var.e0) {
                    rtbVar.setText(jh6.M0(fj1Var.P0(), null));
                    return;
                }
                if (i == fj1Var.h0) {
                    rtbVar.setText(jh6.M0(fj1Var.J0(), null));
                    return;
                }
                if (i == fj1Var.j0) {
                    rtbVar.setText(jh6.M0(fj1Var.F0(), null));
                    return;
                }
                if (i == fj1Var.l0) {
                    rtbVar.setText(jh6.M0(fj1Var.Q0(), null));
                    return;
                } else {
                    if (i == 0) {
                        rtbVar.setText("");
                        rtbVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ti1 ti1Var = (ti1) view;
        ti1Var.e = false;
        kua kuaVar = ti1Var.a;
        ti1Var.setWillNotDraw(true);
        if (i == fj1Var.V) {
            i6 = ((e) fj1Var).currentAccount;
            ti1Var.a(i6, fj1Var.f, true);
            kuaVar.l(jh6.M0(2131752269, null), false);
            if (fj1Var.b < fj1Var.getMessagesController().n4.f2.f()) {
                ti1Var.e(fj1Var.getMessagesController().n4.f2.f());
            } else {
                ti1Var.e(0);
            }
            ti1Var.c(fj1Var.n, false, false);
            return;
        }
        if (i == fj1Var.d0) {
            i5 = ((e) fj1Var).currentAccount;
            ti1Var.a(i5, fj1Var.s, false);
            kuaVar.l(jh6.M0(2131752283, null), false);
            boolean z = fj1Var.f0 >= 0;
            ti1Var.e = z;
            ti1Var.setWillNotDraw(!z);
            if (fj1Var.b < fj1Var.O0()) {
                ti1Var.e(fj1Var.O0());
            } else {
                ti1Var.e(0);
            }
            ti1Var.c(fj1Var.x, false, false);
            return;
        }
        if (i == fj1Var.g0) {
            i4 = ((e) fj1Var).currentAccount;
            ti1Var.a(i4, fj1Var.s, false);
            kuaVar.l(jh6.M0(fj1Var.L0(), null), false);
            if (fj1Var.b < fj1Var.K0()) {
                ti1Var.e(fj1Var.K0());
            } else {
                ti1Var.e(0);
            }
            ti1Var.c(fi3.f(fj1Var.E), fi3.A(fj1Var.E), false);
            return;
        }
        if (i != fj1Var.i0) {
            if (i == fj1Var.k0) {
                kuaVar.l(jh6.M0(fj1Var.R0(), null), false);
                ti1Var.e(0);
                TLRPC.ChatFull N0 = fj1Var.getMessagesController().N0(-j);
                if (N0 == null || (stickerSet = N0.stickerset) == null) {
                    ti1Var.c(0L, false, false);
                    return;
                } else {
                    ti1Var.d(fj1Var.H0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) fj1Var).currentAccount;
        ti1Var.a(i3, fj1Var.s, false);
        kuaVar.l(jh6.M0(fj1Var.G0(), null), false);
        if (fj1Var.b < fj1Var.M0()) {
            ti1Var.e(fj1Var.M0());
        } else {
            ti1Var.e(0);
        }
        TLRPC.ChatFull N02 = fj1Var.getMessagesController().N0(-j);
        if (N02 == null || (stickerSet2 = N02.emojiset) == null) {
            ti1Var.c(0L, false, false);
        } else {
            ti1Var.c(fj1Var.I0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        int i2;
        ewb ewbVar4;
        int i3;
        ewb ewbVar5;
        FrameLayout frameLayout;
        ewb ewbVar6;
        int i4;
        ewb ewbVar7;
        iq5 iq5Var;
        ewb ewbVar8;
        int i5;
        final byte b = 1;
        fj1 fj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = fj1Var.getParentActivity();
            iq5Var = ((e) fj1Var).parentLayout;
            int N0 = fj1Var.N0();
            long j = fj1Var.a;
            ewbVar8 = ((e) fj1Var).resourceProvider;
            czb czbVar = new czb(parentActivity, iq5Var, N0, j, ewbVar8);
            czbVar.G = true;
            czbVar.setImportantForAccessibility(4);
            czbVar.x = fj1Var;
            Drawable drawable = fj1Var.I;
            i5 = ((e) fj1Var).currentAccount;
            Drawable e = gu8.e(drawable, i5, fj1Var.G, fj1Var.K);
            fj1Var.I = e;
            czbVar.setOverrideBackground(e);
            frameLayout = czbVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = fj1Var.getParentActivity();
                i4 = ((e) fj1Var).currentAccount;
                ewbVar7 = ((e) fj1Var).resourceProvider;
                dj1 dj1Var = new dj1(i4, ewbVar7, parentActivity2);
                dj1Var.setWithRemovedStub(true);
                String h = yg2.h(fj1Var.G);
                if (h == null && fj1Var.G == null && fj1Var.H != null) {
                    h = "❌";
                }
                dj1Var.a(h, false);
                dj1Var.setGalleryWallpaper(fj1Var.H);
                dj1Var.setOnEmoticonSelected(new xkc(this) { // from class: ri1
                    public final /* synthetic */ si1 b;

                    {
                        this.b = this;
                    }

                    @Override // xkc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        si1 si1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                fj1 fj1Var2 = si1Var.c;
                                if (str == null) {
                                    fj1Var2.G = fj1Var2.H;
                                } else if (str.equals("❌")) {
                                    fj1Var2.G = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    fj1Var2.G = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    fj1Var2.G.settings.emoticon = str;
                                }
                                fj1Var2.f1(true);
                                fj1Var2.i1(true);
                                break;
                            default:
                                fj1 fj1Var3 = si1Var.c;
                                fj1Var3.s = ((Integer) obj).intValue();
                                if (fj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                    fj1Var3.E = null;
                                }
                                fj1Var3.f1(true);
                                fj1Var3.j1();
                                fj1Var3.h1(true);
                                break;
                        }
                    }
                });
                frameLayout = dj1Var;
            } else if (i == 5) {
                frameLayout = new btb(fj1Var.getParentActivity(), fj1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = fj1Var.getParentActivity();
                    ewbVar6 = ((e) fj1Var).resourceProvider;
                    ti1 ti1Var = new ti1(parentActivity3);
                    ti1Var.e = false;
                    ti1Var.d = ewbVar6;
                    kua kuaVar = new kua(parentActivity3);
                    ti1Var.a = kuaVar;
                    kuaVar.setTextSize(16);
                    hxb.W(kuaVar, jwb.G6, ewbVar6);
                    ti1Var.addView(kuaVar, b1f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    ti1Var.c = new nm(am.M(24.0f), 13, ti1Var, false);
                    frameLayout = ti1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = fj1Var.getParentActivity();
                    i3 = ((e) fj1Var).currentAccount;
                    ewbVar5 = ((e) fj1Var).resourceProvider;
                    wi1 wi1Var = new wi1(i3, ewbVar5, parentActivity4);
                    wi1Var.b.setOnItemClickListener(new l0(this, wi1Var, b3));
                    frameLayout = wi1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = fj1Var.getParentActivity();
                    i2 = ((e) fj1Var).currentAccount;
                    ewbVar4 = ((e) fj1Var).resourceProvider;
                    ob8 ob8Var = new ob8(0, i2, ewbVar4, parentActivity5);
                    ob8Var.setDivider(false);
                    ob8Var.setOnColorClick(new xkc(this) { // from class: ri1
                        public final /* synthetic */ si1 b;

                        {
                            this.b = this;
                        }

                        @Override // xkc
                        public final void a(Object obj) {
                            byte b32 = b;
                            si1 si1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    fj1 fj1Var2 = si1Var.c;
                                    if (str == null) {
                                        fj1Var2.G = fj1Var2.H;
                                    } else if (str.equals("❌")) {
                                        fj1Var2.G = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        fj1Var2.G = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        fj1Var2.G.settings.emoticon = str;
                                    }
                                    fj1Var2.f1(true);
                                    fj1Var2.i1(true);
                                    break;
                                default:
                                    fj1 fj1Var3 = si1Var.c;
                                    fj1Var3.s = ((Integer) obj).intValue();
                                    if (fj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                        fj1Var3.E = null;
                                    }
                                    fj1Var3.f1(true);
                                    fj1Var3.j1();
                                    fj1Var3.h1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = ob8Var;
                } else if (i == 1) {
                    FrameLayout yi1Var = new yi1(fj1Var, fj1Var.getParentActivity());
                    frameLayout = yi1Var;
                    if (fj1Var.d) {
                        yi1Var.setTag(-33024);
                        frameLayout = yi1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = fj1Var.getParentActivity();
                    ewbVar3 = ((e) fj1Var).resourceProvider;
                    frameLayout = new yk5(parentActivity6, ewbVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = fj1Var.getParentActivity();
                    ewbVar2 = ((e) fj1Var).resourceProvider;
                    frameLayout = new ya8(ewbVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = fj1Var.getParentActivity();
                    ewbVar = ((e) fj1Var).resourceProvider;
                    ao4 ao4Var = new ao4(parentActivity8, ewbVar);
                    ao4Var.setIsSingleCell(true);
                    ao4Var.setViewType(35);
                    frameLayout = ao4Var;
                } else {
                    frameLayout = new rtb(fj1Var.getParentActivity());
                }
            }
        }
        return new ie9(frameLayout);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        boolean z = view instanceof yi1;
        fj1 fj1Var = this.c;
        if (!z) {
            if (view instanceof czb) {
                ((czb) view).setOverrideBackground(fj1Var.I);
                return;
            } else {
                fj1.g1(view);
                return;
            }
        }
        xi1 xi1Var = ((yi1) view).b;
        TLRPC.EmojiStatus emojiStatus = fj1Var.E;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            xi1Var.c(ai7.a(emojiStatus), false);
            xi1Var.d(((TLRPC.TL_emojiStatusCollectible) fj1Var.E).pattern_document_id, true, false);
        } else {
            xi1Var.b(fj1Var.s, false);
            xi1Var.d(fj1Var.x, false, false);
        }
        xi1Var.e(fi3.f(fj1Var.E), fi3.A(fj1Var.E), false);
        xi1Var.setForum(fj1Var.W0());
        xi1Var.a(fj1Var.f);
    }
}
