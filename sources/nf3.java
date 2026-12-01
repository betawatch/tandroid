// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf3 implements vhc, ib9, qi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf3 b;

    public /* synthetic */ nf3(sf3 sf3Var, byte b) {
        this.a = b;
        this.b = sf3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        sf3 sf3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = sf3Var.P1;
                if (sf3Var.t2) {
                    if (tLObject instanceof TLRPC.User) {
                        fg7.s1(sf3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        fg7.s1(sf3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (sf3Var.u2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            fg7.s1(sf3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        fg7.s1(sf3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = sf3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        fg7.s1(sf3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    fg7.s1(sf3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = sf3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        fg7.s1(sf3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    fg7.s1(sf3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = sf3Var.P1;
                long j2 = chat4.id;
                if (ae2.p0(chat4) && ae2.A(sf3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!sf3Var.X1) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = sf3Var.n2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) sf3Var.o2.get(i);
                            if (tL_chatBannedRights2 == null) {
                                tL_chatBannedRights = tL_chatBannedRights3;
                            } else if (tL_chatBannedRights3 == null) {
                                tL_chatBannedRights = tL_chatBannedRights2;
                            } else {
                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
                                tL_chatBannedRights4.view_messages = tL_chatBannedRights2.view_messages || tL_chatBannedRights3.view_messages;
                                tL_chatBannedRights4.send_messages = tL_chatBannedRights2.send_messages || tL_chatBannedRights3.send_messages;
                                tL_chatBannedRights4.send_media = tL_chatBannedRights2.send_media || tL_chatBannedRights3.send_media;
                                tL_chatBannedRights4.send_stickers = tL_chatBannedRights2.send_stickers || tL_chatBannedRights3.send_stickers;
                                tL_chatBannedRights4.send_gifs = tL_chatBannedRights2.send_gifs || tL_chatBannedRights3.send_gifs;
                                tL_chatBannedRights4.send_games = tL_chatBannedRights2.send_games || tL_chatBannedRights3.send_games;
                                tL_chatBannedRights4.send_inline = tL_chatBannedRights2.send_inline || tL_chatBannedRights3.send_inline;
                                tL_chatBannedRights4.embed_links = tL_chatBannedRights2.embed_links || tL_chatBannedRights3.embed_links;
                                tL_chatBannedRights4.send_polls = tL_chatBannedRights2.send_polls || tL_chatBannedRights3.send_polls;
                                tL_chatBannedRights4.send_reactions = tL_chatBannedRights2.send_reactions || tL_chatBannedRights3.send_reactions;
                                tL_chatBannedRights4.change_info = tL_chatBannedRights2.change_info || tL_chatBannedRights3.change_info;
                                tL_chatBannedRights4.invite_users = tL_chatBannedRights2.invite_users || tL_chatBannedRights3.invite_users;
                                tL_chatBannedRights4.pin_messages = tL_chatBannedRights2.pin_messages || tL_chatBannedRights3.pin_messages;
                                tL_chatBannedRights4.manage_topics = tL_chatBannedRights2.manage_topics || tL_chatBannedRights3.manage_topics;
                                tL_chatBannedRights4.send_photos = tL_chatBannedRights2.send_photos || tL_chatBannedRights3.send_photos;
                                tL_chatBannedRights4.send_videos = tL_chatBannedRights2.send_videos || tL_chatBannedRights3.send_videos;
                                tL_chatBannedRights4.send_roundvideos = tL_chatBannedRights2.send_roundvideos || tL_chatBannedRights3.send_roundvideos;
                                tL_chatBannedRights4.send_audios = tL_chatBannedRights2.send_audios || tL_chatBannedRights3.send_audios;
                                tL_chatBannedRights4.send_voices = tL_chatBannedRights2.send_voices || tL_chatBannedRights3.send_voices;
                                tL_chatBannedRights4.send_docs = tL_chatBannedRights2.send_docs || tL_chatBannedRights3.send_docs;
                                tL_chatBannedRights4.send_plain = tL_chatBannedRights2.send_plain || tL_chatBannedRights3.send_plain;
                                tL_chatBannedRights = tL_chatBannedRights4;
                            }
                            if (!(tLObject instanceof TLRPC.User)) {
                                if (tLObject instanceof TLRPC.Chat) {
                                    fg7.s1(sf3Var.a).a5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, sf3Var.n1, null);
                                    break;
                                }
                            } else {
                                fg7.s1(sf3Var.a).a5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, sf3Var.n1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                fg7.s1(sf3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            fg7.s1(sf3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!sf3Var.X1) {
                }
                break;
        }
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        sf3 sf3Var = this.b;
        fdc G = sf3Var.O1.G(i - 1);
        if (G != null) {
            rf3 rf3Var = sf3Var.b2;
            rf3 rf3Var2 = sf3Var.a2;
            rf3 rf3Var3 = sf3Var.Z1;
            rf3 rf3Var4 = sf3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = sf3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !sf3Var.g2;
                sf3Var.g2 = z2;
                ((ypb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    rf3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    rf3Var2.g(i5);
                    sf3Var.W0();
                    return;
                } else if (i2 == 3) {
                    rf3Var.g(i5);
                    sf3Var.W0();
                    return;
                } else {
                    if (i4 == 2) {
                        rf3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sf3Var.getContext());
                        String M0 = ve6.M0(2131743366, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ve6.M0(2131743365, null);
                        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                        hdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        sf3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        sf3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        sf3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        sf3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        sf3Var.X0();
                    }
                    sf3Var.O1.O(true);
                    return;
                }
                if (i3 == 40) {
                    sf3Var.p2 = !sf3Var.p2;
                    sf3Var.N0();
                    sf3Var.O1.O(true);
                    sf3Var.y0();
                    return;
                }
                if (i2 == 100) {
                    sf3Var.s2 = false;
                    boolean z3 = !sf3Var.t2;
                    sf3Var.t2 = z3;
                    sf3Var.u2 = z3;
                    sf3Var.N0();
                    sf3Var.O1.O(true);
                    sf3Var.y0();
                    sf3Var.W0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = sf3Var.X1;
                    sf3Var.X1 = !z4;
                    boolean[] zArr = !z4 ? sf3Var.e2 : sf3Var.d2;
                    if (rf3Var4.g != 0) {
                        rf3Var4.e = zArr;
                        rf3Var4.h();
                        rf3Var4.i();
                    }
                    sf3Var.O1.O(true);
                    sf3Var.X0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                rf3Var3.f();
                return;
            }
            if (i2 == 1) {
                rf3Var2.f();
                sf3Var.W0();
                return;
            }
            if (i2 == 3) {
                rf3Var.f();
                sf3Var.W0();
                return;
            }
            if (i2 == 2) {
                rf3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sf3Var.getContext());
                    String M02 = ve6.M0(2131743366, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    hdVar2.U = ve6.M0(2131743365, null);
                    alertDialog$Builder2.j(ve6.M0(2131747550, null), null);
                    hdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    sf3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        sf3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        sf3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        sf3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        sf3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        sf3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        sf3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            sf3Var.X0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || sf3Var.m2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= sf3Var.O1.E.size()) {
                                        break;
                                    }
                                    fdc G2 = sf3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        yc9 L = sf3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -sf3Var.w2;
                                            sf3Var.w2 = f3;
                                            gl.B3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                jx0.E.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            sf3Var.X0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            sf3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                sf3Var.t2 = !sf3Var.t2;
                                sf3Var.W0();
                            } else if (i2 == 102) {
                                sf3Var.u2 = !sf3Var.u2;
                                sf3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                sf3Var.O1.O(z);
            }
        }
    }

    @Override // qi7
    public final void run(long j) {
        byte b = this.a;
        sf3 sf3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(ov1.fa(j));
                }
                sf3Var.dismiss();
                break;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(ov1.fa(j));
                }
                sf3Var.dismiss();
                break;
        }
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
