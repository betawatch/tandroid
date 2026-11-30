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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hg2 extends qa9 {
    public final Context c;
    public final /* synthetic */ lg2 d;

    public hg2(lg2 lg2Var, Context context) {
        this.d = lg2Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // qa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 16) {
            lg2 lg2Var = this.d;
            if (i == 7 || i == 14) {
                return gd2.w(2, lg2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((ul6) ub9Var.a).getCurrentObject();
                if (lg2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = ub9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == lg2Var.x0) {
                            return gd2.y(13, lg2Var.n);
                        }
                        if (b == lg2Var.J0) {
                            return gd2.y(2, lg2Var.n);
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
        lg2 lg2Var = this.d;
        int i2 = lg2Var.E0;
        if (i >= i2 && i < lg2Var.F0) {
            return (TLObject) lg2Var.F.get(i - i2);
        }
        int i3 = lg2Var.U0;
        if (i >= i3 && i < lg2Var.V0) {
            return (TLObject) lg2Var.H.get(i - i3);
        }
        int i4 = lg2Var.X0;
        if (i < i4 || i >= lg2Var.Y0) {
            return null;
        }
        return (TLObject) lg2Var.G.get(i - i4);
    }

    @Override // xa9
    public final int b() {
        return this.d.d1;
    }

    @Override // xa9
    public final int d(int i) {
        lg2 lg2Var = this.d;
        if (i == lg2Var.z0 || i == lg2Var.A0 || i == lg2Var.v0 || i == lg2Var.t0) {
            return 2;
        }
        if (i >= lg2Var.E0 && i < lg2Var.F0) {
            return 0;
        }
        if (i >= lg2Var.X0 && i < lg2Var.Y0) {
            return 0;
        }
        if (i >= lg2Var.U0 && i < lg2Var.V0) {
            return 0;
        }
        if (i == lg2Var.C0 || i == lg2Var.G0 || i == lg2Var.H0) {
            return 3;
        }
        if (i == lg2Var.D0 || i == lg2Var.S || i == lg2Var.N0 || i == lg2Var.s0 || i == lg2Var.p0) {
            return 5;
        }
        if (i == lg2Var.b1 || i == lg2Var.P0 || i == lg2Var.R0 || i == lg2Var.u0 || i == lg2Var.y0 || i == lg2Var.K0 || i == lg2Var.M0 || i == lg2Var.j1 || i == lg2Var.o0 || i == lg2Var.r0) {
            return 1;
        }
        if (i == lg2Var.c1) {
            return 4;
        }
        if (i == lg2Var.B0) {
            return 6;
        }
        if (i == lg2Var.g0 || i == lg2Var.h0 || i == lg2Var.m0 || i == lg2Var.i0 || i == lg2Var.j0 || i == lg2Var.T || i == lg2Var.e0 || i == lg2Var.f0 || i == lg2Var.l0 || i == lg2Var.Q0) {
            return 7;
        }
        if (i == lg2Var.Z0 || i == lg2Var.T0 || i == lg2Var.W0 || i == lg2Var.g1) {
            return 8;
        }
        if (i == lg2Var.O0) {
            return 9;
        }
        if (i == lg2Var.a1) {
            return 10;
        }
        if (i == lg2Var.f1) {
            return 11;
        }
        if (i == lg2Var.x0 || i == lg2Var.J0 || i == lg2Var.L0) {
            return 12;
        }
        if (lg2Var.p0(i)) {
            return 13;
        }
        if (i == lg2Var.U) {
            return 14;
        }
        if (i == lg2Var.S0) {
            return 15;
        }
        if (i == lg2Var.h1 || i == lg2Var.i1 || i == lg2Var.n0) {
            return 16;
        }
        return i == lg2Var.q0 ? 17 : 0;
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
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
        lg2 lg2Var = this.d;
        int i6 = ub9Var.f;
        View view = ub9Var.a;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                ul6 ul6Var = (ul6) view;
                ul6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < lg2Var.E0 || i >= (i2 = lg2Var.F0)) {
                    if (i >= lg2Var.U0 && i < (i2 = lg2Var.V0)) {
                        if (gd2.T(lg2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = lg2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (gd2.T(lg2Var.n)) {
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
                    long B1 = a77.B1(channelParticipant.peer);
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
                    j3 = B1;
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
                    M0 = lg2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = lg2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = lg2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    ul6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : xd6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = lg2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = xd6.M0(2131752485, null);
                                    } else {
                                        z5 = false;
                                        charSequence = xd6.a0(null, null, 2131751265, jfc.r(X1));
                                    }
                                    ul6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = xd6.M0(2131752389, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                ul6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = lg2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = xd6.a0(null, null, 2131743379, jfc.r(X12));
                            }
                            ul6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && lg2Var.E.view_messages != z11) {
                                sb.append(xd6.M0(2131743352, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && lg2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743342, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || lg2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && lg2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(xd6.M0(2131743347, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && lg2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(xd6.M0(2131743341, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && lg2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(xd6.M0(2131743348, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && lg2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(xd6.M0(2131743350, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && lg2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(xd6.M0(2131743340, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && lg2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(xd6.M0(2131743344, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743349, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && lg2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743343, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && lg2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743346, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && lg2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743355, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && lg2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743354, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && lg2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743353, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && lg2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743356, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && lg2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743345, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && lg2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(xd6.M0(2131743357, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        ul6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                fpb fpbVar = (fpb) view;
                if (i != lg2Var.y0) {
                    if (i != lg2Var.b1) {
                        if (i != lg2Var.P0) {
                            if (i != lg2Var.o0) {
                                if (i != lg2Var.r0) {
                                    if (i != lg2Var.K0) {
                                        if (i != lg2Var.M0) {
                                            if (i != lg2Var.u0) {
                                                if (i != lg2Var.R0) {
                                                    if (i == lg2Var.j1) {
                                                        fpbVar.setText(xd6.M0(lg2Var.v1 ? 2131752250 : 2131752254, null));
                                                        break;
                                                    }
                                                } else if (!lg2Var.r1) {
                                                    fpbVar.setText(xd6.M0(2131749154, null));
                                                    break;
                                                } else {
                                                    fpbVar.setText(xd6.M0(2131749153, null));
                                                    break;
                                                }
                                            } else {
                                                fpbVar.setText(xd6.M0(2131752855, null));
                                                break;
                                            }
                                        } else {
                                            fpbVar.setText(xd6.M0(2131752342, null));
                                            break;
                                        }
                                    } else {
                                        fpbVar.setText(xd6.M0(2131752368, null));
                                        break;
                                    }
                                } else {
                                    fpbVar.setText(xd6.a0(null, null, 2131749169, cc.I0(lg2Var.getMessagesController().l4.R1.f()), String.valueOf(((int) (lg2Var.getMessagesController().l4.B3.i * ((lg2Var.A1 * (lg2Var.getMessagesController().l4.R1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                fpbVar.setText(xd6.M0(2131749171, null));
                                break;
                            }
                        } else {
                            int m0 = lg2.m0(lg2Var.p1);
                            if (lg2Var.r != null && m0 != 0) {
                                fpbVar.setText(xd6.a0(null, null, 2131745027, m0 < 60 ? xd6.G(m0, "Seconds", new Object[0]) : m0 < 3600 ? xd6.G(m0 / 60, "Minutes", new Object[0]) : xd6.G((m0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                fpbVar.setText(xd6.M0(2131745028, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = lg2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!lg2Var.s || lg2Var.e1 != 0) {
                                        fpbVar.setText("");
                                        break;
                                    } else {
                                        fpbVar.setText(xd6.M0(2131752340, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (lg2Var.z0 == -1) {
                                fpbVar.setText("");
                                break;
                            } else if (!lg2Var.s) {
                                fpbVar.setText(xd6.M0(2131748391, "MegaAdminsInfo"));
                                break;
                            } else {
                                fpbVar.setText(xd6.M0(2131752482, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!lg2Var.s) {
                            if (!lg2Var.w) {
                                fpbVar.setText(xd6.M0(2131747959, null));
                                break;
                            } else {
                                fpbVar.setText(xd6.M0(2131747960, null));
                                break;
                            }
                        } else {
                            fpbVar.setText(xd6.M0(2131747961, null));
                            break;
                        }
                    }
                } else {
                    fpbVar.setText(xd6.M0(2131752429, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                rl6 rl6Var = (rl6) view;
                rl6Var.a(xrb.m6, xrb.G6);
                if (i != lg2Var.z0) {
                    if (i != lg2Var.v0) {
                        if (i != lg2Var.A0) {
                            if (i == lg2Var.t0) {
                                rl6Var.a(xrb.v6, xrb.u6);
                                rl6Var.b(R.drawable.msg_channel, 5, xd6.M0(2131752856, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            rl6Var.a(xrb.v6, xrb.u6);
                            if ((!lg2Var.Q || lg2Var.R) && lg2Var.Z0 == -1 && !lg2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            rl6Var.b(R.drawable.msg_link2, 5, xd6.M0(2131752366, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        rl6Var.b(R.drawable.msg_log, 5, xd6.M0(2131751036, null), lg2Var.x0 > lg2Var.v0);
                        break;
                    }
                } else {
                    int i12 = lg2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    rl6Var.a(xrb.v6, xrb.u6);
                                    if (lg2Var.A0 != -1 || ((!lg2Var.Q || lg2Var.R) && lg2Var.Z0 == -1 && !lg2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!lg2Var.s) {
                                        rl6Var.b(R.drawable.msg_contact_add, 5, xd6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        rl6Var.b(R.drawable.msg_contact_add, 5, xd6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                rl6Var.a(xrb.v6, xrb.u6);
                                rl6Var.b(R.drawable.msg_admin_add, 5, xd6.M0(2131752501, "ChannelAddAdmin"), !lg2Var.Q || lg2Var.R);
                                break;
                            }
                        } else {
                            rl6Var.b(R.drawable.msg_user_remove, 5, xd6.M0(2131752418, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        rl6Var.a(xrb.v6, xrb.u6);
                        rl6Var.b(R.drawable.msg_contact_add, 5, xd6.M0(2131752500, "ChannelAddException"), lg2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                oh5 oh5Var = (oh5) view;
                if (i != lg2Var.D0) {
                    if (i != lg2Var.S) {
                        if (i != lg2Var.N0) {
                            if (i != lg2Var.s0) {
                                if (i == lg2Var.p0) {
                                    oh5Var.setText(xd6.M0(2131749170, null));
                                    break;
                                }
                            } else {
                                oh5Var.setText(xd6.M0(2131752857, null));
                                break;
                            }
                        } else {
                            oh5Var.setText(xd6.M0(2131745030, null));
                            break;
                        }
                    } else {
                        oh5Var.setText(xd6.M0(lg2Var.w ? 2131751842 : 2131752294, null));
                        break;
                    }
                } else if (lg2Var.O != 0) {
                    oh5Var.setText(xd6.M0(2131752266, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = lg2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : lg2Var.F.size();
                    if (size == 0) {
                        oh5Var.setText(xd6.M0(2131752417, null));
                        break;
                    } else {
                        oh5Var.setText(xd6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                oqb oqbVar = (oqb) view;
                String M03 = xd6.M0(2131752419, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = lg2Var.r;
                oqbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                sob sobVar = (sob) view;
                sobVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = sobVar.getCheckBox();
                int i13 = xrb.r7;
                int i14 = xrb.V6;
                int i15 = xrb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = sobVar.getTag() != null && ((Integer) sobVar.getTag()).intValue() == i;
                sobVar.setTag(Integer.valueOf(i));
                if (i == lg2Var.g0) {
                    sobVar.d(xd6.M0(lg2Var.w ? 2131751924 : 2131743363, null), (lg2Var.E.change_info || gd2.t0(lg2Var.n)) ? false : true, lg2Var.l0 != -1, z27);
                } else if (i == lg2Var.m0) {
                    sobVar.d(xd6.M0(2131751923, null), !lg2Var.E.manage_linked_peers, false, z27);
                } else if (i == lg2Var.h0) {
                    sobVar.d(xd6.M0(2131743358, "UserRestrictionsInviteUsers"), !lg2Var.E.invite_users, true, z27);
                } else if (i == lg2Var.i0) {
                    sobVar.d(xd6.M0(2131743339, null), (lg2Var.E.pin_messages || gd2.t0(lg2Var.n)) ? false : true, true, z27);
                } else if (i == lg2Var.j0) {
                    sobVar.d(xd6.M0(2131743360, null), !lg2Var.E.edit_rank, true, z27);
                } else if (i == lg2Var.T) {
                    sobVar.d(xd6.M0(2131743332, "UserRestrictionsSendText"), !lg2Var.E.send_plain, true, z27);
                } else if (i == lg2Var.Q0) {
                    sobVar.d(xd6.M0(2131749155, null), lg2Var.r1, false, z27);
                    sobVar.getCheckBox().setDrawIconType(0);
                    sobVar.getCheckBox().d(xrb.M6, xrb.N6, i15, i15);
                } else if (i == lg2Var.U) {
                    int n0 = lg2.n0(lg2Var.E);
                    sobVar.d(xd6.M0(2131743337, "UserRestrictionsSendMedia"), n0 > 0, true, z27);
                    Locale locale = Locale.US;
                    sobVar.a(new zt4(this, sobVar, false, (byte) 5), dp1.n(n0, "/10"), !lg2Var.l1);
                } else if (i == lg2Var.e0) {
                    sobVar.d(xd6.M0(2131743333, "UserRestrictionsSendStickers"), !lg2Var.E.send_stickers, true, z27);
                } else if (i == lg2Var.f0) {
                    sobVar.d(xd6.M0(2131743359, "UserRestrictionsEmbedLinks"), !lg2Var.E.embed_links, true, z27);
                } else if (i == lg2Var.d0) {
                    sobVar.d(xd6.M0(2131743335, "UserRestrictionsSendPollsShort"), !lg2Var.E.send_polls, true, false);
                } else if (i == lg2Var.l0) {
                    sobVar.d(xd6.M0(2131751657, "CreateTopicsPermission"), !lg2Var.E.manage_topics, false, z27);
                }
                if (i == lg2Var.i0 || i == lg2Var.g0) {
                    i5 = ((e) lg2Var).currentAccount;
                    if (gd2.Z(i5, lg2Var.N)) {
                        sobVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!gd2.w(2, lg2Var.n)) {
                    sobVar.setIcon(0);
                    break;
                } else if ((i == lg2Var.h0 && !gd2.y(3, lg2Var.n)) || ((i == lg2Var.i0 && !gd2.y(0, lg2Var.n)) || ((i == lg2Var.g0 && !gd2.y(1, lg2Var.n)) || ((i == lg2Var.l0 && !gd2.y(15, lg2Var.n)) || (gd2.t0(lg2Var.n) && (i == lg2Var.i0 || i == lg2Var.g0)))))) {
                    sobVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    sobVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                p75 p75Var = (p75) view;
                if (i != lg2Var.Z0) {
                    if (i != lg2Var.W0) {
                        if (i != lg2Var.T0) {
                            if (i == lg2Var.g1) {
                                p75Var.setText("");
                                break;
                            }
                        } else if (gd2.T(lg2Var.n) && !lg2Var.n.megagroup) {
                            p75Var.setText(xd6.M0(2131752390, "ChannelContacts"));
                            break;
                        } else {
                            p75Var.setText(xd6.M0(2131749202, "GroupContacts"));
                            break;
                        }
                    } else {
                        p75Var.setText(xd6.M0(2131752414, "ChannelBots"));
                        break;
                    }
                } else if (gd2.T(lg2Var.n) && !lg2Var.n.megagroup) {
                    p75Var.setText(xd6.M0(2131752296, "ChannelOtherSubscribers"));
                    break;
                } else {
                    p75Var.setText(xd6.M0(2131752298, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                ul4 ul4Var = (ul4) view;
                if (lg2Var.O != 0) {
                    ul4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = lg2Var.r;
                    ul4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                pob pobVar = (pob) view;
                if (i != lg2Var.x0) {
                    if (i != lg2Var.J0) {
                        if (i == lg2Var.L0) {
                            pobVar.getCheckBox().setIcon(0);
                            String M04 = xd6.M0(2131752343, null);
                            TLRPC.Chat chat = lg2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            pobVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = pobVar.getCheckBox();
                        if (gd2.y(2, lg2Var.n) && ((chatFull = lg2Var.r) == null || chatFull.participants_hidden || lg2Var.l0() >= lg2Var.getMessagesController().l4.A1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = xd6.M0(2131752369, null);
                        TLRPC.ChatFull chatFull6 = lg2Var.r;
                        pobVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = pobVar.getCheckBox();
                    if (gd2.y(13, lg2Var.n) && ((chatFull2 = lg2Var.r) == null || chatFull2.antispam || lg2Var.l0() >= lg2Var.getMessagesController().l4.z1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = xd6.M0(2131752434, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = lg2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    pobVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ch2 ch2Var = (ch2) view;
                boolean z28 = ch2Var.getTag() != null && ((Integer) ch2Var.getTag()).intValue() == i;
                ch2Var.setTag(Integer.valueOf(i));
                if (i != lg2Var.V) {
                    if (i != lg2Var.W) {
                        if (i != lg2Var.X) {
                            if (i != lg2Var.Y) {
                                if (i != lg2Var.Z) {
                                    if (i != lg2Var.a0) {
                                        if (i != lg2Var.b0) {
                                            if (i != lg2Var.c0) {
                                                if (i != lg2Var.k0) {
                                                    if (i != lg2Var.d0) {
                                                        ch2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ch2Var.e(xd6.M0(2131745322, "SendMediaPolls"), "", !lg2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ch2Var.e(xd6.M0(2131743334, null), "", !lg2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = xd6.M0(2131745330, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = lg2Var.E;
                                                ch2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ch2Var.e(xd6.M0(2131745326, "SendMediaPermissionRound"), "", !lg2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ch2Var.e(xd6.M0(2131745323, "SendMediaPermissionVoice"), "", !lg2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ch2Var.e(xd6.M0(2131745329, "SendMediaPermissionFiles"), "", !lg2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ch2Var.e(xd6.M0(2131745328, "SendMediaPermissionMusic"), "", !lg2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ch2Var.e(xd6.M0(2131745325, "SendMediaPermissionStickersGifs"), "", !lg2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ch2Var.e(xd6.M0(2131745324, "SendMediaPermissionVideos"), "", !lg2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ch2Var.e(xd6.M0(2131745327, "SendMediaPermissionPhotos"), "", !lg2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                tob tobVar = (tob) view;
                if (i != lg2Var.h1) {
                    if (i != lg2Var.i1) {
                        if (i == lg2Var.n0) {
                            tobVar.f(xd6.M0(2131749172, null), lg2Var.y1, false);
                            break;
                        }
                    } else {
                        tobVar.f(xd6.M0(2131752251, null), lg2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = xd6.M0(2131752253, null);
                    boolean z29 = lg2Var.v1;
                    tobVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                wqa wqaVar = (wqa) view;
                if (i == lg2Var.q0) {
                    int[] a = wqa.a(new int[]{1, 10, 50, 100, lq7.d3, lq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) lg2Var.getMessagesController().l4.Q1.f());
                    int k = (int) Utilities.k(lg2Var.A1, lg2Var.getMessagesController().l4.Q1.f(), 1L);
                    h22 h22Var = new h22((byte) 10);
                    vqa vqaVar = new vqa();
                    vqaVar.c = a;
                    vqaVar.d = (byte) 20;
                    vqaVar.e = h22Var;
                    wqaVar.d(k, vqaVar, new df2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        lg2 lg2Var = this.d;
        switch (i) {
            case 0:
                int i2 = lg2Var.O;
                ul6 ul6Var = new ul6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, lg2Var.e1 == 0, null);
                ul6Var.setDelegate(new gg2(this, false ? 1 : 0));
                view2 = ul6Var;
                view = view2;
                break;
            case 1:
                view = new fpb(context);
                break;
            case 2:
                view = new rl6(context);
                break;
            case 3:
                view = new kga(context, (jl9) null);
                break;
            case 4:
                fpb fpbVar = new fpb(context);
                if (!lg2Var.s) {
                    if (!lg2Var.w) {
                        fpbVar.setText(xd6.M0(2131747959, null));
                        view = fpbVar;
                        break;
                    } else {
                        fpbVar.setText(xd6.M0(2131747960, null));
                        view = fpbVar;
                        break;
                    }
                } else {
                    fpbVar.setText(xd6.M0(2131747961, null));
                    view = fpbVar;
                    break;
                }
            case 5:
                oh5 oh5Var = new oh5(this.c, xrb.L6, 21, 11, false, null);
                oh5Var.setHeight(43);
                view2 = oh5Var;
                view = view2;
                break;
            case 6:
                view = new oqb(context);
                break;
            case 7:
            case 14:
                view = new sob(context);
                break;
            case 8:
                trbVar = ((e) lg2Var).resourceProvider;
                View p75Var = new p75(26, trbVar, context);
                p75Var.setBackground(null);
                view = p75Var;
                break;
            case 9:
            default:
                uqa uqaVar = new uqa(context, null);
                uqaVar.b(lg2Var.p1, null, xd6.M0(2131745025, "SlowmodeOff"), xd6.a0(null, null, 2131745024, 5), xd6.a0(null, null, 2131745024, 10), xd6.a0(null, null, 2131745024, 30), xd6.a0(null, null, 2131745026, 1), xd6.a0(null, null, 2131745026, 5), xd6.a0(null, null, 2131745026, 15), xd6.a0(null, null, 2131745029, 1));
                uqaVar.setCallback(new gg2(this, b));
                view = uqaVar;
                break;
            case 10:
                view = new cd6(context, hl.M(40.0f), hl.M(120.0f));
                break;
            case 11:
                ul4 ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(6);
                ul4Var.x = false;
                ul4Var.setUseHeaderOffset(false);
                ul4Var.setPaddingLeft(hl.M(5.0f));
                gb9 gb9Var = new gb9(-1, -1);
                int M = hl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) gb9Var).topMargin = hl.M(30.0f);
                ul4Var.setLayoutParams(gb9Var);
                view = ul4Var;
                break;
            case 12:
                pob pobVar = new pob(23, lg2Var.getResourceProvider(), this.c, false, true);
                pobVar.w = (byte) 50;
                view = pobVar;
                break;
            case 13:
                ch2 ch2Var = new ch2(this.c, 4, 21, false, lg2Var.getResourceProvider());
                ch2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ch2Var.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                ch2Var.setEnabled(true);
                view = ch2Var;
                break;
            case 15:
                uqa uqaVar2 = new uqa(context, null);
                Drawable[] drawableArr = {lg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), lg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), lg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), lg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), lg2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = lg2Var.s1;
                uqaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                uqaVar2.setCallback(new gg2(this, r5));
                view2 = uqaVar2;
                view = view2;
                break;
            case 16:
                view = new tob(context, lg2Var.getResourceProvider());
                break;
            case 17:
                view = new wqa(context, lg2Var.getResourceProvider());
                break;
        }
        return new ba9(view);
    }
}
