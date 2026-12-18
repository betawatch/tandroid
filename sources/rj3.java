// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj3 implements bwc, qm9, mr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj3 b;

    public /* synthetic */ rj3(wj3 wj3Var, byte b) {
        this.a = b;
        this.b = wj3Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // bwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        wj3 wj3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = wj3Var.S1;
                if (wj3Var.w2) {
                    if (tLObject instanceof TLRPC.User) {
                        ep7.s1(wj3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        ep7.s1(wj3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (wj3Var.x2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            ep7.s1(wj3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        ep7.s1(wj3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = wj3Var.S1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        ep7.s1(wj3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    ep7.s1(wj3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = wj3Var.S1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        ep7.s1(wj3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    ep7.s1(wj3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = wj3Var.S1;
                long j2 = chat4.id;
                if (dg2.p0(chat4) && dg2.A(wj3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!wj3Var.a2) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = wj3Var.q2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) wj3Var.r2.get(i);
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
                                    ep7.s1(wj3Var.a).b5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, wj3Var.q1, null);
                                    break;
                                }
                            } else {
                                ep7.s1(wj3Var.a).b5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, wj3Var.q1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                ep7.s1(wj3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            ep7.s1(wj3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!wj3Var.a2) {
                }
                break;
        }
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        wj3 wj3Var = this.b;
        zqc G = wj3Var.R1.G(i - 1);
        if (G != null) {
            vj3 vj3Var = wj3Var.e2;
            vj3 vj3Var2 = wj3Var.d2;
            vj3 vj3Var3 = wj3Var.c2;
            vj3 vj3Var4 = wj3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = wj3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !wj3Var.j2;
                wj3Var.j2 = z2;
                ((e3c) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    vj3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    vj3Var2.g(i5);
                    wj3Var.W0();
                    return;
                } else if (i2 == 3) {
                    vj3Var.g(i5);
                    wj3Var.W0();
                    return;
                } else {
                    if (i4 == 2) {
                        vj3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wj3Var.getContext());
                        String M0 = on6.M0(2131743241, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131743240, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        wj3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        wj3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        wj3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        wj3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        wj3Var.X0();
                    }
                    wj3Var.R1.O(true);
                    return;
                }
                if (i3 == 40) {
                    wj3Var.s2 = !wj3Var.s2;
                    wj3Var.N0();
                    wj3Var.R1.O(true);
                    wj3Var.x0();
                    return;
                }
                if (i2 == 100) {
                    wj3Var.v2 = false;
                    boolean z3 = !wj3Var.w2;
                    wj3Var.w2 = z3;
                    wj3Var.x2 = z3;
                    wj3Var.N0();
                    wj3Var.R1.O(true);
                    wj3Var.x0();
                    wj3Var.W0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = wj3Var.a2;
                    wj3Var.a2 = !z4;
                    boolean[] zArr = !z4 ? wj3Var.h2 : wj3Var.g2;
                    if (vj3Var4.g != 0) {
                        vj3Var4.e = zArr;
                        vj3Var4.h();
                        vj3Var4.i();
                    }
                    wj3Var.R1.O(true);
                    wj3Var.X0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                vj3Var3.f();
                return;
            }
            if (i2 == 1) {
                vj3Var2.f();
                wj3Var.W0();
                return;
            }
            if (i2 == 3) {
                vj3Var.f();
                wj3Var.W0();
                return;
            }
            if (i2 == 2) {
                vj3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wj3Var.getContext());
                    String M02 = on6.M0(2131743241, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = M02;
                    eeVar2.X = on6.M0(2131743240, null);
                    alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                    eeVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    wj3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        wj3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        wj3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        wj3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        wj3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        wj3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        wj3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            wj3Var.X0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || wj3Var.p2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= wj3Var.R1.H.size()) {
                                        break;
                                    }
                                    zqc G2 = wj3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        co9 N = wj3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -wj3Var.z2;
                                            wj3Var.z2 = f3;
                                            cm.D3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                uy0.H.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            wj3Var.X0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            wj3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                wj3Var.w2 = !wj3Var.w2;
                                wj3Var.W0();
                            } else if (i2 == 102) {
                                wj3Var.x2 = !wj3Var.x2;
                                wj3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                wj3Var.R1.O(z);
            }
        }
    }

    @Override // mr7
    public final void run(long j) {
        byte b = this.a;
        wj3 wj3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(zw1.ka(j));
                }
                wj3Var.dismiss();
                break;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(zw1.ka(j));
                }
                wj3Var.dismiss();
                break;
        }
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
