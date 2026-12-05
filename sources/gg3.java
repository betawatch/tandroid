// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg3 implements ikc, id9, uj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg3 b;

    public /* synthetic */ gg3(lg3 lg3Var, byte b) {
        this.a = b;
        this.b = lg3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // ikc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        lg3 lg3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = lg3Var.P1;
                if (lg3Var.t2) {
                    if (tLObject instanceof TLRPC.User) {
                        kh7.s1(lg3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        kh7.s1(lg3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (lg3Var.u2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            kh7.s1(lg3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        kh7.s1(lg3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = lg3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        kh7.s1(lg3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    kh7.s1(lg3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = lg3Var.P1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        kh7.s1(lg3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    kh7.s1(lg3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = lg3Var.P1;
                long j2 = chat4.id;
                if (ne2.p0(chat4) && ne2.A(lg3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!lg3Var.X1) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = lg3Var.n2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) lg3Var.o2.get(i);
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
                                    kh7.s1(lg3Var.a).b5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, lg3Var.n1, null);
                                    break;
                                }
                            } else {
                                kh7.s1(lg3Var.a).b5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, lg3Var.n1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                kh7.s1(lg3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            kh7.s1(lg3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!lg3Var.X1) {
                }
                break;
        }
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        lg3 lg3Var = this.b;
        rfc G = lg3Var.O1.G(i - 1);
        if (G != null) {
            kg3 kg3Var = lg3Var.b2;
            kg3 kg3Var2 = lg3Var.a2;
            kg3 kg3Var3 = lg3Var.Z1;
            kg3 kg3Var4 = lg3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = lg3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !lg3Var.g2;
                lg3Var.g2 = z2;
                ((gsb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    kg3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    kg3Var2.g(i5);
                    lg3Var.W0();
                    return;
                } else if (i2 == 3) {
                    kg3Var.g(i5);
                    lg3Var.W0();
                    return;
                } else {
                    if (i4 == 2) {
                        kg3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg3Var.getContext());
                        String M0 = ag6.M0(2131743315, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131743314, null);
                        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                        qdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        lg3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        lg3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        lg3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        lg3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        lg3Var.X0();
                    }
                    lg3Var.O1.O(true);
                    return;
                }
                if (i3 == 40) {
                    lg3Var.p2 = !lg3Var.p2;
                    lg3Var.N0();
                    lg3Var.O1.O(true);
                    lg3Var.y0();
                    return;
                }
                if (i2 == 100) {
                    lg3Var.s2 = false;
                    boolean z3 = !lg3Var.t2;
                    lg3Var.t2 = z3;
                    lg3Var.u2 = z3;
                    lg3Var.N0();
                    lg3Var.O1.O(true);
                    lg3Var.y0();
                    lg3Var.W0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = lg3Var.X1;
                    lg3Var.X1 = !z4;
                    boolean[] zArr = !z4 ? lg3Var.e2 : lg3Var.d2;
                    if (kg3Var4.g != 0) {
                        kg3Var4.e = zArr;
                        kg3Var4.h();
                        kg3Var4.i();
                    }
                    lg3Var.O1.O(true);
                    lg3Var.X0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                kg3Var3.f();
                return;
            }
            if (i2 == 1) {
                kg3Var2.f();
                lg3Var.W0();
                return;
            }
            if (i2 == 3) {
                kg3Var.f();
                lg3Var.W0();
                return;
            }
            if (i2 == 2) {
                kg3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lg3Var.getContext());
                    String M02 = ag6.M0(2131743315, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    qdVar2.U = ag6.M0(2131743314, null);
                    alertDialog$Builder2.j(ag6.M0(2131747505, null), null);
                    qdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    lg3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        lg3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        lg3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        lg3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        lg3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        lg3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        lg3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            lg3Var.X0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || lg3Var.m2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= lg3Var.O1.E.size()) {
                                        break;
                                    }
                                    rfc G2 = lg3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        ue9 L = lg3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -lg3Var.w2;
                                            lg3Var.w2 = f3;
                                            pl.C3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                wx0.E.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            lg3Var.X0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            lg3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                lg3Var.t2 = !lg3Var.t2;
                                lg3Var.W0();
                            } else if (i2 == 102) {
                                lg3Var.u2 = !lg3Var.u2;
                                lg3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                lg3Var.O1.O(z);
            }
        }
    }

    @Override // uj7
    public final void run(long j) {
        byte b = this.a;
        lg3 lg3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(bw1.ga(j));
                }
                lg3Var.dismiss();
                break;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(bw1.ga(j));
                }
                lg3Var.dismiss();
                break;
        }
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
