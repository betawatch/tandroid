// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk3 implements hge, en9, gs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk3 b;

    public /* synthetic */ mk3(sk3 sk3Var, byte b) {
        this.a = b;
        this.b = sk3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // hge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        sk3 sk3Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat chat = sk3Var.S1;
                if (sk3Var.w2) {
                    if (tLObject instanceof TLRPC.User) {
                        wp7.w1(sk3Var.a).j0(chat, (TLRPC.User) tLObject, null, 0);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        wp7.w1(sk3Var.a).j0(chat, null, (TLRPC.Chat) tLObject, 0);
                    }
                }
                if (sk3Var.x2) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        if (tLObject instanceof TLRPC.Chat) {
                            wp7.w1(sk3Var.a).i0(chat, null, (TLRPC.Chat) tLObject);
                            break;
                        }
                    } else {
                        wp7.w1(sk3Var.a).i0(chat, (TLRPC.User) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Chat chat2 = sk3Var.S1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        wp7.w1(sk3Var.a).j0(chat2, null, (TLRPC.Chat) tLObject, 0);
                        break;
                    }
                } else {
                    wp7.w1(sk3Var.a).j0(chat2, (TLRPC.User) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                TLRPC.Chat chat3 = sk3Var.S1;
                if (!(tLObject instanceof TLRPC.User)) {
                    if (tLObject instanceof TLRPC.Chat) {
                        wp7.w1(sk3Var.a).i0(chat3, null, (TLRPC.Chat) tLObject);
                        break;
                    }
                } else {
                    wp7.w1(sk3Var.a).i0(chat3, (TLRPC.User) tLObject, null);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat4 = sk3Var.S1;
                long j2 = chat4.id;
                if (xg2.p0(chat4) && xg2.A(sk3Var.a, chat4, 24)) {
                    long j3 = chat4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!sk3Var.a2) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = sk3Var.q2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) sk3Var.r2.get(i);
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
                                    wp7.w1(sk3Var.a).h5(j, null, (TLRPC.Chat) tLObject, tL_chatBannedRights, false, sk3Var.q1, null);
                                    break;
                                }
                            } else {
                                wp7.w1(sk3Var.a).h5(j, (TLRPC.User) tLObject, null, tL_chatBannedRights, false, sk3Var.q1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            if (tLObject instanceof TLRPC.Chat) {
                                wp7.w1(sk3Var.a).f0(j, null, (TLRPC.Chat) tLObject, false, false);
                                break;
                            }
                        } else {
                            wp7.w1(sk3Var.a).f0(j, (TLRPC.User) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!sk3Var.a2) {
                }
                break;
        }
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        sk3 sk3Var = this.b;
        zae G = sk3Var.R1.G(i - 1);
        if (G != null) {
            rk3 rk3Var = sk3Var.e2;
            rk3 rk3Var2 = sk3Var.d2;
            rk3 rk3Var3 = sk3Var.c2;
            rk3 rk3Var4 = sk3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = sk3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !sk3Var.j2;
                sk3Var.j2 = z2;
                ((bnd) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    rk3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    rk3Var2.g(i5);
                    sk3Var.X0();
                    return;
                } else if (i2 == 3) {
                    rk3Var.g(i5);
                    sk3Var.X0();
                    return;
                } else {
                    if (i4 == 2) {
                        rk3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sk3Var.getContext());
                        String M0 = oo6.M0(2131743168, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131743167, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        dfVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        sk3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        sk3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        sk3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        sk3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        sk3Var.Y0();
                    }
                    sk3Var.R1.O(true);
                    return;
                }
                if (i3 == 40) {
                    sk3Var.s2 = !sk3Var.s2;
                    sk3Var.O0();
                    sk3Var.R1.O(true);
                    sk3Var.z0();
                    return;
                }
                if (i2 == 100) {
                    sk3Var.v2 = false;
                    boolean z3 = !sk3Var.w2;
                    sk3Var.w2 = z3;
                    sk3Var.x2 = z3;
                    sk3Var.O0();
                    sk3Var.R1.O(true);
                    sk3Var.z0();
                    sk3Var.X0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = sk3Var.a2;
                    sk3Var.a2 = !z4;
                    boolean[] zArr = !z4 ? sk3Var.h2 : sk3Var.g2;
                    if (rk3Var4.g != 0) {
                        rk3Var4.e = zArr;
                        rk3Var4.h();
                        rk3Var4.i();
                    }
                    sk3Var.R1.O(true);
                    sk3Var.Y0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                rk3Var3.f();
                return;
            }
            if (i2 == 1) {
                rk3Var2.f();
                sk3Var.X0();
                return;
            }
            if (i2 == 3) {
                rk3Var.f();
                sk3Var.X0();
                return;
            }
            if (i2 == 2) {
                rk3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sk3Var.getContext());
                    String M02 = oo6.M0(2131743168, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = oo6.M0(2131743167, null);
                    alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                    dfVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    sk3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        sk3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        sk3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        sk3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        sk3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        sk3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        sk3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            sk3Var.Y0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || sk3Var.p2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= sk3Var.R1.H.size()) {
                                        break;
                                    }
                                    zae G2 = sk3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        qo9 N = sk3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -sk3Var.z2;
                                            sk3Var.z2 = f3;
                                            an.F3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                oz0.H.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            sk3Var.Y0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            sk3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                sk3Var.w2 = !sk3Var.w2;
                                sk3Var.X0();
                            } else if (i2 == 102) {
                                sk3Var.x2 = !sk3Var.x2;
                                sk3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                sk3Var.R1.O(z);
            }
        }
    }

    @Override // gs7
    public final void run(long j) {
        byte b = this.a;
        sk3 sk3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(qx1.ra(j));
                }
                sk3Var.dismiss();
                break;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(qx1.ra(j));
                }
                sk3Var.dismiss();
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
