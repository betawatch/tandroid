// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg3 implements bkf, gb9, qi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg3 b;

    public /* synthetic */ bg3(gg3 gg3Var, byte b) {
        this.a = b;
        this.b = gg3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x018a  */
    @Override // bkf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, TLObject tLObject) {
        long j;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        gg3 gg3Var = this.b;
        switch (b) {
            case 0:
                iqb iqbVar = gg3Var.S1;
                if (gg3Var.w2) {
                    if (tLObject instanceof s8d) {
                        gg7.w1(gg3Var.a).j0(iqbVar, (s8d) tLObject, null, 0);
                    } else if (tLObject instanceof iqb) {
                        gg7.w1(gg3Var.a).j0(iqbVar, null, (iqb) tLObject, 0);
                    }
                }
                if (gg3Var.x2) {
                    if (!(tLObject instanceof s8d)) {
                        if (tLObject instanceof iqb) {
                            gg7.w1(gg3Var.a).i0(iqbVar, null, (iqb) tLObject);
                            break;
                        }
                    } else {
                        gg7.w1(gg3Var.a).i0(iqbVar, (s8d) tLObject, null);
                        break;
                    }
                }
                break;
            case 1:
                iqb iqbVar2 = gg3Var.S1;
                if (!(tLObject instanceof s8d)) {
                    if (tLObject instanceof iqb) {
                        gg7.w1(gg3Var.a).j0(iqbVar2, null, (iqb) tLObject, 0);
                        break;
                    }
                } else {
                    gg7.w1(gg3Var.a).j0(iqbVar2, (s8d) tLObject, null, 0);
                    break;
                }
                break;
            case 2:
                iqb iqbVar3 = gg3Var.S1;
                if (!(tLObject instanceof s8d)) {
                    if (tLObject instanceof iqb) {
                        gg7.w1(gg3Var.a).i0(iqbVar3, null, (iqb) tLObject);
                        break;
                    }
                } else {
                    gg7.w1(gg3Var.a).i0(iqbVar3, (s8d) tLObject, null);
                    break;
                }
                break;
            default:
                iqb iqbVar4 = gg3Var.S1;
                long j2 = iqbVar4.id;
                if (gd2.p0(iqbVar4) && gd2.A(gg3Var.a, iqbVar4, 24)) {
                    long j3 = iqbVar4.linked_monoforum_id;
                    if (j3 != 0) {
                        j = j3;
                        if (!gg3Var.a2) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = gg3Var.q2;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = (TLRPC.TL_chatBannedRights) gg3Var.r2.get(i);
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
                            if (!(tLObject instanceof s8d)) {
                                if (tLObject instanceof iqb) {
                                    gg7.w1(gg3Var.a).f5(j, null, (iqb) tLObject, tL_chatBannedRights, false, gg3Var.q1, null);
                                    break;
                                }
                            } else {
                                gg7.w1(gg3Var.a).f5(j, (s8d) tLObject, null, tL_chatBannedRights, false, gg3Var.q1, null);
                                break;
                            }
                        } else if (!(tLObject instanceof s8d)) {
                            if (tLObject instanceof iqb) {
                                gg7.w1(gg3Var.a).f0(j, null, (iqb) tLObject, false, false);
                                break;
                            }
                        } else {
                            gg7.w1(gg3Var.a).f0(j, (s8d) tLObject, null, false, false);
                            break;
                        }
                    }
                }
                j = j2;
                if (!gg3Var.a2) {
                }
                break;
        }
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        gg3 gg3Var = this.b;
        aff G = gg3Var.R1.G(i - 1);
        if (G != null) {
            fg3 fg3Var = gg3Var.e2;
            fg3 fg3Var2 = gg3Var.d2;
            fg3 fg3Var3 = gg3Var.c2;
            fg3 fg3Var4 = gg3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = gg3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !gg3Var.j2;
                gg3Var.j2 = z2;
                ((ure) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    fg3Var3.g(i5);
                    return;
                }
                if (i4 == 1) {
                    fg3Var2.g(i5);
                    gg3Var.X0();
                    return;
                } else if (i2 == 3) {
                    fg3Var.g(i5);
                    gg3Var.X0();
                    return;
                } else {
                    if (i4 == 2) {
                        fg3Var4.g(i5);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gg3Var.getContext());
                        String M0 = rf6.M0(2131743132, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131743131, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        gg3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        gg3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        gg3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        gg3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        gg3Var.Y0();
                    }
                    gg3Var.R1.O(true);
                    return;
                }
                if (i3 == 40) {
                    gg3Var.s2 = !gg3Var.s2;
                    gg3Var.O0();
                    gg3Var.R1.O(true);
                    gg3Var.y0();
                    return;
                }
                if (i2 == 100) {
                    gg3Var.v2 = false;
                    boolean z3 = !gg3Var.w2;
                    gg3Var.w2 = z3;
                    gg3Var.x2 = z3;
                    gg3Var.O0();
                    gg3Var.R1.O(true);
                    gg3Var.y0();
                    gg3Var.X0();
                    return;
                }
                if (i3 == 38) {
                    boolean z4 = gg3Var.a2;
                    gg3Var.a2 = !z4;
                    boolean[] zArr = !z4 ? gg3Var.h2 : gg3Var.g2;
                    if (fg3Var4.g != 0) {
                        fg3Var4.e = zArr;
                        fg3Var4.h();
                        fg3Var4.i();
                    }
                    gg3Var.R1.O(true);
                    gg3Var.Y0();
                    return;
                }
                return;
            }
            if (i2 == 0) {
                fg3Var3.f();
                return;
            }
            if (i2 == 1) {
                fg3Var2.f();
                gg3Var.X0();
                return;
            }
            if (i2 == 3) {
                fg3Var.f();
                gg3Var.X0();
                return;
            }
            if (i2 == 2) {
                fg3Var4.f();
                return;
            }
            if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gg3Var.getContext());
                    String M02 = rf6.M0(2131743132, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = rf6.M0(2131743131, null);
                    alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                    bfVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    gg3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        gg3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        gg3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        gg3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        gg3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        gg3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        gg3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            gg3Var.Y0();
                        } else if (i2 == 14) {
                            if (tL_chatBannedRights.send_plain || gg3Var.p2.send_plain) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= gg3Var.R1.H.size()) {
                                        break;
                                    }
                                    aff G2 = gg3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        rc9 N = gg3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -gg3Var.z2;
                                            gg3Var.z2 = f3;
                                            pm.F3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                dy0.H.a();
                                return;
                            }
                            tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                            gg3Var.Y0();
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            gg3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                gg3Var.w2 = !gg3Var.w2;
                                gg3Var.X0();
                            } else if (i2 == 102) {
                                gg3Var.x2 = !gg3Var.x2;
                                gg3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                gg3Var.R1.O(z);
            }
        }
    }

    @Override // qi7
    public final void run(long j) {
        byte b = this.a;
        gg3 gg3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(wu1.ra(j));
                }
                gg3Var.dismiss();
                break;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(wu1.ra(j));
                }
                gg3Var.dismiss();
                break;
        }
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
