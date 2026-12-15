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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fi2 extends dg9 {
    public final Context c;
    public final /* synthetic */ ji2 d;

    public fi2(ji2 ji2Var, Context context) {
        this.d = ji2Var;
        this.c = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // dg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 16) {
            ji2 ji2Var = this.d;
            if (i == 7 || i == 14) {
                return bf2.w(2, ji2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((fq6) fh9Var.a).getCurrentObject();
                if (ji2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = fh9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == ji2Var.x0) {
                            return bf2.y(13, ji2Var.n);
                        }
                        if (b == ji2Var.J0) {
                            return bf2.y(2, ji2Var.n);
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
        ji2 ji2Var = this.d;
        int i2 = ji2Var.E0;
        if (i >= i2 && i < ji2Var.F0) {
            return (TLObject) ji2Var.F.get(i - i2);
        }
        int i3 = ji2Var.U0;
        if (i >= i3 && i < ji2Var.V0) {
            return (TLObject) ji2Var.H.get(i - i3);
        }
        int i4 = ji2Var.X0;
        if (i < i4 || i >= ji2Var.Y0) {
            return null;
        }
        return (TLObject) ji2Var.G.get(i - i4);
    }

    @Override // jg9
    public final int b() {
        return this.d.d1;
    }

    @Override // jg9
    public final int d(int i) {
        ji2 ji2Var = this.d;
        if (i == ji2Var.z0 || i == ji2Var.A0 || i == ji2Var.v0 || i == ji2Var.t0) {
            return 2;
        }
        if (i >= ji2Var.E0 && i < ji2Var.F0) {
            return 0;
        }
        if (i >= ji2Var.X0 && i < ji2Var.Y0) {
            return 0;
        }
        if (i >= ji2Var.U0 && i < ji2Var.V0) {
            return 0;
        }
        if (i == ji2Var.C0 || i == ji2Var.G0 || i == ji2Var.H0) {
            return 3;
        }
        if (i == ji2Var.D0 || i == ji2Var.S || i == ji2Var.N0 || i == ji2Var.s0 || i == ji2Var.p0) {
            return 5;
        }
        if (i == ji2Var.b1 || i == ji2Var.P0 || i == ji2Var.R0 || i == ji2Var.u0 || i == ji2Var.y0 || i == ji2Var.K0 || i == ji2Var.M0 || i == ji2Var.j1 || i == ji2Var.o0 || i == ji2Var.r0) {
            return 1;
        }
        if (i == ji2Var.c1) {
            return 4;
        }
        if (i == ji2Var.B0) {
            return 6;
        }
        if (i == ji2Var.g0 || i == ji2Var.h0 || i == ji2Var.m0 || i == ji2Var.i0 || i == ji2Var.j0 || i == ji2Var.T || i == ji2Var.e0 || i == ji2Var.f0 || i == ji2Var.l0 || i == ji2Var.Q0) {
            return 7;
        }
        if (i == ji2Var.Z0 || i == ji2Var.T0 || i == ji2Var.W0 || i == ji2Var.g1) {
            return 8;
        }
        if (i == ji2Var.O0) {
            return 9;
        }
        if (i == ji2Var.a1) {
            return 10;
        }
        if (i == ji2Var.f1) {
            return 11;
        }
        if (i == ji2Var.x0 || i == ji2Var.J0 || i == ji2Var.L0) {
            return 12;
        }
        if (ji2Var.r0(i)) {
            return 13;
        }
        if (i == ji2Var.U) {
            return 14;
        }
        if (i == ji2Var.S0) {
            return 15;
        }
        if (i == ji2Var.h1 || i == ji2Var.i1 || i == ji2Var.n0) {
            return 16;
        }
        return i == ji2Var.q0 ? 17 : 0;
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
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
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
        ji2 ji2Var = this.d;
        int i6 = fh9Var.f;
        View view = fh9Var.a;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                fq6 fq6Var = (fq6) view;
                fq6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < ji2Var.E0 || i >= (i2 = ji2Var.F0)) {
                    if (i >= ji2Var.U0 && i < (i2 = ji2Var.V0)) {
                        if (bf2.T(ji2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = ji2Var.Y0;
                    }
                    objArr = false;
                } else {
                    if (bf2.T(ji2Var.n)) {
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
                    long C1 = bb7.C1(channelParticipant.peer);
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
                    M0 = ji2Var.getMessagesController().X1(Long.valueOf(j3));
                    i4 = i2;
                    objArr2 = objArr;
                } else {
                    z4 = z;
                    i4 = i2;
                    objArr2 = objArr;
                    M0 = ji2Var.getMessagesController().M0(Long.valueOf(-j3));
                }
                if (M0 != null) {
                    int i10 = ji2Var.O;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    fq6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : ii6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (X1 = ji2Var.getMessagesController().X1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (X1.id == j3) {
                                        M02 = ii6.M0(2131752487, null);
                                    } else {
                                        z5 = false;
                                        charSequence = ii6.a0(null, null, 2131751267, tlc.r(X1));
                                    }
                                    fq6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = ii6.M0(2131752391, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                fq6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (X12 = ji2Var.getMessagesController().X1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = ii6.a0(null, null, 2131743290, tlc.r(X12));
                            }
                            fq6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && ji2Var.E.view_messages != z11) {
                                sb.append(ii6.M0(2131743263, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && ji2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743253, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || ji2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && ji2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ii6.M0(2131743258, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && ji2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ii6.M0(2131743252, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && ji2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ii6.M0(2131743259, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && ji2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ii6.M0(2131743261, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && ji2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ii6.M0(2131743251, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && ji2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ii6.M0(2131743255, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743260, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && ji2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743254, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && ji2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743257, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && ji2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743266, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && ji2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743265, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && ji2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743264, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && ji2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743267, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && ji2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743256, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && ji2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(ii6.M0(2131743268, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        fq6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                ovb ovbVar = (ovb) view;
                if (i != ji2Var.y0) {
                    if (i != ji2Var.b1) {
                        if (i != ji2Var.P0) {
                            if (i != ji2Var.o0) {
                                if (i != ji2Var.r0) {
                                    if (i != ji2Var.K0) {
                                        if (i != ji2Var.M0) {
                                            if (i != ji2Var.u0) {
                                                if (i != ji2Var.R0) {
                                                    if (i == ji2Var.j1) {
                                                        ovbVar.setText(ii6.M0(ji2Var.v1 ? 2131752252 : 2131752256, null));
                                                        break;
                                                    }
                                                } else if (!ji2Var.r1) {
                                                    ovbVar.setText(ii6.M0(2131749129, null));
                                                    break;
                                                } else {
                                                    ovbVar.setText(ii6.M0(2131749128, null));
                                                    break;
                                                }
                                            } else {
                                                ovbVar.setText(ii6.M0(2131752857, null));
                                                break;
                                            }
                                        } else {
                                            ovbVar.setText(ii6.M0(2131752344, null));
                                            break;
                                        }
                                    } else {
                                        ovbVar.setText(ii6.M0(2131752370, null));
                                        break;
                                    }
                                } else {
                                    ovbVar.setText(ii6.a0(null, null, 2131749144, fc.K0(ji2Var.getMessagesController().n4.R1.f()), String.valueOf(((int) (ji2Var.getMessagesController().n4.B3.i * ((ji2Var.A1 * (ji2Var.getMessagesController().n4.R1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                ovbVar.setText(ii6.M0(2131749146, null));
                                break;
                            }
                        } else {
                            int o0 = ji2.o0(ji2Var.p1);
                            if (ji2Var.r != null && o0 != 0) {
                                ovbVar.setText(ii6.a0(null, null, 2131744941, o0 < 60 ? ii6.G(o0, "Seconds", new Object[0]) : o0 < 3600 ? ii6.G(o0 / 60, "Minutes", new Object[0]) : ii6.G((o0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                ovbVar.setText(ii6.M0(2131744942, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = ji2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!ji2Var.s || ji2Var.e1 != 0) {
                                        ovbVar.setText("");
                                        break;
                                    } else {
                                        ovbVar.setText(ii6.M0(2131752342, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (ji2Var.z0 == -1) {
                                ovbVar.setText("");
                                break;
                            } else if (!ji2Var.s) {
                                ovbVar.setText(ii6.M0(2131748363, "MegaAdminsInfo"));
                                break;
                            } else {
                                ovbVar.setText(ii6.M0(2131752484, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!ji2Var.s) {
                            if (!ji2Var.w) {
                                ovbVar.setText(ii6.M0(2131747882, null));
                                break;
                            } else {
                                ovbVar.setText(ii6.M0(2131747883, null));
                                break;
                            }
                        } else {
                            ovbVar.setText(ii6.M0(2131747884, null));
                            break;
                        }
                    }
                } else {
                    ovbVar.setText(ii6.M0(2131752431, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                cq6 cq6Var = (cq6) view;
                cq6Var.a(eyb.g6, eyb.A6);
                if (i != ji2Var.z0) {
                    if (i != ji2Var.v0) {
                        if (i != ji2Var.A0) {
                            if (i == ji2Var.t0) {
                                cq6Var.a(eyb.p6, eyb.o6);
                                cq6Var.b(R.drawable.msg_channel, 5, ii6.M0(2131752858, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            cq6Var.a(eyb.p6, eyb.o6);
                            if ((!ji2Var.Q || ji2Var.R) && ji2Var.Z0 == -1 && !ji2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            cq6Var.b(R.drawable.msg_link2, 5, ii6.M0(2131752368, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        cq6Var.b(R.drawable.msg_log, 5, ii6.M0(2131751038, null), ji2Var.x0 > ji2Var.v0);
                        break;
                    }
                } else {
                    int i12 = ji2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    cq6Var.a(eyb.p6, eyb.o6);
                                    if (ji2Var.A0 != -1 || ((!ji2Var.Q || ji2Var.R) && ji2Var.Z0 == -1 && !ji2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!ji2Var.s) {
                                        cq6Var.b(R.drawable.msg_contact_add, 5, ii6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        cq6Var.b(R.drawable.msg_contact_add, 5, ii6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                cq6Var.a(eyb.p6, eyb.o6);
                                cq6Var.b(R.drawable.msg_admin_add, 5, ii6.M0(2131752503, "ChannelAddAdmin"), !ji2Var.Q || ji2Var.R);
                                break;
                            }
                        } else {
                            cq6Var.b(R.drawable.msg_user_remove, 5, ii6.M0(2131752420, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        cq6Var.a(eyb.p6, eyb.o6);
                        cq6Var.b(R.drawable.msg_contact_add, 5, ii6.M0(2131752502, "ChannelAddException"), ji2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                wl5 wl5Var = (wl5) view;
                if (i != ji2Var.D0) {
                    if (i != ji2Var.S) {
                        if (i != ji2Var.N0) {
                            if (i != ji2Var.s0) {
                                if (i == ji2Var.p0) {
                                    wl5Var.setText(ii6.M0(2131749145, null));
                                    break;
                                }
                            } else {
                                wl5Var.setText(ii6.M0(2131752859, null));
                                break;
                            }
                        } else {
                            wl5Var.setText(ii6.M0(2131744944, null));
                            break;
                        }
                    } else {
                        wl5Var.setText(ii6.M0(ji2Var.w ? 2131751844 : 2131752296, null));
                        break;
                    }
                } else if (ji2Var.O != 0) {
                    wl5Var.setText(ii6.M0(2131752268, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = ji2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : ji2Var.F.size();
                    if (size == 0) {
                        wl5Var.setText(ii6.M0(2131752419, null));
                        break;
                    } else {
                        wl5Var.setText(ii6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                wwb wwbVar = (wwb) view;
                String M03 = ii6.M0(2131752421, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = ji2Var.r;
                wwbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                bvb bvbVar = (bvb) view;
                bvbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = bvbVar.getCheckBox();
                int i13 = eyb.l7;
                int i14 = eyb.P6;
                int i15 = eyb.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = bvbVar.getTag() != null && ((Integer) bvbVar.getTag()).intValue() == i;
                bvbVar.setTag(Integer.valueOf(i));
                if (i == ji2Var.g0) {
                    bvbVar.d(ii6.M0(ji2Var.w ? 2131751926 : 2131743274, null), (ji2Var.E.change_info || bf2.t0(ji2Var.n)) ? false : true, ji2Var.l0 != -1, z27);
                } else if (i == ji2Var.m0) {
                    bvbVar.d(ii6.M0(2131751925, null), !ji2Var.E.manage_linked_peers, false, z27);
                } else if (i == ji2Var.h0) {
                    bvbVar.d(ii6.M0(2131743269, "UserRestrictionsInviteUsers"), !ji2Var.E.invite_users, true, z27);
                } else if (i == ji2Var.i0) {
                    bvbVar.d(ii6.M0(2131743250, null), (ji2Var.E.pin_messages || bf2.t0(ji2Var.n)) ? false : true, true, z27);
                } else if (i == ji2Var.j0) {
                    bvbVar.d(ii6.M0(2131743271, null), !ji2Var.E.edit_rank, true, z27);
                } else if (i == ji2Var.T) {
                    bvbVar.d(ii6.M0(2131743243, "UserRestrictionsSendText"), !ji2Var.E.send_plain, true, z27);
                } else if (i == ji2Var.Q0) {
                    bvbVar.d(ii6.M0(2131749130, null), ji2Var.r1, false, z27);
                    bvbVar.getCheckBox().setDrawIconType(0);
                    bvbVar.getCheckBox().d(eyb.G6, eyb.H6, i15, i15);
                } else if (i == ji2Var.U) {
                    int p0 = ji2.p0(ji2Var.E);
                    bvbVar.d(ii6.M0(2131743248, "UserRestrictionsSendMedia"), p0 > 0, true, z27);
                    Locale locale = Locale.US;
                    bvbVar.a(new ww4(this, bvbVar, false, (byte) 5), ds1.q(p0, "/10"), !ji2Var.l1);
                } else if (i == ji2Var.e0) {
                    bvbVar.d(ii6.M0(2131743244, "UserRestrictionsSendStickers"), !ji2Var.E.send_stickers, true, z27);
                } else if (i == ji2Var.f0) {
                    bvbVar.d(ii6.M0(2131743270, "UserRestrictionsEmbedLinks"), !ji2Var.E.embed_links, true, z27);
                } else if (i == ji2Var.d0) {
                    bvbVar.d(ii6.M0(2131743246, "UserRestrictionsSendPollsShort"), !ji2Var.E.send_polls, true, false);
                } else if (i == ji2Var.l0) {
                    bvbVar.d(ii6.M0(2131751659, "CreateTopicsPermission"), !ji2Var.E.manage_topics, false, z27);
                }
                if (i == ji2Var.i0 || i == ji2Var.g0) {
                    i5 = ((e) ji2Var).currentAccount;
                    if (bf2.Z(i5, ji2Var.N)) {
                        bvbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!bf2.w(2, ji2Var.n)) {
                    bvbVar.setIcon(0);
                    break;
                } else if ((i == ji2Var.h0 && !bf2.y(3, ji2Var.n)) || ((i == ji2Var.i0 && !bf2.y(0, ji2Var.n)) || ((i == ji2Var.g0 && !bf2.y(1, ji2Var.n)) || ((i == ji2Var.l0 && !bf2.y(15, ji2Var.n)) || (bf2.t0(ji2Var.n) && (i == ji2Var.i0 || i == ji2Var.g0)))))) {
                    bvbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    bvbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                vb5 vb5Var = (vb5) view;
                if (i != ji2Var.Z0) {
                    if (i != ji2Var.W0) {
                        if (i != ji2Var.T0) {
                            if (i == ji2Var.g1) {
                                vb5Var.setText("");
                                break;
                            }
                        } else if (bf2.T(ji2Var.n) && !ji2Var.n.megagroup) {
                            vb5Var.setText(ii6.M0(2131752392, "ChannelContacts"));
                            break;
                        } else {
                            vb5Var.setText(ii6.M0(2131749177, "GroupContacts"));
                            break;
                        }
                    } else {
                        vb5Var.setText(ii6.M0(2131752416, "ChannelBots"));
                        break;
                    }
                } else if (bf2.T(ji2Var.n) && !ji2Var.n.megagroup) {
                    vb5Var.setText(ii6.M0(2131752298, "ChannelOtherSubscribers"));
                    break;
                } else {
                    vb5Var.setText(ii6.M0(2131752300, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                ro4 ro4Var = (ro4) view;
                if (ji2Var.O != 0) {
                    ro4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = ji2Var.r;
                    ro4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                yub yubVar = (yub) view;
                if (i != ji2Var.x0) {
                    if (i != ji2Var.J0) {
                        if (i == ji2Var.L0) {
                            yubVar.getCheckBox().setIcon(0);
                            String M04 = ii6.M0(2131752345, null);
                            TLRPC.Chat chat = ji2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            yubVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = yubVar.getCheckBox();
                        if (bf2.y(2, ji2Var.n) && ((chatFull = ji2Var.r) == null || chatFull.participants_hidden || ji2Var.n0() >= ji2Var.getMessagesController().n4.A1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = ii6.M0(2131752371, null);
                        TLRPC.ChatFull chatFull6 = ji2Var.r;
                        yubVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = yubVar.getCheckBox();
                    if (bf2.y(13, ji2Var.n) && ((chatFull2 = ji2Var.r) == null || chatFull2.antispam || ji2Var.n0() >= ji2Var.getMessagesController().n4.z1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = ii6.M0(2131752436, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = ji2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    yubVar.n(R.drawable.msg_policy, M06, r12);
                    break;
                }
                break;
            case 13:
                dj2 dj2Var = (dj2) view;
                boolean z28 = dj2Var.getTag() != null && ((Integer) dj2Var.getTag()).intValue() == i;
                dj2Var.setTag(Integer.valueOf(i));
                if (i != ji2Var.V) {
                    if (i != ji2Var.W) {
                        if (i != ji2Var.X) {
                            if (i != ji2Var.Y) {
                                if (i != ji2Var.Z) {
                                    if (i != ji2Var.a0) {
                                        if (i != ji2Var.b0) {
                                            if (i != ji2Var.c0) {
                                                if (i != ji2Var.k0) {
                                                    if (i != ji2Var.d0) {
                                                        dj2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        dj2Var.e(ii6.M0(2131745236, "SendMediaPolls"), "", !ji2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    dj2Var.e(ii6.M0(2131743245, null), "", !ji2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = ii6.M0(2131745244, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = ji2Var.E;
                                                dj2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            dj2Var.e(ii6.M0(2131745240, "SendMediaPermissionRound"), "", !ji2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        dj2Var.e(ii6.M0(2131745237, "SendMediaPermissionVoice"), "", !ji2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    dj2Var.e(ii6.M0(2131745243, "SendMediaPermissionFiles"), "", !ji2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                dj2Var.e(ii6.M0(2131745242, "SendMediaPermissionMusic"), "", !ji2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            dj2Var.e(ii6.M0(2131745239, "SendMediaPermissionStickersGifs"), "", !ji2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        dj2Var.e(ii6.M0(2131745238, "SendMediaPermissionVideos"), "", !ji2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    dj2Var.e(ii6.M0(2131745241, "SendMediaPermissionPhotos"), "", !ji2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                cvb cvbVar = (cvb) view;
                if (i != ji2Var.h1) {
                    if (i != ji2Var.i1) {
                        if (i == ji2Var.n0) {
                            cvbVar.f(ii6.M0(2131749147, null), ji2Var.y1, false);
                            break;
                        }
                    } else {
                        cvbVar.f(ii6.M0(2131752253, null), ji2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = ii6.M0(2131752255, null);
                    boolean z29 = ji2Var.v1;
                    cvbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                swa swaVar = (swa) view;
                if (i == ji2Var.q0) {
                    int[] a = swa.a(new int[]{1, 10, 50, 100, sv7.d3, sv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ji2Var.getMessagesController().n4.Q1.f());
                    int k = (int) Utilities.k(ji2Var.A1, ji2Var.getMessagesController().n4.Q1.f(), 1L);
                    p32 p32Var = new p32((byte) 10);
                    rwa rwaVar = new rwa();
                    rwaVar.c = a;
                    rwaVar.d = (byte) 20;
                    rwaVar.e = p32Var;
                    swaVar.d(k, rwaVar, new ah2(this, (byte) 24));
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        ji2 ji2Var = this.d;
        switch (i) {
            case 0:
                int i2 = ji2Var.O;
                fq6 fq6Var = new fq6(this.c, (i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, ji2Var.e1 == 0, null);
                fq6Var.setDelegate(new ei2(this, false ? 1 : 0));
                view2 = fq6Var;
                view = view2;
                break;
            case 1:
                view = new ovb(context);
                break;
            case 2:
                view = new cq6(context, null);
                break;
            case 3:
                view = new ama(context, (qs9) null);
                break;
            case 4:
                ovb ovbVar = new ovb(context);
                if (!ji2Var.s) {
                    if (!ji2Var.w) {
                        ovbVar.setText(ii6.M0(2131747882, null));
                        view = ovbVar;
                        break;
                    } else {
                        ovbVar.setText(ii6.M0(2131747883, null));
                        view = ovbVar;
                        break;
                    }
                } else {
                    ovbVar.setText(ii6.M0(2131747884, null));
                    view = ovbVar;
                    break;
                }
            case 5:
                wl5 wl5Var = new wl5(this.c, eyb.F6, 21, 11, false, null);
                wl5Var.setHeight(43);
                view2 = wl5Var;
                view = view2;
                break;
            case 6:
                view = new wwb(context);
                break;
            case 7:
            case 14:
                view = new bvb(context);
                break;
            case 8:
                aybVar = ((e) ji2Var).resourceProvider;
                View vb5Var = new vb5(26, aybVar, context);
                vb5Var.setBackground(null);
                view = vb5Var;
                break;
            case 9:
            default:
                qwa qwaVar = new qwa(context, null);
                qwaVar.b(ji2Var.p1, null, ii6.M0(2131744939, "SlowmodeOff"), ii6.a0(null, null, 2131744938, 5), ii6.a0(null, null, 2131744938, 10), ii6.a0(null, null, 2131744938, 30), ii6.a0(null, null, 2131744940, 1), ii6.a0(null, null, 2131744940, 5), ii6.a0(null, null, 2131744940, 15), ii6.a0(null, null, 2131744943, 1));
                qwaVar.setCallback(new ei2(this, b));
                view = qwaVar;
                break;
            case 10:
                view = new nh6(context, bm.M(40.0f), bm.M(120.0f));
                break;
            case 11:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(6);
                ro4Var.x = false;
                ro4Var.setUseHeaderOffset(false);
                ro4Var.setPaddingLeft(bm.M(5.0f));
                rg9 rg9Var = new rg9(-1, -1);
                int M = bm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) rg9Var).topMargin = bm.M(30.0f);
                ro4Var.setLayoutParams(rg9Var);
                view = ro4Var;
                break;
            case 12:
                yub yubVar = new yub(23, ji2Var.getResourceProvider(), this.c, false, true);
                yubVar.x = (byte) 50;
                view = yubVar;
                break;
            case 13:
                dj2 dj2Var = new dj2(this.c, 4, 21, false, ji2Var.getResourceProvider());
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(eyb.P6, eyb.a7, eyb.e7);
                dj2Var.setEnabled(true);
                view = dj2Var;
                break;
            case 15:
                qwa qwaVar2 = new qwa(context, null);
                Drawable[] drawableArr = {ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = ji2Var.s1;
                qwaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                qwaVar2.setCallback(new ei2(this, r5));
                view2 = qwaVar2;
                view = view2;
                break;
            case 16:
                view = new cvb(context, ji2Var.getResourceProvider());
                break;
            case 17:
                view = new swa(context, ji2Var.getResourceProvider());
                break;
        }
        return new of9(view);
    }
}
