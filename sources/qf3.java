// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf3 implements ufc, j99, ih7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf3 b;

    public /* synthetic */ qf3(vf3 vf3Var, byte b) {
        this.a = b;
        this.b = vf3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // ufc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        vf3 vf3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = vf3Var.T1;
                if (vf3Var.x2) {
                    if (tLObject instanceof TLRPC.User) {
                        ye7.t1(vf3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        ye7.t1(vf3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (vf3Var.y2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            ye7.t1(vf3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        ye7.t1(vf3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = vf3Var.T1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        ye7.t1(vf3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    ye7.t1(vf3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = vf3Var.T1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        ye7.t1(vf3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    ye7.t1(vf3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = vf3Var.T1;
                long j2 = chat4.id;
                if (de2.p0(chat4) && de2.A(vf3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!vf3Var.b2) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = vf3Var.r2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) vf3Var.s2.get(i);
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
                                    ye7.t1(vf3Var.a).b5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, vf3Var.r1, null);
                                    break;
                                }
                            } else {
                                ye7.t1(vf3Var.a).b5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, vf3Var.r1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                ye7.t1(vf3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            ye7.t1(vf3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!vf3Var.b2) {
                }
                break;
        }
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        vf3 vf3Var = this.b;
        ebc G = vf3Var.S1.G(i - 1);
        if (G != null) {
            uf3 uf3Var = vf3Var.f2;
            uf3 uf3Var2 = vf3Var.e2;
            uf3 uf3Var3 = vf3Var.d2;
            uf3 uf3Var4 = vf3Var.g2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = vf3Var.r2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !vf3Var.k2;
                vf3Var.k2 = z2;
                ((wnb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    uf3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    uf3Var2.g(i5);
                    vf3Var.c1();
                    return;
                } else if (i2 == 3) {
                    uf3Var.g(i5);
                    vf3Var.c1();
                    return;
                } else {
                    if (i4 == 2) {
                        uf3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vf3Var.getContext());
                        String M0 = nd6.M0(2131743342, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131743341, null);
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        vf3Var.d1();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        vf3Var.d1();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        vf3Var.d1();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        vf3Var.d1();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        vf3Var.d1();
                    }
                    vf3Var.S1.O(true);
                    return;
                }
                if (i3 == 40) {
                    vf3Var.t2 = !vf3Var.t2;
                    vf3Var.T0();
                    vf3Var.S1.O(true);
                    vf3Var.E0();
                    return;
                }
                if (i2 == 100) {
                    vf3Var.w2 = false;
                    boolean z3 = !vf3Var.x2;
                    vf3Var.x2 = z3;
                    vf3Var.y2 = z3;
                    vf3Var.T0();
                    vf3Var.S1.O(true);
                    vf3Var.E0();
                    vf3Var.c1();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = vf3Var.b2;
                    vf3Var.b2 = !z4;
                    boolean[] zArr = !z4 ? vf3Var.i2 : vf3Var.h2;
                    if (uf3Var4.g != 0) {
                        uf3Var4.e = zArr;
                        uf3Var4.h();
                        uf3Var4.i();
                    }
                    vf3Var.S1.O(true);
                    vf3Var.d1();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                uf3Var3.f();
                return;
            }
            if (i2 == 1) {
                uf3Var2.f();
                vf3Var.c1();
                return;
            }
            if (i2 == 3) {
                uf3Var.f();
                vf3Var.c1();
                return;
            }
            if (i2 == 2) {
                uf3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vf3Var.getContext());
                    String M02 = nd6.M0(2131743342, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    ieVar2.U = nd6.M0(2131743341, null);
                    alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                    ieVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    vf3Var.d1();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        vf3Var.d1();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        vf3Var.d1();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        vf3Var.d1();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        vf3Var.d1();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        vf3Var.d1();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        vf3Var.d1();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            vf3Var.d1();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || vf3Var.q2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= vf3Var.S1.E.size()) {
                                        break;
                                    }
                                    ebc G2 = vf3Var.S1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        xa9 L = vf3Var.n1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -vf3Var.A2;
                                            vf3Var.A2 = f3;
                                            hm.A3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                xx0.E.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            vf3Var.d1();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            vf3Var.d1();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                vf3Var.x2 = !vf3Var.x2;
                                vf3Var.c1();
                            } else if (i2 == 102) {
                                vf3Var.y2 = !vf3Var.y2;
                                vf3Var.Y0();
                            }
                        }
                        z = true;
                    }
                }
                vf3Var.S1.O(z);
            }
        }
    }

    @Override // ih7
    public final void run(long j) {
        byte b = this.a;
        vf3 vf3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(zv1.ha(j));
                }
                vf3Var.dismiss();
                break;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(zv1.ha(j));
                }
                vf3Var.dismiss();
                break;
        }
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
