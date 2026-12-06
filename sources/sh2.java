// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sh2 extends be9 {
    public final Context c;
    public final /* synthetic */ wh2 d;

    public sh2(wh2 wh2Var, Context context) {
        this.d = wh2Var;
        this.c = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // be9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 16) {
            wh2 wh2Var = this.d;
            if (i == 7 || i == 14) {
                return se2.w(2, wh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((co6) ef9Var.a).getCurrentObject();
                if (wh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = ef9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == wh2Var.x0) {
                            return se2.y(13, wh2Var.n);
                        }
                        if (b == wh2Var.J0) {
                            return se2.y(2, wh2Var.n);
                        }
                    }
                    if (i != 13) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final TLObject E(int i) {
        wh2 wh2Var = this.d;
        int i2 = wh2Var.E0;
        if (i >= i2 && i < wh2Var.F0) {
            return (TLObject) wh2Var.F.get(i - i2);
        }
        int i3 = wh2Var.U0;
        if (i >= i3 && i < wh2Var.V0) {
            return (TLObject) wh2Var.H.get(i - i3);
        }
        int i4 = wh2Var.X0;
        if (i < i4 || i >= wh2Var.Y0) {
            return null;
        }
        return (TLObject) wh2Var.G.get(i - i4);
    }

    @Override // ie9
    public final int b() {
        return this.d.d1;
    }

    @Override // ie9
    public final int d(int i) {
        wh2 wh2Var = this.d;
        if (i == wh2Var.z0 || i == wh2Var.A0 || i == wh2Var.v0 || i == wh2Var.t0) {
            return 2;
        }
        if (i >= wh2Var.E0 && i < wh2Var.F0) {
            return 0;
        }
        if (i >= wh2Var.X0 && i < wh2Var.Y0) {
            return 0;
        }
        if (i >= wh2Var.U0 && i < wh2Var.V0) {
            return 0;
        }
        if (i == wh2Var.C0 || i == wh2Var.G0 || i == wh2Var.H0) {
            return 3;
        }
        if (i == wh2Var.D0 || i == wh2Var.S || i == wh2Var.N0 || i == wh2Var.s0 || i == wh2Var.p0) {
            return 5;
        }
        if (i == wh2Var.b1 || i == wh2Var.P0 || i == wh2Var.R0 || i == wh2Var.u0 || i == wh2Var.y0 || i == wh2Var.K0 || i == wh2Var.M0 || i == wh2Var.j1 || i == wh2Var.o0 || i == wh2Var.r0) {
            return 1;
        }
        if (i == wh2Var.c1) {
            return 4;
        }
        if (i == wh2Var.B0) {
            return 6;
        }
        if (i == wh2Var.g0 || i == wh2Var.h0 || i == wh2Var.m0 || i == wh2Var.i0 || i == wh2Var.j0 || i == wh2Var.T || i == wh2Var.e0 || i == wh2Var.f0 || i == wh2Var.l0 || i == wh2Var.Q0) {
            return 7;
        }
        if (i == wh2Var.Z0 || i == wh2Var.T0 || i == wh2Var.W0 || i == wh2Var.g1) {
            return 8;
        }
        if (i == wh2Var.O0) {
            return 9;
        }
        if (i == wh2Var.a1) {
            return 10;
        }
        if (i == wh2Var.f1) {
            return 11;
        }
        if (i == wh2Var.x0 || i == wh2Var.J0 || i == wh2Var.L0) {
            return 12;
        }
        if (wh2Var.q0(i)) {
            return 13;
        }
        if (i == wh2Var.U) {
            return 14;
        }
        if (i == wh2Var.S0) {
            return 15;
        }
        if (i == wh2Var.h1 || i == wh2Var.i1 || i == wh2Var.n0) {
            return 16;
        }
        return i == wh2Var.q0 ? 17 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:472:0x0867, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0880, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x087e, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0bd6  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        int i2;
        Object[] objArr;
        long j;
        boolean z;
        long j2;
        int i3;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z3;
        long j3;
        long j4;
        boolean z4;
        int i4;
        Object[] objArr2;
        TLObject M0;
        boolean z5;
        CharSequence charSequence;
        TLRPC.User X1;
        CharSequence M02;
        boolean z6;
        CharSequence charSequence2;
        CharSequence charSequence3;
        TLRPC.User X12;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        wh2 wh2Var = this.d;
        int i6 = ef9Var.f;
        View view = ef9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                co6 co6Var = (co6) view;
                co6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < wh2Var.E0 || i >= (i2 = wh2Var.F0)) {
                    if (i >= wh2Var.U0 && i < (i2 = wh2Var.V0)) {
                        if (se2.T(wh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = wh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (se2.T(wh2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof TLRPC.User) {
                    long j5 = ((TLRPC.User) E).id;
                    z = false;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                    j = 0;
                    j2 = 0;
                    tL_chatBannedRights = null;
                    j3 = j5;
                    j4 = 0;
                } else if (E instanceof TLRPC.ChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                    long C1 = k97.C1(channelParticipant.peer);
                    j = 0;
                    long j6 = channelParticipant.kicked_by;
                    j4 = channelParticipant.promoted_by;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = channelParticipant.banned_rights;
                    int i8 = channelParticipant.date;
                    boolean z8 = channelParticipant instanceof TLRPC.TL_channelParticipantBanned;
                    boolean z9 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                    z = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    tL_chatBannedRights = tL_chatBannedRights3;
                    z2 = z9;
                    j3 = C1;
                    j2 = j6;
                    i3 = i8;
                    z3 = z8;
                } else {
                    j = 0;
                    if (E instanceof TLRPC.ChatParticipant) {
                        TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) E;
                        long j7 = chatParticipant.user_id;
                        int i9 = chatParticipant.date;
                        boolean z10 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        z = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        j2 = 0;
                        i3 = i9;
                        z2 = z10;
                        tL_chatBannedRights = null;
                        z3 = false;
                        j3 = j7;
                        j4 = 0;
                    }
                }
                if (j3 > j) {
                    z4 = z;
                    M0 = wh2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = wh2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = wh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    co6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : fg6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = wh2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = fg6.M0(2131752486, null);
                                    } else {
                                        z5 = false;
                                        charSequence = fg6.a0(null, null, 2131751266, ijc.r(X1));
                                    }
                                    co6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = fg6.M0(2131752390, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                co6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = wh2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = fg6.a0(null, null, 2131743329, ijc.r(X12));
                            }
                            co6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && wh2Var.E.view_messages != z11) {
                                sb.append(fg6.M0(2131743302, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && wh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743292, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || wh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && wh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fg6.M0(2131743297, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && wh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fg6.M0(2131743291, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && wh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fg6.M0(2131743298, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && wh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fg6.M0(2131743300, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && wh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fg6.M0(2131743290, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && wh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(fg6.M0(2131743294, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743299, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && wh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743293, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && wh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743296, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && wh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743305, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && wh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743304, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && wh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743303, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && wh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743306, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && wh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743295, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && wh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(fg6.M0(2131743307, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        co6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                atb atbVar = (atb) view;
                if (i != wh2Var.y0) {
                    if (i != wh2Var.b1) {
                        if (i != wh2Var.P0) {
                            if (i != wh2Var.o0) {
                                if (i != wh2Var.r0) {
                                    if (i != wh2Var.K0) {
                                        if (i != wh2Var.M0) {
                                            if (i != wh2Var.u0) {
                                                if (i != wh2Var.R0) {
                                                    if (i == wh2Var.j1) {
                                                        atbVar.setText(fg6.M0(wh2Var.v1 ? 2131752251 : 2131752255, null));
                                                        break;
                                                    }
                                                } else if (!wh2Var.r1) {
                                                    atbVar.setText(fg6.M0(2131749155, null));
                                                    break;
                                                } else {
                                                    atbVar.setText(fg6.M0(2131749154, null));
                                                    break;
                                                }
                                            } else {
                                                atbVar.setText(fg6.M0(2131752856, null));
                                                break;
                                            }
                                        } else {
                                            atbVar.setText(fg6.M0(2131752343, null));
                                            break;
                                        }
                                    } else {
                                        atbVar.setText(fg6.M0(2131752369, null));
                                        break;
                                    }
                                } else {
                                    atbVar.setText(fg6.a0(null, null, 2131749170, ec.J0(wh2Var.getMessagesController().n4.T1.f()), String.valueOf(((int) (wh2Var.getMessagesController().n4.D3.i * ((wh2Var.A1 * (wh2Var.getMessagesController().n4.T1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                atbVar.setText(fg6.M0(2131749172, null));
                                break;
                            }
                        } else {
                            int n0 = wh2.n0(wh2Var.p1);
                            if (wh2Var.r != null && n0 != 0) {
                                atbVar.setText(fg6.a0(null, null, 2131744980, n0 < 60 ? fg6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? fg6.G(n0 / 60, "Minutes", new Object[0]) : fg6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                atbVar.setText(fg6.M0(2131744981, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = wh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!wh2Var.s || wh2Var.e1 != 0) {
                                        atbVar.setText("");
                                        break;
                                    } else {
                                        atbVar.setText(fg6.M0(2131752341, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (wh2Var.z0 == -1) {
                                atbVar.setText("");
                                break;
                            } else if (!wh2Var.s) {
                                atbVar.setText(fg6.M0(2131748389, "MegaAdminsInfo"));
                                break;
                            } else {
                                atbVar.setText(fg6.M0(2131752483, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!wh2Var.s) {
                            if (!wh2Var.w) {
                                atbVar.setText(fg6.M0(2131747915, null));
                                break;
                            } else {
                                atbVar.setText(fg6.M0(2131747916, null));
                                break;
                            }
                        } else {
                            atbVar.setText(fg6.M0(2131747917, null));
                            break;
                        }
                    }
                } else {
                    atbVar.setText(fg6.M0(2131752430, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                zn6 zn6Var = (zn6) view;
                zn6Var.a(svb.m6, svb.G6);
                if (i != wh2Var.z0) {
                    if (i != wh2Var.v0) {
                        if (i != wh2Var.A0) {
                            if (i == wh2Var.t0) {
                                zn6Var.a(svb.v6, svb.u6);
                                zn6Var.b(R.drawable.msg_channel, 5, fg6.M0(2131752857, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            zn6Var.a(svb.v6, svb.u6);
                            if ((!wh2Var.Q || wh2Var.R) && wh2Var.Z0 == -1 && !wh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            zn6Var.b(R.drawable.msg_link2, 5, fg6.M0(2131752367, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        zn6Var.b(R.drawable.msg_log, 5, fg6.M0(2131751037, null), wh2Var.x0 > wh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = wh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    zn6Var.a(svb.v6, svb.u6);
                                    if (wh2Var.A0 != -1 || ((!wh2Var.Q || wh2Var.R) && wh2Var.Z0 == -1 && !wh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!wh2Var.s) {
                                        zn6Var.b(R.drawable.msg_contact_add, 5, fg6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        zn6Var.b(R.drawable.msg_contact_add, 5, fg6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                zn6Var.a(svb.v6, svb.u6);
                                zn6Var.b(R.drawable.msg_admin_add, 5, fg6.M0(2131752502, "ChannelAddAdmin"), !wh2Var.Q || wh2Var.R);
                                break;
                            }
                        } else {
                            zn6Var.b(R.drawable.msg_user_remove, 5, fg6.M0(2131752419, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        zn6Var.a(svb.v6, svb.u6);
                        zn6Var.b(R.drawable.msg_contact_add, 5, fg6.M0(2131752501, "ChannelAddException"), wh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                vj5 vj5Var = (vj5) view;
                if (i != wh2Var.D0) {
                    if (i != wh2Var.S) {
                        if (i != wh2Var.N0) {
                            if (i != wh2Var.s0) {
                                if (i == wh2Var.p0) {
                                    vj5Var.setText(fg6.M0(2131749171, null));
                                    break;
                                }
                            } else {
                                vj5Var.setText(fg6.M0(2131752858, null));
                                break;
                            }
                        } else {
                            vj5Var.setText(fg6.M0(2131744983, null));
                            break;
                        }
                    } else {
                        vj5Var.setText(fg6.M0(wh2Var.w ? 2131751843 : 2131752295, null));
                        break;
                    }
                } else if (wh2Var.O != 0) {
                    vj5Var.setText(fg6.M0(2131752267, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = wh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : wh2Var.F.size();
                    if (size == 0) {
                        vj5Var.setText(fg6.M0(2131752418, null));
                        break;
                    } else {
                        vj5Var.setText(fg6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                iub iubVar = (iub) view;
                String M03 = fg6.M0(2131752420, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = wh2Var.r;
                iubVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                nsb nsbVar = (nsb) view;
                nsbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = nsbVar.getCheckBox();
                int i13 = svb.r7;
                int i14 = svb.V6;
                int i15 = svb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = nsbVar.getTag() != null && ((Integer) nsbVar.getTag()).intValue() == i;
                nsbVar.setTag(Integer.valueOf(i));
                if (i == wh2Var.g0) {
                    nsbVar.d(fg6.M0(wh2Var.w ? 2131751925 : 2131743313, null), (wh2Var.E.change_info || se2.t0(wh2Var.n)) ? false : true, wh2Var.l0 != -1, z27);
                } else if (i == wh2Var.m0) {
                    nsbVar.d(fg6.M0(2131751924, null), !wh2Var.E.manage_linked_peers, false, z27);
                } else if (i == wh2Var.h0) {
                    nsbVar.d(fg6.M0(2131743308, "UserRestrictionsInviteUsers"), !wh2Var.E.invite_users, true, z27);
                } else if (i == wh2Var.i0) {
                    nsbVar.d(fg6.M0(2131743289, null), (wh2Var.E.pin_messages || se2.t0(wh2Var.n)) ? false : true, true, z27);
                } else if (i == wh2Var.j0) {
                    nsbVar.d(fg6.M0(2131743310, null), !wh2Var.E.edit_rank, true, z27);
                } else if (i == wh2Var.T) {
                    nsbVar.d(fg6.M0(2131743282, "UserRestrictionsSendText"), !wh2Var.E.send_plain, true, z27);
                } else if (i == wh2Var.Q0) {
                    nsbVar.d(fg6.M0(2131749156, null), wh2Var.r1, false, z27);
                    nsbVar.getCheckBox().setDrawIconType(0);
                    nsbVar.getCheckBox().d(svb.M6, svb.N6, i15, i15);
                } else if (i == wh2Var.U) {
                    int o0 = wh2.o0(wh2Var.E);
                    nsbVar.d(fg6.M0(2131743287, "UserRestrictionsSendMedia"), o0 > 0, true, z27);
                    Locale locale = Locale.US;
                    nsbVar.a(new dw4(this, nsbVar, r12, b), iq1.p(o0, "/10"), !wh2Var.l1);
                } else if (i == wh2Var.e0) {
                    nsbVar.d(fg6.M0(2131743283, "UserRestrictionsSendStickers"), !wh2Var.E.send_stickers, true, z27);
                } else if (i == wh2Var.f0) {
                    nsbVar.d(fg6.M0(2131743309, "UserRestrictionsEmbedLinks"), !wh2Var.E.embed_links, true, z27);
                } else if (i == wh2Var.d0) {
                    nsbVar.d(fg6.M0(2131743285, "UserRestrictionsSendPollsShort"), !wh2Var.E.send_polls, true, false);
                } else if (i == wh2Var.l0) {
                    nsbVar.d(fg6.M0(2131751658, "CreateTopicsPermission"), !wh2Var.E.manage_topics, false, z27);
                }
                if (i == wh2Var.i0 || i == wh2Var.g0) {
                    i5 = ((e) wh2Var).currentAccount;
                    if (se2.Z(i5, wh2Var.N)) {
                        nsbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!se2.w(2, wh2Var.n)) {
                    nsbVar.setIcon(0);
                    break;
                } else if ((i == wh2Var.h0 && !se2.y(3, wh2Var.n)) || ((i == wh2Var.i0 && !se2.y(0, wh2Var.n)) || ((i == wh2Var.g0 && !se2.y(1, wh2Var.n)) || ((i == wh2Var.l0 && !se2.y(15, wh2Var.n)) || (se2.t0(wh2Var.n) && (i == wh2Var.i0 || i == wh2Var.g0)))))) {
                    nsbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    nsbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                w95 w95Var = (w95) view;
                if (i != wh2Var.Z0) {
                    if (i != wh2Var.W0) {
                        if (i != wh2Var.T0) {
                            if (i == wh2Var.g1) {
                                w95Var.setText("");
                                break;
                            }
                        } else if (se2.T(wh2Var.n) && !wh2Var.n.megagroup) {
                            w95Var.setText(fg6.M0(2131752391, "ChannelContacts"));
                            break;
                        } else {
                            w95Var.setText(fg6.M0(2131749203, "GroupContacts"));
                            break;
                        }
                    } else {
                        w95Var.setText(fg6.M0(2131752415, "ChannelBots"));
                        break;
                    }
                } else if (se2.T(wh2Var.n) && !wh2Var.n.megagroup) {
                    w95Var.setText(fg6.M0(2131752297, "ChannelOtherSubscribers"));
                    break;
                } else {
                    w95Var.setText(fg6.M0(2131752299, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                wn4 wn4Var = (wn4) view;
                if (wh2Var.O != 0) {
                    wn4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = wh2Var.r;
                    wn4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                ksb ksbVar = (ksb) view;
                if (i != wh2Var.x0) {
                    if (i != wh2Var.J0) {
                        if (i == wh2Var.L0) {
                            ksbVar.getCheckBox().setIcon(0);
                            String M04 = fg6.M0(2131752344, null);
                            TLRPC.Chat chat = wh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            ksbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = ksbVar.getCheckBox();
                        if (se2.y(2, wh2Var.n) && ((chatFull = wh2Var.r) == null || chatFull.participants_hidden || wh2Var.m0() >= wh2Var.getMessagesController().n4.C1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = fg6.M0(2131752370, null);
                        TLRPC.ChatFull chatFull6 = wh2Var.r;
                        ksbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = ksbVar.getCheckBox();
                    if (se2.y(13, wh2Var.n) && ((chatFull2 = wh2Var.r) == null || chatFull2.antispam || wh2Var.m0() >= wh2Var.getMessagesController().n4.B1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = fg6.M0(2131752435, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = wh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    ksbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ni2 ni2Var = (ni2) view;
                boolean z28 = ni2Var.getTag() != null && ((Integer) ni2Var.getTag()).intValue() == i;
                ni2Var.setTag(Integer.valueOf(i));
                if (i != wh2Var.V) {
                    if (i != wh2Var.W) {
                        if (i != wh2Var.X) {
                            if (i != wh2Var.Y) {
                                if (i != wh2Var.Z) {
                                    if (i != wh2Var.a0) {
                                        if (i != wh2Var.b0) {
                                            if (i != wh2Var.c0) {
                                                if (i != wh2Var.k0) {
                                                    if (i != wh2Var.d0) {
                                                        ni2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ni2Var.e(fg6.M0(2131745275, "SendMediaPolls"), "", !wh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ni2Var.e(fg6.M0(2131743284, null), "", !wh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = fg6.M0(2131745283, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = wh2Var.E;
                                                ni2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ni2Var.e(fg6.M0(2131745279, "SendMediaPermissionRound"), "", !wh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ni2Var.e(fg6.M0(2131745276, "SendMediaPermissionVoice"), "", !wh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ni2Var.e(fg6.M0(2131745282, "SendMediaPermissionFiles"), "", !wh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ni2Var.e(fg6.M0(2131745281, "SendMediaPermissionMusic"), "", !wh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ni2Var.e(fg6.M0(2131745278, "SendMediaPermissionStickersGifs"), "", !wh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ni2Var.e(fg6.M0(2131745277, "SendMediaPermissionVideos"), "", !wh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ni2Var.e(fg6.M0(2131745280, "SendMediaPermissionPhotos"), "", !wh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                osb osbVar = (osb) view;
                if (i != wh2Var.h1) {
                    if (i != wh2Var.i1) {
                        if (i == wh2Var.n0) {
                            osbVar.f(fg6.M0(2131749173, null), wh2Var.y1, false);
                            break;
                        }
                    } else {
                        osbVar.f(fg6.M0(2131752252, null), wh2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = fg6.M0(2131752254, null);
                    boolean z29 = wh2Var.v1;
                    osbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                pua puaVar = (pua) view;
                if (i == wh2Var.q0) {
                    int[] a = pua.a(new int[]{1, 10, 50, 100, yt7.d3, yt7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) wh2Var.getMessagesController().n4.S1.f());
                    int k = (int) Utilities.k(wh2Var.A1, wh2Var.getMessagesController().n4.S1.f(), 1L);
                    p32 p32Var = new p32((byte) 10);
                    oua ouaVar = new oua();
                    ouaVar.c = a;
                    ouaVar.d = (byte) 20;
                    ouaVar.e = p32Var;
                    puaVar.d(k, ouaVar, new og2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        wh2 wh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = wh2Var.O;
                co6 co6Var = new co6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, wh2Var.e1 == 0, null);
                co6Var.setDelegate(new rh2(this, false ? 1 : 0));
                view2 = co6Var;
                view = view2;
                break;
            case 1:
                view = new atb(context);
                break;
            case 2:
                view = new zn6(context, null);
                break;
            case 3:
                view = new xja(context, (to9) null);
                break;
            case 4:
                atb atbVar = new atb(context);
                if (!wh2Var.s) {
                    if (!wh2Var.w) {
                        atbVar.setText(fg6.M0(2131747915, null));
                        view = atbVar;
                        break;
                    } else {
                        atbVar.setText(fg6.M0(2131747916, null));
                        view = atbVar;
                        break;
                    }
                } else {
                    atbVar.setText(fg6.M0(2131747917, null));
                    view = atbVar;
                    break;
                }
            case 5:
                vj5 vj5Var = new vj5(this.c, svb.L6, 21, 11, false, null);
                vj5Var.setHeight(43);
                view2 = vj5Var;
                view = view2;
                break;
            case 6:
                view = new iub(context);
                break;
            case 7:
            case 14:
                view = new nsb(context);
                break;
            case 8:
                nvbVar = ((e) wh2Var).resourceProvider;
                View w95Var = new w95(26, nvbVar, context);
                w95Var.setBackground(null);
                view = w95Var;
                break;
            case 9:
            default:
                nua nuaVar = new nua(context, null);
                nuaVar.b(wh2Var.p1, null, fg6.M0(2131744978, "SlowmodeOff"), fg6.a0(null, null, 2131744977, 5), fg6.a0(null, null, 2131744977, 10), fg6.a0(null, null, 2131744977, 30), fg6.a0(null, null, 2131744979, 1), fg6.a0(null, null, 2131744979, 5), fg6.a0(null, null, 2131744979, 15), fg6.a0(null, null, 2131744982, 1));
                nuaVar.setCallback(new rh2(this, b));
                view = nuaVar;
                break;
            case 10:
                view = new kf6(context, ul.M(40.0f), ul.M(120.0f));
                break;
            case 11:
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(6);
                wn4Var.x = false;
                wn4Var.setUseHeaderOffset(false);
                wn4Var.setPaddingLeft(ul.M(5.0f));
                qe9 qe9Var = new qe9(-1, -1);
                int M = ul.M(12.0f);
                ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) qe9Var).topMargin = ul.M(30.0f);
                wn4Var.setLayoutParams(qe9Var);
                view = wn4Var;
                break;
            case 12:
                ksb ksbVar = new ksb(23, wh2Var.getResourceProvider(), this.c, false, true);
                ksbVar.w = (byte) 50;
                view = ksbVar;
                break;
            case 13:
                ni2 ni2Var = new ni2(this.c, 4, 21, false, wh2Var.getResourceProvider());
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                ni2Var.setEnabled(true);
                view = ni2Var;
                break;
            case 15:
                nua nuaVar2 = new nua(context, null);
                Drawable[] drawableArr = {wh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), wh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), wh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), wh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), wh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = wh2Var.s1;
                nuaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                nuaVar2.setCallback(new rh2(this, r5));
                view2 = nuaVar2;
                view = view2;
                break;
            case 16:
                view = new osb(context, wh2Var.getResourceProvider());
                break;
            case 17:
                view = new pua(context, wh2Var.getResourceProvider());
                break;
        }
        return new md9(view);
    }
}
