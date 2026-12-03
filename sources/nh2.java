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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nh2 extends kc9 {
    public final Context c;
    public final /* synthetic */ rh2 d;

    public nh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // kc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 16) {
            rh2 rh2Var = this.d;
            if (i == 7 || i == 14) {
                return ne2.w(2, rh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((kn6) od9Var.a).getCurrentObject();
                if (rh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = od9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == rh2Var.x0) {
                            return ne2.y(13, rh2Var.n);
                        }
                        if (b == rh2Var.J0) {
                            return ne2.y(2, rh2Var.n);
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
        rh2 rh2Var = this.d;
        int i2 = rh2Var.E0;
        if (i >= i2 && i < rh2Var.F0) {
            return (TLObject) rh2Var.F.get(i - i2);
        }
        int i3 = rh2Var.U0;
        if (i >= i3 && i < rh2Var.V0) {
            return (TLObject) rh2Var.H.get(i - i3);
        }
        int i4 = rh2Var.X0;
        if (i < i4 || i >= rh2Var.Y0) {
            return null;
        }
        return (TLObject) rh2Var.G.get(i - i4);
    }

    @Override // rc9
    public final int b() {
        return this.d.d1;
    }

    @Override // rc9
    public final int d(int i) {
        rh2 rh2Var = this.d;
        if (i == rh2Var.z0 || i == rh2Var.A0 || i == rh2Var.v0 || i == rh2Var.t0) {
            return 2;
        }
        if (i >= rh2Var.E0 && i < rh2Var.F0) {
            return 0;
        }
        if (i >= rh2Var.X0 && i < rh2Var.Y0) {
            return 0;
        }
        if (i >= rh2Var.U0 && i < rh2Var.V0) {
            return 0;
        }
        if (i == rh2Var.C0 || i == rh2Var.G0 || i == rh2Var.H0) {
            return 3;
        }
        if (i == rh2Var.D0 || i == rh2Var.S || i == rh2Var.N0 || i == rh2Var.s0 || i == rh2Var.p0) {
            return 5;
        }
        if (i == rh2Var.b1 || i == rh2Var.P0 || i == rh2Var.R0 || i == rh2Var.u0 || i == rh2Var.y0 || i == rh2Var.K0 || i == rh2Var.M0 || i == rh2Var.j1 || i == rh2Var.o0 || i == rh2Var.r0) {
            return 1;
        }
        if (i == rh2Var.c1) {
            return 4;
        }
        if (i == rh2Var.B0) {
            return 6;
        }
        if (i == rh2Var.g0 || i == rh2Var.h0 || i == rh2Var.m0 || i == rh2Var.i0 || i == rh2Var.j0 || i == rh2Var.T || i == rh2Var.e0 || i == rh2Var.f0 || i == rh2Var.l0 || i == rh2Var.Q0) {
            return 7;
        }
        if (i == rh2Var.Z0 || i == rh2Var.T0 || i == rh2Var.W0 || i == rh2Var.g1) {
            return 8;
        }
        if (i == rh2Var.O0) {
            return 9;
        }
        if (i == rh2Var.a1) {
            return 10;
        }
        if (i == rh2Var.f1) {
            return 11;
        }
        if (i == rh2Var.x0 || i == rh2Var.J0 || i == rh2Var.L0) {
            return 12;
        }
        if (rh2Var.q0(i)) {
            return 13;
        }
        if (i == rh2Var.U) {
            return 14;
        }
        if (i == rh2Var.S0) {
            return 15;
        }
        if (i == rh2Var.h1 || i == rh2Var.i1 || i == rh2Var.n0) {
            return 16;
        }
        return i == rh2Var.q0 ? 17 : 0;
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
        rh2 rh2Var = this.d;
        int i6 = od9Var.f;
        View view = od9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                kn6 kn6Var = (kn6) view;
                kn6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < rh2Var.E0 || i >= (i2 = rh2Var.F0)) {
                    if (i >= rh2Var.U0 && i < (i2 = rh2Var.V0)) {
                        if (ne2.T(rh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = rh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (ne2.T(rh2Var.n)) {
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
                    long B1 = s87.B1(channelParticipant.peer);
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
                    M0 = rh2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = rh2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = rh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    kn6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : of6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = rh2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = of6.M0(2131752485, null);
                                    } else {
                                        z5 = false;
                                        charSequence = of6.a0(null, null, 2131751265, lhc.r(X1));
                                    }
                                    kn6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = of6.M0(2131752389, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                kn6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = rh2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = of6.a0(null, null, 2131743373, lhc.r(X12));
                            }
                            kn6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && rh2Var.E.view_messages != z11) {
                                sb.append(of6.M0(2131743346, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && rh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743336, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || rh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && rh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(of6.M0(2131743341, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && rh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(of6.M0(2131743335, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && rh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(of6.M0(2131743342, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && rh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(of6.M0(2131743344, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && rh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(of6.M0(2131743334, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && rh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(of6.M0(2131743338, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743343, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && rh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743337, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && rh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743340, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && rh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743349, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && rh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743348, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && rh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743347, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && rh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743350, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && rh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743339, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && rh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(of6.M0(2131743351, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        kn6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                frb frbVar = (frb) view;
                if (i != rh2Var.y0) {
                    if (i != rh2Var.b1) {
                        if (i != rh2Var.P0) {
                            if (i != rh2Var.o0) {
                                if (i != rh2Var.r0) {
                                    if (i != rh2Var.K0) {
                                        if (i != rh2Var.M0) {
                                            if (i != rh2Var.u0) {
                                                if (i != rh2Var.R0) {
                                                    if (i == rh2Var.j1) {
                                                        frbVar.setText(of6.M0(rh2Var.v1 ? 2131752250 : 2131752254, null));
                                                        break;
                                                    }
                                                } else if (!rh2Var.r1) {
                                                    frbVar.setText(of6.M0(2131749154, null));
                                                    break;
                                                } else {
                                                    frbVar.setText(of6.M0(2131749153, null));
                                                    break;
                                                }
                                            } else {
                                                frbVar.setText(of6.M0(2131752855, null));
                                                break;
                                            }
                                        } else {
                                            frbVar.setText(of6.M0(2131752342, null));
                                            break;
                                        }
                                    } else {
                                        frbVar.setText(of6.M0(2131752368, null));
                                        break;
                                    }
                                } else {
                                    frbVar.setText(of6.a0(null, null, 2131749169, cc.J0(rh2Var.getMessagesController().l4.S1.f()), String.valueOf(((int) (rh2Var.getMessagesController().l4.C3.i * ((rh2Var.A1 * (rh2Var.getMessagesController().l4.S1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                frbVar.setText(of6.M0(2131749171, null));
                                break;
                            }
                        } else {
                            int n0 = rh2.n0(rh2Var.p1);
                            if (rh2Var.r != null && n0 != 0) {
                                frbVar.setText(of6.a0(null, null, 2131745022, n0 < 60 ? of6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? of6.G(n0 / 60, "Minutes", new Object[0]) : of6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                frbVar.setText(of6.M0(2131745023, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = rh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!rh2Var.s || rh2Var.e1 != 0) {
                                        frbVar.setText("");
                                        break;
                                    } else {
                                        frbVar.setText(of6.M0(2131752340, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (rh2Var.z0 == -1) {
                                frbVar.setText("");
                                break;
                            } else if (!rh2Var.s) {
                                frbVar.setText(of6.M0(2131748388, "MegaAdminsInfo"));
                                break;
                            } else {
                                frbVar.setText(of6.M0(2131752482, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!rh2Var.s) {
                            if (!rh2Var.w) {
                                frbVar.setText(of6.M0(2131747954, null));
                                break;
                            } else {
                                frbVar.setText(of6.M0(2131747955, null));
                                break;
                            }
                        } else {
                            frbVar.setText(of6.M0(2131747956, null));
                            break;
                        }
                    }
                } else {
                    frbVar.setText(of6.M0(2131752429, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                hn6 hn6Var = (hn6) view;
                hn6Var.a(wtb.m6, wtb.G6);
                if (i != rh2Var.z0) {
                    if (i != rh2Var.v0) {
                        if (i != rh2Var.A0) {
                            if (i == rh2Var.t0) {
                                hn6Var.a(wtb.v6, wtb.u6);
                                hn6Var.b(R.drawable.msg_channel, 5, of6.M0(2131752856, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            hn6Var.a(wtb.v6, wtb.u6);
                            if ((!rh2Var.Q || rh2Var.R) && rh2Var.Z0 == -1 && !rh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            hn6Var.b(R.drawable.msg_link2, 5, of6.M0(2131752366, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        hn6Var.b(R.drawable.msg_log, 5, of6.M0(2131751036, null), rh2Var.x0 > rh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = rh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    hn6Var.a(wtb.v6, wtb.u6);
                                    if (rh2Var.A0 != -1 || ((!rh2Var.Q || rh2Var.R) && rh2Var.Z0 == -1 && !rh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!rh2Var.s) {
                                        hn6Var.b(R.drawable.msg_contact_add, 5, of6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        hn6Var.b(R.drawable.msg_contact_add, 5, of6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                hn6Var.a(wtb.v6, wtb.u6);
                                hn6Var.b(R.drawable.msg_admin_add, 5, of6.M0(2131752501, "ChannelAddAdmin"), !rh2Var.Q || rh2Var.R);
                                break;
                            }
                        } else {
                            hn6Var.b(R.drawable.msg_user_remove, 5, of6.M0(2131752418, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        hn6Var.a(wtb.v6, wtb.u6);
                        hn6Var.b(R.drawable.msg_contact_add, 5, of6.M0(2131752500, "ChannelAddException"), rh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                fj5 fj5Var = (fj5) view;
                if (i != rh2Var.D0) {
                    if (i != rh2Var.S) {
                        if (i != rh2Var.N0) {
                            if (i != rh2Var.s0) {
                                if (i == rh2Var.p0) {
                                    fj5Var.setText(of6.M0(2131749170, null));
                                    break;
                                }
                            } else {
                                fj5Var.setText(of6.M0(2131752857, null));
                                break;
                            }
                        } else {
                            fj5Var.setText(of6.M0(2131745025, null));
                            break;
                        }
                    } else {
                        fj5Var.setText(of6.M0(rh2Var.w ? 2131751842 : 2131752294, null));
                        break;
                    }
                } else if (rh2Var.O != 0) {
                    fj5Var.setText(of6.M0(2131752266, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = rh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : rh2Var.F.size();
                    if (size == 0) {
                        fj5Var.setText(of6.M0(2131752417, null));
                        break;
                    } else {
                        fj5Var.setText(of6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                nsb nsbVar = (nsb) view;
                String M03 = of6.M0(2131752419, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = rh2Var.r;
                nsbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                sqb sqbVar = (sqb) view;
                sqbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = sqbVar.getCheckBox();
                int i13 = wtb.r7;
                int i14 = wtb.V6;
                int i15 = wtb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = sqbVar.getTag() != null && ((Integer) sqbVar.getTag()).intValue() == i;
                sqbVar.setTag(Integer.valueOf(i));
                if (i == rh2Var.g0) {
                    sqbVar.d(of6.M0(rh2Var.w ? 2131751924 : 2131743357, null), (rh2Var.E.change_info || ne2.t0(rh2Var.n)) ? false : true, rh2Var.l0 != -1, z27);
                } else if (i == rh2Var.m0) {
                    sqbVar.d(of6.M0(2131751923, null), !rh2Var.E.manage_linked_peers, false, z27);
                } else if (i == rh2Var.h0) {
                    sqbVar.d(of6.M0(2131743352, "UserRestrictionsInviteUsers"), !rh2Var.E.invite_users, true, z27);
                } else if (i == rh2Var.i0) {
                    sqbVar.d(of6.M0(2131743333, null), (rh2Var.E.pin_messages || ne2.t0(rh2Var.n)) ? false : true, true, z27);
                } else if (i == rh2Var.j0) {
                    sqbVar.d(of6.M0(2131743354, null), !rh2Var.E.edit_rank, true, z27);
                } else if (i == rh2Var.T) {
                    sqbVar.d(of6.M0(2131743326, "UserRestrictionsSendText"), !rh2Var.E.send_plain, true, z27);
                } else if (i == rh2Var.Q0) {
                    sqbVar.d(of6.M0(2131749155, null), rh2Var.r1, false, z27);
                    sqbVar.getCheckBox().setDrawIconType(0);
                    sqbVar.getCheckBox().d(wtb.M6, wtb.N6, i15, i15);
                } else if (i == rh2Var.U) {
                    int o0 = rh2.o0(rh2Var.E);
                    sqbVar.d(of6.M0(2131743331, "UserRestrictionsSendMedia"), o0 > 0, true, z27);
                    Locale locale = Locale.US;
                    sqbVar.a(new ov4(this, sqbVar, r12, b), cq1.n(o0, "/10"), !rh2Var.l1);
                } else if (i == rh2Var.e0) {
                    sqbVar.d(of6.M0(2131743327, "UserRestrictionsSendStickers"), !rh2Var.E.send_stickers, true, z27);
                } else if (i == rh2Var.f0) {
                    sqbVar.d(of6.M0(2131743353, "UserRestrictionsEmbedLinks"), !rh2Var.E.embed_links, true, z27);
                } else if (i == rh2Var.d0) {
                    sqbVar.d(of6.M0(2131743329, "UserRestrictionsSendPollsShort"), !rh2Var.E.send_polls, true, false);
                } else if (i == rh2Var.l0) {
                    sqbVar.d(of6.M0(2131751657, "CreateTopicsPermission"), !rh2Var.E.manage_topics, false, z27);
                }
                if (i == rh2Var.i0 || i == rh2Var.g0) {
                    i5 = ((e) rh2Var).currentAccount;
                    if (ne2.Z(i5, rh2Var.N)) {
                        sqbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!ne2.w(2, rh2Var.n)) {
                    sqbVar.setIcon(0);
                    break;
                } else if ((i == rh2Var.h0 && !ne2.y(3, rh2Var.n)) || ((i == rh2Var.i0 && !ne2.y(0, rh2Var.n)) || ((i == rh2Var.g0 && !ne2.y(1, rh2Var.n)) || ((i == rh2Var.l0 && !ne2.y(15, rh2Var.n)) || (ne2.t0(rh2Var.n) && (i == rh2Var.i0 || i == rh2Var.g0)))))) {
                    sqbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    sqbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                g95 g95Var = (g95) view;
                if (i != rh2Var.Z0) {
                    if (i != rh2Var.W0) {
                        if (i != rh2Var.T0) {
                            if (i == rh2Var.g1) {
                                g95Var.setText("");
                                break;
                            }
                        } else if (ne2.T(rh2Var.n) && !rh2Var.n.megagroup) {
                            g95Var.setText(of6.M0(2131752390, "ChannelContacts"));
                            break;
                        } else {
                            g95Var.setText(of6.M0(2131749202, "GroupContacts"));
                            break;
                        }
                    } else {
                        g95Var.setText(of6.M0(2131752414, "ChannelBots"));
                        break;
                    }
                } else if (ne2.T(rh2Var.n) && !rh2Var.n.megagroup) {
                    g95Var.setText(of6.M0(2131752296, "ChannelOtherSubscribers"));
                    break;
                } else {
                    g95Var.setText(of6.M0(2131752298, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                kn4 kn4Var = (kn4) view;
                if (rh2Var.O != 0) {
                    kn4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = rh2Var.r;
                    kn4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                pqb pqbVar = (pqb) view;
                if (i != rh2Var.x0) {
                    if (i != rh2Var.J0) {
                        if (i == rh2Var.L0) {
                            pqbVar.getCheckBox().setIcon(0);
                            String M04 = of6.M0(2131752343, null);
                            TLRPC.Chat chat = rh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            pqbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = pqbVar.getCheckBox();
                        if (ne2.y(2, rh2Var.n) && ((chatFull = rh2Var.r) == null || chatFull.participants_hidden || rh2Var.m0() >= rh2Var.getMessagesController().l4.B1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = of6.M0(2131752369, null);
                        TLRPC.ChatFull chatFull6 = rh2Var.r;
                        pqbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = pqbVar.getCheckBox();
                    if (ne2.y(13, rh2Var.n) && ((chatFull2 = rh2Var.r) == null || chatFull2.antispam || rh2Var.m0() >= rh2Var.getMessagesController().l4.A1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = of6.M0(2131752434, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = rh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    pqbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ii2 ii2Var = (ii2) view;
                boolean z28 = ii2Var.getTag() != null && ((Integer) ii2Var.getTag()).intValue() == i;
                ii2Var.setTag(Integer.valueOf(i));
                if (i != rh2Var.V) {
                    if (i != rh2Var.W) {
                        if (i != rh2Var.X) {
                            if (i != rh2Var.Y) {
                                if (i != rh2Var.Z) {
                                    if (i != rh2Var.a0) {
                                        if (i != rh2Var.b0) {
                                            if (i != rh2Var.c0) {
                                                if (i != rh2Var.k0) {
                                                    if (i != rh2Var.d0) {
                                                        ii2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ii2Var.e(of6.M0(2131745317, "SendMediaPolls"), "", !rh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ii2Var.e(of6.M0(2131743328, null), "", !rh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = of6.M0(2131745325, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = rh2Var.E;
                                                ii2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ii2Var.e(of6.M0(2131745321, "SendMediaPermissionRound"), "", !rh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ii2Var.e(of6.M0(2131745318, "SendMediaPermissionVoice"), "", !rh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ii2Var.e(of6.M0(2131745324, "SendMediaPermissionFiles"), "", !rh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ii2Var.e(of6.M0(2131745323, "SendMediaPermissionMusic"), "", !rh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ii2Var.e(of6.M0(2131745320, "SendMediaPermissionStickersGifs"), "", !rh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ii2Var.e(of6.M0(2131745319, "SendMediaPermissionVideos"), "", !rh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ii2Var.e(of6.M0(2131745322, "SendMediaPermissionPhotos"), "", !rh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                tqb tqbVar = (tqb) view;
                if (i != rh2Var.h1) {
                    if (i != rh2Var.i1) {
                        if (i == rh2Var.n0) {
                            tqbVar.f(of6.M0(2131749172, null), rh2Var.y1, false);
                            break;
                        }
                    } else {
                        tqbVar.f(of6.M0(2131752251, null), rh2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = of6.M0(2131752253, null);
                    boolean z29 = rh2Var.v1;
                    tqbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                tsa tsaVar = (tsa) view;
                if (i == rh2Var.q0) {
                    int[] a = tsa.a(new int[]{1, 10, 50, 100, ds7.d3, ds7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) rh2Var.getMessagesController().l4.R1.f());
                    int k = (int) Utilities.k(rh2Var.A1, rh2Var.getMessagesController().l4.R1.f(), 1L);
                    k32 k32Var = new k32((byte) 10);
                    ssa ssaVar = new ssa();
                    ssaVar.c = a;
                    ssaVar.d = (byte) 20;
                    ssaVar.e = k32Var;
                    tsaVar.d(k, ssaVar, new jg2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        rh2 rh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = rh2Var.O;
                kn6 kn6Var = new kn6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, rh2Var.e1 == 0, null);
                kn6Var.setDelegate(new mh2(this, false ? 1 : 0));
                view2 = kn6Var;
                view = view2;
                break;
            case 1:
                view = new frb(context);
                break;
            case 2:
                view = new hn6(context);
                break;
            case 3:
                view = new eia(context, (cn9) null);
                break;
            case 4:
                frb frbVar = new frb(context);
                if (!rh2Var.s) {
                    if (!rh2Var.w) {
                        frbVar.setText(of6.M0(2131747954, null));
                        view = frbVar;
                        break;
                    } else {
                        frbVar.setText(of6.M0(2131747955, null));
                        view = frbVar;
                        break;
                    }
                } else {
                    frbVar.setText(of6.M0(2131747956, null));
                    view = frbVar;
                    break;
                }
            case 5:
                fj5 fj5Var = new fj5(this.c, wtb.L6, 21, 11, false, null);
                fj5Var.setHeight(43);
                view2 = fj5Var;
                view = view2;
                break;
            case 6:
                view = new nsb(context);
                break;
            case 7:
            case 14:
                view = new sqb(context);
                break;
            case 8:
                rtbVar = ((e) rh2Var).resourceProvider;
                View g95Var = new g95(26, rtbVar, context);
                g95Var.setBackground(null);
                view = g95Var;
                break;
            case 9:
            default:
                rsa rsaVar = new rsa(context, null);
                rsaVar.b(rh2Var.p1, null, of6.M0(2131745020, "SlowmodeOff"), of6.a0(null, null, 2131745019, 5), of6.a0(null, null, 2131745019, 10), of6.a0(null, null, 2131745019, 30), of6.a0(null, null, 2131745021, 1), of6.a0(null, null, 2131745021, 5), of6.a0(null, null, 2131745021, 15), of6.a0(null, null, 2131745024, 1));
                rsaVar.setCallback(new mh2(this, b));
                view = rsaVar;
                break;
            case 10:
                view = new te6(context, ol.M(40.0f), ol.M(120.0f));
                break;
            case 11:
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(6);
                kn4Var.x = false;
                kn4Var.setUseHeaderOffset(false);
                kn4Var.setPaddingLeft(ol.M(5.0f));
                ad9 ad9Var = new ad9(-1, -1);
                int M = ol.M(12.0f);
                ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) ad9Var).topMargin = ol.M(30.0f);
                kn4Var.setLayoutParams(ad9Var);
                view = kn4Var;
                break;
            case 12:
                pqb pqbVar = new pqb(23, rh2Var.getResourceProvider(), this.c, false, true);
                pqbVar.w = (byte) 50;
                view = pqbVar;
                break;
            case 13:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, rh2Var.getResourceProvider());
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                ii2Var.setEnabled(true);
                view = ii2Var;
                break;
            case 15:
                rsa rsaVar2 = new rsa(context, null);
                Drawable[] drawableArr = {rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), rh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = rh2Var.s1;
                rsaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                rsaVar2.setCallback(new mh2(this, r5));
                view2 = rsaVar2;
                view = view2;
                break;
            case 16:
                view = new tqb(context, rh2Var.getResourceProvider());
                break;
            case 17:
                view = new tsa(context, rh2Var.getResourceProvider());
                break;
        }
        return new vb9(view);
    }
}
