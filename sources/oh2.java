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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oh2 extends lc9 {
    public final Context c;
    public final /* synthetic */ sh2 d;

    public oh2(sh2 sh2Var, Context context) {
        this.d = sh2Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // lc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 16) {
            sh2 sh2Var = this.d;
            if (i == 7 || i == 14) {
                return oe2.w(2, sh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((mn6) pd9Var.a).getCurrentObject();
                if (sh2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = pd9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == sh2Var.x0) {
                            return oe2.y(13, sh2Var.n);
                        }
                        if (b == sh2Var.J0) {
                            return oe2.y(2, sh2Var.n);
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
        sh2 sh2Var = this.d;
        int i2 = sh2Var.E0;
        if (i >= i2 && i < sh2Var.F0) {
            return (TLObject) sh2Var.F.get(i - i2);
        }
        int i3 = sh2Var.U0;
        if (i >= i3 && i < sh2Var.V0) {
            return (TLObject) sh2Var.H.get(i - i3);
        }
        int i4 = sh2Var.X0;
        if (i < i4 || i >= sh2Var.Y0) {
            return null;
        }
        return (TLObject) sh2Var.G.get(i - i4);
    }

    @Override // sc9
    public final int b() {
        return this.d.d1;
    }

    @Override // sc9
    public final int d(int i) {
        sh2 sh2Var = this.d;
        if (i == sh2Var.z0 || i == sh2Var.A0 || i == sh2Var.v0 || i == sh2Var.t0) {
            return 2;
        }
        if (i >= sh2Var.E0 && i < sh2Var.F0) {
            return 0;
        }
        if (i >= sh2Var.X0 && i < sh2Var.Y0) {
            return 0;
        }
        if (i >= sh2Var.U0 && i < sh2Var.V0) {
            return 0;
        }
        if (i == sh2Var.C0 || i == sh2Var.G0 || i == sh2Var.H0) {
            return 3;
        }
        if (i == sh2Var.D0 || i == sh2Var.S || i == sh2Var.N0 || i == sh2Var.s0 || i == sh2Var.p0) {
            return 5;
        }
        if (i == sh2Var.b1 || i == sh2Var.P0 || i == sh2Var.R0 || i == sh2Var.u0 || i == sh2Var.y0 || i == sh2Var.K0 || i == sh2Var.M0 || i == sh2Var.j1 || i == sh2Var.o0 || i == sh2Var.r0) {
            return 1;
        }
        if (i == sh2Var.c1) {
            return 4;
        }
        if (i == sh2Var.B0) {
            return 6;
        }
        if (i == sh2Var.g0 || i == sh2Var.h0 || i == sh2Var.m0 || i == sh2Var.i0 || i == sh2Var.j0 || i == sh2Var.T || i == sh2Var.e0 || i == sh2Var.f0 || i == sh2Var.l0 || i == sh2Var.Q0) {
            return 7;
        }
        if (i == sh2Var.Z0 || i == sh2Var.T0 || i == sh2Var.W0 || i == sh2Var.g1) {
            return 8;
        }
        if (i == sh2Var.O0) {
            return 9;
        }
        if (i == sh2Var.a1) {
            return 10;
        }
        if (i == sh2Var.f1) {
            return 11;
        }
        if (i == sh2Var.x0 || i == sh2Var.J0 || i == sh2Var.L0) {
            return 12;
        }
        if (sh2Var.q0(i)) {
            return 13;
        }
        if (i == sh2Var.U) {
            return 14;
        }
        if (i == sh2Var.S0) {
            return 15;
        }
        if (i == sh2Var.h1 || i == sh2Var.i1 || i == sh2Var.n0) {
            return 16;
        }
        return i == sh2Var.q0 ? 17 : 0;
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        sh2 sh2Var = this.d;
        int i6 = pd9Var.f;
        View view = pd9Var.a;
        byte b = 5;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                mn6 mn6Var = (mn6) view;
                mn6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < sh2Var.E0 || i >= (i2 = sh2Var.F0)) {
                    if (i >= sh2Var.U0 && i < (i2 = sh2Var.V0)) {
                        if (oe2.T(sh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = sh2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (oe2.T(sh2Var.n)) {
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
                    long C1 = u87.C1(channelParticipant.peer);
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
                    M0 = sh2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = sh2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = sh2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    mn6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : qf6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = sh2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = qf6.M0(2131752485, null);
                                    } else {
                                        z5 = false;
                                        charSequence = qf6.a0(null, null, 2131751265, mhc.r(X1));
                                    }
                                    mn6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = qf6.M0(2131752389, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                mn6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = sh2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = qf6.a0(null, null, 2131743370, mhc.r(X12));
                            }
                            mn6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && sh2Var.E.view_messages != z11) {
                                sb.append(qf6.M0(2131743343, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && sh2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743333, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || sh2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && sh2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(qf6.M0(2131743338, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && sh2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(qf6.M0(2131743332, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && sh2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(qf6.M0(2131743339, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && sh2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(qf6.M0(2131743341, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && sh2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(qf6.M0(2131743331, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && sh2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(qf6.M0(2131743335, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743340, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && sh2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743334, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && sh2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743337, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && sh2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743346, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && sh2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743345, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && sh2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743344, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && sh2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743347, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && sh2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743336, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && sh2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(qf6.M0(2131743348, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        mn6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                grb grbVar = (grb) view;
                if (i != sh2Var.y0) {
                    if (i != sh2Var.b1) {
                        if (i != sh2Var.P0) {
                            if (i != sh2Var.o0) {
                                if (i != sh2Var.r0) {
                                    if (i != sh2Var.K0) {
                                        if (i != sh2Var.M0) {
                                            if (i != sh2Var.u0) {
                                                if (i != sh2Var.R0) {
                                                    if (i == sh2Var.j1) {
                                                        grbVar.setText(qf6.M0(sh2Var.v1 ? 2131752250 : 2131752254, null));
                                                        break;
                                                    }
                                                } else if (!sh2Var.r1) {
                                                    grbVar.setText(qf6.M0(2131749154, null));
                                                    break;
                                                } else {
                                                    grbVar.setText(qf6.M0(2131749153, null));
                                                    break;
                                                }
                                            } else {
                                                grbVar.setText(qf6.M0(2131752855, null));
                                                break;
                                            }
                                        } else {
                                            grbVar.setText(qf6.M0(2131752342, null));
                                            break;
                                        }
                                    } else {
                                        grbVar.setText(qf6.M0(2131752368, null));
                                        break;
                                    }
                                } else {
                                    grbVar.setText(qf6.a0(null, null, 2131749169, cc.J0(sh2Var.getMessagesController().n4.S1.f()), String.valueOf(((int) (sh2Var.getMessagesController().n4.C3.i * ((sh2Var.A1 * (sh2Var.getMessagesController().n4.S1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                grbVar.setText(qf6.M0(2131749171, null));
                                break;
                            }
                        } else {
                            int n0 = sh2.n0(sh2Var.p1);
                            if (sh2Var.r != null && n0 != 0) {
                                grbVar.setText(qf6.a0(null, null, 2131745019, n0 < 60 ? qf6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? qf6.G(n0 / 60, "Minutes", new Object[0]) : qf6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                grbVar.setText(qf6.M0(2131745020, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = sh2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!sh2Var.s || sh2Var.e1 != 0) {
                                        grbVar.setText("");
                                        break;
                                    } else {
                                        grbVar.setText(qf6.M0(2131752340, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (sh2Var.z0 == -1) {
                                grbVar.setText("");
                                break;
                            } else if (!sh2Var.s) {
                                grbVar.setText(qf6.M0(2131748388, "MegaAdminsInfo"));
                                break;
                            } else {
                                grbVar.setText(qf6.M0(2131752482, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!sh2Var.s) {
                            if (!sh2Var.w) {
                                grbVar.setText(qf6.M0(2131747954, null));
                                break;
                            } else {
                                grbVar.setText(qf6.M0(2131747955, null));
                                break;
                            }
                        } else {
                            grbVar.setText(qf6.M0(2131747956, null));
                            break;
                        }
                    }
                } else {
                    grbVar.setText(qf6.M0(2131752429, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                jn6 jn6Var = (jn6) view;
                jn6Var.a(wtb.m6, wtb.G6);
                if (i != sh2Var.z0) {
                    if (i != sh2Var.v0) {
                        if (i != sh2Var.A0) {
                            if (i == sh2Var.t0) {
                                jn6Var.a(wtb.v6, wtb.u6);
                                jn6Var.b(R.drawable.msg_channel, 5, qf6.M0(2131752856, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            jn6Var.a(wtb.v6, wtb.u6);
                            if ((!sh2Var.Q || sh2Var.R) && sh2Var.Z0 == -1 && !sh2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            jn6Var.b(R.drawable.msg_link2, 5, qf6.M0(2131752366, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        jn6Var.b(R.drawable.msg_log, 5, qf6.M0(2131751036, null), sh2Var.x0 > sh2Var.v0);
                        break;
                    }
                } else {
                    int i12 = sh2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    jn6Var.a(wtb.v6, wtb.u6);
                                    if (sh2Var.A0 != -1 || ((!sh2Var.Q || sh2Var.R) && sh2Var.Z0 == -1 && !sh2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!sh2Var.s) {
                                        jn6Var.b(R.drawable.msg_contact_add, 5, qf6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        jn6Var.b(R.drawable.msg_contact_add, 5, qf6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                jn6Var.a(wtb.v6, wtb.u6);
                                jn6Var.b(R.drawable.msg_admin_add, 5, qf6.M0(2131752501, "ChannelAddAdmin"), !sh2Var.Q || sh2Var.R);
                                break;
                            }
                        } else {
                            jn6Var.b(R.drawable.msg_user_remove, 5, qf6.M0(2131752418, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        jn6Var.a(wtb.v6, wtb.u6);
                        jn6Var.b(R.drawable.msg_contact_add, 5, qf6.M0(2131752500, "ChannelAddException"), sh2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                hj5 hj5Var = (hj5) view;
                if (i != sh2Var.D0) {
                    if (i != sh2Var.S) {
                        if (i != sh2Var.N0) {
                            if (i != sh2Var.s0) {
                                if (i == sh2Var.p0) {
                                    hj5Var.setText(qf6.M0(2131749170, null));
                                    break;
                                }
                            } else {
                                hj5Var.setText(qf6.M0(2131752857, null));
                                break;
                            }
                        } else {
                            hj5Var.setText(qf6.M0(2131745022, null));
                            break;
                        }
                    } else {
                        hj5Var.setText(qf6.M0(sh2Var.w ? 2131751842 : 2131752294, null));
                        break;
                    }
                } else if (sh2Var.O != 0) {
                    hj5Var.setText(qf6.M0(2131752266, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = sh2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : sh2Var.F.size();
                    if (size == 0) {
                        hj5Var.setText(qf6.M0(2131752417, null));
                        break;
                    } else {
                        hj5Var.setText(qf6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                osb osbVar = (osb) view;
                String M03 = qf6.M0(2131752419, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = sh2Var.r;
                osbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                tqb tqbVar = (tqb) view;
                tqbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = tqbVar.getCheckBox();
                int i13 = wtb.r7;
                int i14 = wtb.V6;
                int i15 = wtb.d6;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = tqbVar.getTag() != null && ((Integer) tqbVar.getTag()).intValue() == i;
                tqbVar.setTag(Integer.valueOf(i));
                if (i == sh2Var.g0) {
                    tqbVar.d(qf6.M0(sh2Var.w ? 2131751924 : 2131743354, null), (sh2Var.E.change_info || oe2.t0(sh2Var.n)) ? false : true, sh2Var.l0 != -1, z27);
                } else if (i == sh2Var.m0) {
                    tqbVar.d(qf6.M0(2131751923, null), !sh2Var.E.manage_linked_peers, false, z27);
                } else if (i == sh2Var.h0) {
                    tqbVar.d(qf6.M0(2131743349, "UserRestrictionsInviteUsers"), !sh2Var.E.invite_users, true, z27);
                } else if (i == sh2Var.i0) {
                    tqbVar.d(qf6.M0(2131743330, null), (sh2Var.E.pin_messages || oe2.t0(sh2Var.n)) ? false : true, true, z27);
                } else if (i == sh2Var.j0) {
                    tqbVar.d(qf6.M0(2131743351, null), !sh2Var.E.edit_rank, true, z27);
                } else if (i == sh2Var.T) {
                    tqbVar.d(qf6.M0(2131743323, "UserRestrictionsSendText"), !sh2Var.E.send_plain, true, z27);
                } else if (i == sh2Var.Q0) {
                    tqbVar.d(qf6.M0(2131749155, null), sh2Var.r1, false, z27);
                    tqbVar.getCheckBox().setDrawIconType(0);
                    tqbVar.getCheckBox().d(wtb.M6, wtb.N6, i15, i15);
                } else if (i == sh2Var.U) {
                    int o0 = sh2.o0(sh2Var.E);
                    tqbVar.d(qf6.M0(2131743328, "UserRestrictionsSendMedia"), o0 > 0, true, z27);
                    Locale locale = Locale.US;
                    tqbVar.a(new qv4(this, tqbVar, r12, b), dq1.o(o0, "/10"), !sh2Var.l1);
                } else if (i == sh2Var.e0) {
                    tqbVar.d(qf6.M0(2131743324, "UserRestrictionsSendStickers"), !sh2Var.E.send_stickers, true, z27);
                } else if (i == sh2Var.f0) {
                    tqbVar.d(qf6.M0(2131743350, "UserRestrictionsEmbedLinks"), !sh2Var.E.embed_links, true, z27);
                } else if (i == sh2Var.d0) {
                    tqbVar.d(qf6.M0(2131743326, "UserRestrictionsSendPollsShort"), !sh2Var.E.send_polls, true, false);
                } else if (i == sh2Var.l0) {
                    tqbVar.d(qf6.M0(2131751657, "CreateTopicsPermission"), !sh2Var.E.manage_topics, false, z27);
                }
                if (i == sh2Var.i0 || i == sh2Var.g0) {
                    i5 = ((e) sh2Var).currentAccount;
                    if (oe2.Z(i5, sh2Var.N)) {
                        tqbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!oe2.w(2, sh2Var.n)) {
                    tqbVar.setIcon(0);
                    break;
                } else if ((i == sh2Var.h0 && !oe2.y(3, sh2Var.n)) || ((i == sh2Var.i0 && !oe2.y(0, sh2Var.n)) || ((i == sh2Var.g0 && !oe2.y(1, sh2Var.n)) || ((i == sh2Var.l0 && !oe2.y(15, sh2Var.n)) || (oe2.t0(sh2Var.n) && (i == sh2Var.i0 || i == sh2Var.g0)))))) {
                    tqbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    tqbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                i95 i95Var = (i95) view;
                if (i != sh2Var.Z0) {
                    if (i != sh2Var.W0) {
                        if (i != sh2Var.T0) {
                            if (i == sh2Var.g1) {
                                i95Var.setText("");
                                break;
                            }
                        } else if (oe2.T(sh2Var.n) && !sh2Var.n.megagroup) {
                            i95Var.setText(qf6.M0(2131752390, "ChannelContacts"));
                            break;
                        } else {
                            i95Var.setText(qf6.M0(2131749202, "GroupContacts"));
                            break;
                        }
                    } else {
                        i95Var.setText(qf6.M0(2131752414, "ChannelBots"));
                        break;
                    }
                } else if (oe2.T(sh2Var.n) && !sh2Var.n.megagroup) {
                    i95Var.setText(qf6.M0(2131752296, "ChannelOtherSubscribers"));
                    break;
                } else {
                    i95Var.setText(qf6.M0(2131752298, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                mn4 mn4Var = (mn4) view;
                if (sh2Var.O != 0) {
                    mn4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = sh2Var.r;
                    mn4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                qqb qqbVar = (qqb) view;
                if (i != sh2Var.x0) {
                    if (i != sh2Var.J0) {
                        if (i == sh2Var.L0) {
                            qqbVar.getCheckBox().setIcon(0);
                            String M04 = qf6.M0(2131752343, null);
                            TLRPC.Chat chat = sh2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            qqbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = qqbVar.getCheckBox();
                        if (oe2.y(2, sh2Var.n) && ((chatFull = sh2Var.r) == null || chatFull.participants_hidden || sh2Var.m0() >= sh2Var.getMessagesController().n4.B1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = qf6.M0(2131752369, null);
                        TLRPC.ChatFull chatFull6 = sh2Var.r;
                        qqbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = qqbVar.getCheckBox();
                    if (oe2.y(13, sh2Var.n) && ((chatFull2 = sh2Var.r) == null || chatFull2.antispam || sh2Var.m0() >= sh2Var.getMessagesController().n4.A1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = qf6.M0(2131752434, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = sh2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    qqbVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                ji2 ji2Var = (ji2) view;
                boolean z28 = ji2Var.getTag() != null && ((Integer) ji2Var.getTag()).intValue() == i;
                ji2Var.setTag(Integer.valueOf(i));
                if (i != sh2Var.V) {
                    if (i != sh2Var.W) {
                        if (i != sh2Var.X) {
                            if (i != sh2Var.Y) {
                                if (i != sh2Var.Z) {
                                    if (i != sh2Var.a0) {
                                        if (i != sh2Var.b0) {
                                            if (i != sh2Var.c0) {
                                                if (i != sh2Var.k0) {
                                                    if (i != sh2Var.d0) {
                                                        ji2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        ji2Var.e(qf6.M0(2131745314, "SendMediaPolls"), "", !sh2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    ji2Var.e(qf6.M0(2131743325, null), "", !sh2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = qf6.M0(2131745322, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = sh2Var.E;
                                                ji2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            ji2Var.e(qf6.M0(2131745318, "SendMediaPermissionRound"), "", !sh2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        ji2Var.e(qf6.M0(2131745315, "SendMediaPermissionVoice"), "", !sh2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    ji2Var.e(qf6.M0(2131745321, "SendMediaPermissionFiles"), "", !sh2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                ji2Var.e(qf6.M0(2131745320, "SendMediaPermissionMusic"), "", !sh2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            ji2Var.e(qf6.M0(2131745317, "SendMediaPermissionStickersGifs"), "", !sh2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        ji2Var.e(qf6.M0(2131745316, "SendMediaPermissionVideos"), "", !sh2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    ji2Var.e(qf6.M0(2131745319, "SendMediaPermissionPhotos"), "", !sh2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                uqb uqbVar = (uqb) view;
                if (i != sh2Var.h1) {
                    if (i != sh2Var.i1) {
                        if (i == sh2Var.n0) {
                            uqbVar.f(qf6.M0(2131749172, null), sh2Var.y1, false);
                            break;
                        }
                    } else {
                        uqbVar.f(qf6.M0(2131752251, null), sh2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = qf6.M0(2131752253, null);
                    boolean z29 = sh2Var.v1;
                    uqbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                usa usaVar = (usa) view;
                if (i == sh2Var.q0) {
                    int[] a = usa.a(new int[]{1, 10, 50, 100, es7.d3, es7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) sh2Var.getMessagesController().n4.R1.f());
                    int k = (int) Utilities.k(sh2Var.A1, sh2Var.getMessagesController().n4.R1.f(), 1L);
                    l32 l32Var = new l32((byte) 10);
                    tsa tsaVar = new tsa();
                    tsaVar.c = a;
                    tsaVar.d = (byte) 20;
                    tsaVar.e = l32Var;
                    usaVar.d(k, tsaVar, new kg2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        sh2 sh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = sh2Var.O;
                mn6 mn6Var = new mn6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, sh2Var.e1 == 0, null);
                mn6Var.setDelegate(new nh2(this, false ? 1 : 0));
                view2 = mn6Var;
                view = view2;
                break;
            case 1:
                view = new grb(context);
                break;
            case 2:
                view = new jn6(context);
                break;
            case 3:
                view = new fia(context, (ep9) null);
                break;
            case 4:
                grb grbVar = new grb(context);
                if (!sh2Var.s) {
                    if (!sh2Var.w) {
                        grbVar.setText(qf6.M0(2131747954, null));
                        view = grbVar;
                        break;
                    } else {
                        grbVar.setText(qf6.M0(2131747955, null));
                        view = grbVar;
                        break;
                    }
                } else {
                    grbVar.setText(qf6.M0(2131747956, null));
                    view = grbVar;
                    break;
                }
            case 5:
                hj5 hj5Var = new hj5(this.c, wtb.L6, 21, 11, false, null);
                hj5Var.setHeight(43);
                view2 = hj5Var;
                view = view2;
                break;
            case 6:
                view = new osb(context);
                break;
            case 7:
            case 14:
                view = new tqb(context);
                break;
            case 8:
                stbVar = ((e) sh2Var).resourceProvider;
                View i95Var = new i95(26, stbVar, context);
                i95Var.setBackground(null);
                view = i95Var;
                break;
            case 9:
            default:
                ssa ssaVar = new ssa(context, null);
                ssaVar.b(sh2Var.p1, null, qf6.M0(2131745017, "SlowmodeOff"), qf6.a0(null, null, 2131745016, 5), qf6.a0(null, null, 2131745016, 10), qf6.a0(null, null, 2131745016, 30), qf6.a0(null, null, 2131745018, 1), qf6.a0(null, null, 2131745018, 5), qf6.a0(null, null, 2131745018, 15), qf6.a0(null, null, 2131745021, 1));
                ssaVar.setCallback(new nh2(this, b));
                view = ssaVar;
                break;
            case 10:
                view = new ve6(context, pl.M(40.0f), pl.M(120.0f));
                break;
            case 11:
                mn4 mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(6);
                mn4Var.x = false;
                mn4Var.setUseHeaderOffset(false);
                mn4Var.setPaddingLeft(pl.M(5.0f));
                bd9 bd9Var = new bd9(-1, -1);
                int M = pl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = pl.M(30.0f);
                mn4Var.setLayoutParams(bd9Var);
                view = mn4Var;
                break;
            case 12:
                qqb qqbVar = new qqb(23, sh2Var.getResourceProvider(), this.c, false, true);
                qqbVar.w = (byte) 50;
                view = qqbVar;
                break;
            case 13:
                ji2 ji2Var = new ji2(this.c, 4, 21, false, sh2Var.getResourceProvider());
                ji2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ji2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                ji2Var.setEnabled(true);
                view = ji2Var;
                break;
            case 15:
                ssa ssaVar2 = new ssa(context, null);
                Drawable[] drawableArr = {sh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), sh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), sh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), sh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), sh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = sh2Var.s1;
                ssaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                ssaVar2.setCallback(new nh2(this, r5));
                view2 = ssaVar2;
                view = view2;
                break;
            case 16:
                view = new uqb(context, sh2Var.getResourceProvider());
                break;
            case 17:
                view = new usa(context, sh2Var.getResourceProvider());
                break;
        }
        return new wb9(view);
    }
}
