// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pj1 extends an9 {
    public final /* synthetic */ ck1 c;

    public pj1(ck1 ck1Var) {
        this.c = ck1Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 5 || i == 6;
    }

    @Override // gn9
    public final int b() {
        return this.c.V;
    }

    @Override // gn9
    public final int d(int i) {
        ck1 ck1Var = this.c;
        if (i == ck1Var.W) {
            return 0;
        }
        if (i == ck1Var.a0) {
            return 2;
        }
        if (i == ck1Var.d0) {
            return 1;
        }
        if (i == ck1Var.X) {
            return 3;
        }
        if (i == ck1Var.f0) {
            return 4;
        }
        if (i == ck1Var.Y || i == ck1Var.g0 || i == ck1Var.j0 || i == ck1Var.l0 || i == ck1Var.n0) {
            return 6;
        }
        return (i == ck1Var.b0 || i == ck1Var.i0) ? 5 : 7;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        int i6;
        ck1 ck1Var = this.c;
        long j = ck1Var.a;
        int i7 = co9Var.f;
        View view = co9Var.a;
        if (i7 == 1) {
            vj1 vj1Var = (vj1) view;
            vi8 vi8Var = vj1Var.a;
            uj1 uj1Var = vj1Var.b;
            i2 = ((e) ck1Var).currentAccount;
            vi8Var.b(i2, ck1Var.s, false);
            uj1Var.b(ck1Var.s, false);
            uj1Var.d(ck1Var.x, false, false);
            uj1Var.setForum(ck1Var.d1());
            uj1Var.e(gl3.f(ck1Var.H), false, false);
            uj1Var.a(ck1Var.f);
            return;
        }
        if (i7 == 3) {
            ((tj1) view).a(ck1Var.f, false);
            return;
        }
        if (i7 == 4) {
            ((mj8) view).a(ck1Var.s, false);
            return;
        }
        if (i7 == 5) {
            b3c b3cVar = (b3c) view;
            if (i == ck1Var.i0) {
                b3cVar.k(on6.M0(2131752288, null), false);
                return;
            }
            b3cVar.k(on6.M0(ck1Var.b1(), null), false);
            if (ck1Var.b < ck1Var.L0()) {
                b3cVar.j(ck1Var.L0());
                return;
            } else {
                b3cVar.j(0);
                return;
            }
        }
        if (i7 != 6) {
            if (i7 == 7) {
                r3c r3cVar = (r3c) view;
                r3cVar.setFixedSize(0);
                if (i == ck1Var.e0) {
                    r3cVar.setFixedSize(12);
                    r3cVar.setText("");
                    return;
                }
                if (i == ck1Var.Z) {
                    r3cVar.setText(on6.M0(2131752270, null));
                    return;
                }
                if (i == ck1Var.c0) {
                    r3cVar.setText(on6.M0(ck1Var.Z0(), null));
                    return;
                }
                if (i == ck1Var.h0) {
                    r3cVar.setText(on6.M0(ck1Var.W0(), null));
                    return;
                }
                if (i == ck1Var.k0) {
                    r3cVar.setText(on6.M0(ck1Var.Q0(), null));
                    return;
                }
                if (i == ck1Var.m0) {
                    r3cVar.setText(on6.M0(ck1Var.M0(), null));
                    return;
                }
                if (i == ck1Var.o0) {
                    r3cVar.setText(on6.M0(ck1Var.X0(), null));
                    return;
                } else {
                    if (i == 0) {
                        r3cVar.setText("");
                        r3cVar.setFixedSize(12);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        qj1 qj1Var = (qj1) view;
        qj1Var.e = false;
        t3b t3bVar = qj1Var.a;
        qj1Var.setWillNotDraw(true);
        if (i == ck1Var.Y) {
            i6 = ((e) ck1Var).currentAccount;
            qj1Var.a(i6, ck1Var.f, true);
            t3bVar.l(on6.M0(2131752269, null), false);
            if (ck1Var.b < ck1Var.getMessagesController().q4.f2.f()) {
                qj1Var.e(ck1Var.getMessagesController().q4.f2.f());
            } else {
                qj1Var.e(0);
            }
            qj1Var.c(ck1Var.n, false, false);
            return;
        }
        if (i == ck1Var.g0) {
            i5 = ((e) ck1Var).currentAccount;
            qj1Var.a(i5, ck1Var.s, false);
            t3bVar.l(on6.M0(2131752283, null), false);
            boolean z = ck1Var.i0 >= 0;
            qj1Var.e = z;
            qj1Var.setWillNotDraw(!z);
            if (ck1Var.b < ck1Var.V0()) {
                qj1Var.e(ck1Var.V0());
            } else {
                qj1Var.e(0);
            }
            qj1Var.c(ck1Var.x, false, false);
            return;
        }
        if (i == ck1Var.j0) {
            i4 = ((e) ck1Var).currentAccount;
            qj1Var.a(i4, ck1Var.s, false);
            t3bVar.l(on6.M0(ck1Var.S0(), null), false);
            if (ck1Var.b < ck1Var.R0()) {
                qj1Var.e(ck1Var.R0());
            } else {
                qj1Var.e(0);
            }
            qj1Var.c(gl3.f(ck1Var.H), gl3.A(ck1Var.H), false);
            return;
        }
        if (i != ck1Var.l0) {
            if (i == ck1Var.n0) {
                t3bVar.l(on6.M0(ck1Var.Y0(), null), false);
                qj1Var.e(0);
                TLRPC.ChatFull N0 = ck1Var.getMessagesController().N0(-j);
                if (N0 == null || (stickerSet = N0.stickerset) == null) {
                    qj1Var.c(0L, false, false);
                    return;
                } else {
                    qj1Var.d(ck1Var.O0(stickerSet));
                    return;
                }
            }
            return;
        }
        i3 = ((e) ck1Var).currentAccount;
        qj1Var.a(i3, ck1Var.s, false);
        t3bVar.l(on6.M0(ck1Var.N0(), null), false);
        if (ck1Var.b < ck1Var.T0()) {
            qj1Var.e(ck1Var.T0());
        } else {
            qj1Var.e(0);
        }
        TLRPC.ChatFull N02 = ck1Var.getMessagesController().N0(-j);
        if (N02 == null || (stickerSet2 = N02.emojiset) == null) {
            qj1Var.c(0L, false, false);
        } else {
            qj1Var.c(ck1Var.P0(stickerSet2), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        int i2;
        f6c f6cVar4;
        int i3;
        f6c f6cVar5;
        FrameLayout frameLayout;
        f6c f6cVar6;
        int i4;
        f6c f6cVar7;
        aw5 aw5Var;
        f6c f6cVar8;
        int i5;
        final byte b = 1;
        ck1 ck1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ck1Var.getParentActivity();
            aw5Var = ((e) ck1Var).parentLayout;
            int U0 = ck1Var.U0();
            long j = ck1Var.a;
            f6cVar8 = ((e) ck1Var).resourceProvider;
            k9c k9cVar = new k9c(parentActivity, aw5Var, U0, j, f6cVar8);
            k9cVar.L = true;
            k9cVar.setImportantForAccessibility(4);
            k9cVar.y = ck1Var;
            Drawable drawable = ck1Var.L;
            i5 = ((e) ck1Var).currentAccount;
            Drawable e = f29.e(drawable, i5, ck1Var.J, ck1Var.N);
            ck1Var.L = e;
            k9cVar.setOverrideBackground(e);
            frameLayout = k9cVar;
        } else {
            final byte b2 = 0;
            if (i == 2) {
                Activity parentActivity2 = ck1Var.getParentActivity();
                i4 = ((e) ck1Var).currentAccount;
                f6cVar7 = ((e) ck1Var).resourceProvider;
                ak1 ak1Var = new ak1(i4, f6cVar7, parentActivity2);
                ak1Var.setWithRemovedStub(true);
                String h = ki2.h(ck1Var.J);
                if (h == null && ck1Var.J == null && ck1Var.K != null) {
                    h = "❌";
                }
                ak1Var.a(h, false);
                ak1Var.setGalleryWallpaper(ck1Var.K);
                ak1Var.setOnEmoticonSelected(new yvc(this) { // from class: oj1
                    public final /* synthetic */ pj1 b;

                    {
                        this.b = this;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        pj1 pj1Var = this.b;
                        switch (b3) {
                            case 0:
                                String str = (String) obj;
                                ck1 ck1Var2 = pj1Var.c;
                                if (str == null) {
                                    ck1Var2.J = ck1Var2.K;
                                } else if (str.equals("❌")) {
                                    ck1Var2.J = null;
                                } else {
                                    TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                    ck1Var2.J = tL_wallPaperNoFile;
                                    tL_wallPaperNoFile.id = 0L;
                                    tL_wallPaperNoFile.flags |= 4;
                                    tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                    ck1Var2.J.settings.emoticon = str;
                                }
                                ck1Var2.m1(true);
                                ck1Var2.p1(true);
                                break;
                            default:
                                ck1 ck1Var3 = pj1Var.c;
                                ck1Var3.s = ((Integer) obj).intValue();
                                if (ck1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                    ck1Var3.H = null;
                                }
                                ck1Var3.m1(true);
                                ck1Var3.q1();
                                ck1Var3.o1(true);
                                break;
                        }
                    }
                });
                frameLayout = ak1Var;
            } else if (i == 5) {
                frameLayout = new b3c(ck1Var.getParentActivity(), ck1Var.getResourceProvider());
            } else {
                byte b3 = 6;
                if (i == 6) {
                    Activity parentActivity3 = ck1Var.getParentActivity();
                    f6cVar6 = ((e) ck1Var).resourceProvider;
                    qj1 qj1Var = new qj1(parentActivity3);
                    qj1Var.e = false;
                    qj1Var.d = f6cVar6;
                    t3b t3bVar = new t3b(parentActivity3);
                    qj1Var.a = t3bVar;
                    t3bVar.setTextSize(16);
                    m7c.W(t3bVar, j6c.A6, f6cVar6);
                    qj1Var.addView(t3bVar, zdf.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    qj1Var.c = new pm(cm.M(24.0f), 13, qj1Var, false);
                    frameLayout = qj1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = ck1Var.getParentActivity();
                    i3 = ((e) ck1Var).currentAccount;
                    f6cVar5 = ((e) ck1Var).resourceProvider;
                    tj1 tj1Var = new tj1(i3, f6cVar5, parentActivity4);
                    tj1Var.b.setOnItemClickListener(new k0(this, tj1Var, b3));
                    frameLayout = tj1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = ck1Var.getParentActivity();
                    i2 = ((e) ck1Var).currentAccount;
                    f6cVar4 = ((e) ck1Var).resourceProvider;
                    mj8 mj8Var = new mj8(0, i2, f6cVar4, parentActivity5);
                    mj8Var.setDivider(false);
                    mj8Var.setOnColorClick(new yvc(this) { // from class: oj1
                        public final /* synthetic */ pj1 b;

                        {
                            this.b = this;
                        }

                        @Override // yvc
                        public final void a(Object obj) {
                            byte b32 = b;
                            pj1 pj1Var = this.b;
                            switch (b32) {
                                case 0:
                                    String str = (String) obj;
                                    ck1 ck1Var2 = pj1Var.c;
                                    if (str == null) {
                                        ck1Var2.J = ck1Var2.K;
                                    } else if (str.equals("❌")) {
                                        ck1Var2.J = null;
                                    } else {
                                        TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                        ck1Var2.J = tL_wallPaperNoFile;
                                        tL_wallPaperNoFile.id = 0L;
                                        tL_wallPaperNoFile.flags |= 4;
                                        tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                        ck1Var2.J.settings.emoticon = str;
                                    }
                                    ck1Var2.m1(true);
                                    ck1Var2.p1(true);
                                    break;
                                default:
                                    ck1 ck1Var3 = pj1Var.c;
                                    ck1Var3.s = ((Integer) obj).intValue();
                                    if (ck1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                        ck1Var3.H = null;
                                    }
                                    ck1Var3.m1(true);
                                    ck1Var3.q1();
                                    ck1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = mj8Var;
                } else if (i == 1) {
                    FrameLayout vj1Var = new vj1(ck1Var, ck1Var.getParentActivity());
                    frameLayout = vj1Var;
                    if (ck1Var.d) {
                        vj1Var.setTag(-33024);
                        frameLayout = vj1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = ck1Var.getParentActivity();
                    f6cVar3 = ((e) ck1Var).resourceProvider;
                    frameLayout = new qq5(parentActivity6, f6cVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = ck1Var.getParentActivity();
                    f6cVar2 = ((e) ck1Var).resourceProvider;
                    frameLayout = new xi8(f6cVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = ck1Var.getParentActivity();
                    f6cVar = ((e) ck1Var).resourceProvider;
                    js4 js4Var = new js4(parentActivity8, f6cVar);
                    js4Var.setIsSingleCell(true);
                    js4Var.setViewType(35);
                    frameLayout = js4Var;
                } else {
                    frameLayout = new r3c(ck1Var.getParentActivity());
                }
            }
        }
        return new lm9(frameLayout);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        boolean z = view instanceof vj1;
        ck1 ck1Var = this.c;
        if (!z) {
            if (view instanceof k9c) {
                ((k9c) view).setOverrideBackground(ck1Var.L);
                return;
            } else {
                ck1.n1(view);
                return;
            }
        }
        uj1 uj1Var = ((vj1) view).b;
        TLRPC.EmojiStatus emojiStatus = ck1Var.H;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            uj1Var.c(uo7.a(emojiStatus), false);
            uj1Var.d(((TLRPC.TL_emojiStatusCollectible) ck1Var.H).pattern_document_id, true, false);
        } else {
            uj1Var.b(ck1Var.s, false);
            uj1Var.d(ck1Var.x, false, false);
        }
        uj1Var.e(gl3.f(ck1Var.H), gl3.A(ck1Var.H), false);
        uj1Var.setForum(ck1Var.d1());
        uj1Var.a(ck1Var.f);
    }
}
