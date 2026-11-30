// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe3 implements jfc, a99, mg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ qe3(ve3 ve3Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // jfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        ve3 ve3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = ve3Var.T1;
                if (ve3Var.x2) {
                    if (tLObject instanceof TLRPC.User) {
                        ce7.s1(ve3Var.a).i0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        ce7.s1(ve3Var.a).i0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (ve3Var.y2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            ce7.s1(ve3Var.a).h0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        ce7.s1(ve3Var.a).h0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = ve3Var.T1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        ce7.s1(ve3Var.a).i0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    ce7.s1(ve3Var.a).i0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = ve3Var.T1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        ce7.s1(ve3Var.a).h0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    ce7.s1(ve3Var.a).h0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = ve3Var.T1;
                long j2 = chat4.id;
                if (fd2.p0(chat4) && fd2.A(ve3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!ve3Var.b2) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ve3Var.r2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) ve3Var.s2.get(i);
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
                                    ce7.s1(ve3Var.a).a5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, ve3Var.r1, null);
                                    break;
                                }
                            } else {
                                ce7.s1(ve3Var.a).a5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, ve3Var.r1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                ce7.s1(ve3Var.a).e0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            ce7.s1(ve3Var.a).e0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!ve3Var.b2) {
                }
                break;
        }
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        ve3 ve3Var = this.b;
        tac G = ve3Var.S1.G(i - 1);
        if (G != null) {
            ue3 ue3Var = ve3Var.f2;
            ue3 ue3Var2 = ve3Var.e2;
            ue3 ue3Var3 = ve3Var.d2;
            ue3 ue3Var4 = ve3Var.g2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = ve3Var.r2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !ve3Var.k2;
                ve3Var.k2 = z2;
                ((knb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    ue3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    ue3Var2.g(i5);
                    ve3Var.c1();
                    return;
                } else if (i2 == 3) {
                    ue3Var.g(i5);
                    ve3Var.c1();
                    return;
                } else {
                    if (i4 == 2) {
                        ue3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ve3Var.getContext());
                        String M0 = sc6.M0(2131743366, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131743365, null);
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        ve3Var.d1();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        ve3Var.d1();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        ve3Var.d1();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        ve3Var.d1();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        ve3Var.d1();
                    }
                    ve3Var.S1.O(true);
                    return;
                }
                if (i3 == 40) {
                    ve3Var.t2 = !ve3Var.t2;
                    ve3Var.T0();
                    ve3Var.S1.O(true);
                    ve3Var.E0();
                    return;
                }
                if (i2 == 100) {
                    ve3Var.w2 = false;
                    boolean z3 = !ve3Var.x2;
                    ve3Var.x2 = z3;
                    ve3Var.y2 = z3;
                    ve3Var.T0();
                    ve3Var.S1.O(true);
                    ve3Var.E0();
                    ve3Var.c1();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = ve3Var.b2;
                    ve3Var.b2 = !z4;
                    boolean[] zArr = !z4 ? ve3Var.i2 : ve3Var.h2;
                    if (ue3Var4.g != 0) {
                        ue3Var4.e = zArr;
                        ue3Var4.h();
                        ue3Var4.i();
                    }
                    ve3Var.S1.O(true);
                    ve3Var.d1();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                ue3Var3.f();
                return;
            }
            if (i2 == 1) {
                ue3Var2.f();
                ve3Var.c1();
                return;
            }
            if (i2 == 3) {
                ue3Var.f();
                ve3Var.c1();
                return;
            }
            if (i2 == 2) {
                ue3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ve3Var.getContext());
                    String M02 = sc6.M0(2131743366, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    hdVar2.U = sc6.M0(2131743365, null);
                    alertDialog$Builder2.j(sc6.M0(2131747550, null), null);
                    hdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    ve3Var.d1();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        ve3Var.d1();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        ve3Var.d1();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        ve3Var.d1();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        ve3Var.d1();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        ve3Var.d1();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        ve3Var.d1();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            ve3Var.d1();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || ve3Var.q2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= ve3Var.S1.E.size()) {
                                        break;
                                    }
                                    tac G2 = ve3Var.S1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        na9 L = ve3Var.n1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -ve3Var.A2;
                                            ve3Var.A2 = f3;
                                            gl.B3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                yw0.E.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            ve3Var.d1();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            ve3Var.d1();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                ve3Var.x2 = !ve3Var.x2;
                                ve3Var.c1();
                            } else if (i2 == 102) {
                                ve3Var.y2 = !ve3Var.y2;
                                ve3Var.Y0();
                            }
                        }
                        z = true;
                    }
                }
                ve3Var.S1.O(z);
            }
        }
    }

    @Override // mg7
    public final void run(long j) {
        byte b = this.a;
        ve3 ve3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(cv1.ga(j));
                }
                ve3Var.dismiss();
                break;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(cv1.ga(j));
                }
                ve3Var.dismiss();
                break;
        }
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
