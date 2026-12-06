// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg3 implements pkc, rd9, ak7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg3 b;

    public /* synthetic */ mg3(rg3 rg3Var, byte b) {
        this.a = b;
        this.b = rg3Var;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        rg3 rg3Var = this.b;
        yfc G = rg3Var.O1.G(i - 1);
        if (G != null) {
            qg3 qg3Var = rg3Var.b2;
            qg3 qg3Var2 = rg3Var.a2;
            qg3 qg3Var3 = rg3Var.Z1;
            qg3 qg3Var4 = rg3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = rg3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !rg3Var.g2;
                rg3Var.g2 = z2;
                ((nsb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    qg3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    qg3Var2.g(i5);
                    rg3Var.W0();
                    return;
                } else if (i2 == 3) {
                    qg3Var.g(i5);
                    rg3Var.W0();
                    return;
                } else {
                    if (i4 == 2) {
                        qg3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg3Var.getContext());
                        String M0 = fg6.M0(2131743316, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131743315, null);
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        rg3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        rg3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        rg3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        rg3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        rg3Var.X0();
                    }
                    rg3Var.O1.O(true);
                    return;
                }
                if (i3 == 40) {
                    rg3Var.p2 = !rg3Var.p2;
                    rg3Var.N0();
                    rg3Var.O1.O(true);
                    rg3Var.y0();
                    return;
                }
                if (i2 == 100) {
                    rg3Var.s2 = false;
                    boolean z3 = !rg3Var.t2;
                    rg3Var.t2 = z3;
                    rg3Var.u2 = z3;
                    rg3Var.N0();
                    rg3Var.O1.O(true);
                    rg3Var.y0();
                    rg3Var.W0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = rg3Var.X1;
                    rg3Var.X1 = !z4;
                    boolean[] zArr = !z4 ? rg3Var.e2 : rg3Var.d2;
                    if (qg3Var4.g != 0) {
                        qg3Var4.e = zArr;
                        qg3Var4.h();
                        qg3Var4.i();
                    }
                    rg3Var.O1.O(true);
                    rg3Var.X0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                qg3Var3.f();
                return;
            }
            if (i2 == 1) {
                qg3Var2.f();
                rg3Var.W0();
                return;
            }
            if (i2 == 3) {
                qg3Var.f();
                rg3Var.W0();
                return;
            }
            if (i2 == 2) {
                qg3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rg3Var.getContext());
                    String M02 = fg6.M0(2131743316, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M02;
                    wdVar2.U = fg6.M0(2131743315, null);
                    alertDialog$Builder2.j(fg6.M0(2131747506, null), null);
                    wdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    rg3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        rg3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        rg3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        rg3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        rg3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        rg3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        rg3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            rg3Var.X0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || rg3Var.m2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= rg3Var.O1.E.size()) {
                                        break;
                                    }
                                    yfc G2 = rg3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        ef9 L = rg3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -rg3Var.w2;
                                            rg3Var.w2 = f3;
                                            ul.C3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                by0.E.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            rg3Var.X0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            rg3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                rg3Var.t2 = !rg3Var.t2;
                                rg3Var.W0();
                            } else if (i2 == 102) {
                                rg3Var.u2 = !rg3Var.u2;
                                rg3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                rg3Var.O1.O(z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // pkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        rg3 rg3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = rg3Var.P1;
                if (rg3Var.t2) {
                    if (tLObject instanceof TLRPC.User) {
                        qh7.s1(rg3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        qh7.s1(rg3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (rg3Var.u2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            qh7.s1(rg3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        qh7.s1(rg3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = rg3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        qh7.s1(rg3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    qh7.s1(rg3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = rg3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        qh7.s1(rg3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    qh7.s1(rg3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = rg3Var.P1;
                long j2 = chat4.id;
                if (se2.p0(chat4) && se2.A(rg3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!rg3Var.X1) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = rg3Var.n2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) rg3Var.o2.get(i);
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
                                    qh7.s1(rg3Var.a).b5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, rg3Var.n1, null);
                                    break;
                                }
                            } else {
                                qh7.s1(rg3Var.a).b5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, rg3Var.n1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                qh7.s1(rg3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            qh7.s1(rg3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!rg3Var.X1) {
                }
                break;
        }
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ak7
    public final void run(long j) {
        byte b = this.a;
        rg3 rg3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(gw1.ga(j));
                }
                rg3Var.dismiss();
                break;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(gw1.ga(j));
                }
                rg3Var.dismiss();
                break;
        }
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
