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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rh2 extends bh9 {
    public final Context c;
    public final /* synthetic */ vh2 d;

    public rh2(vh2 vh2Var, Context context) {
        this.d = vh2Var;
        this.c = context;
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // bh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 16) {
            vh2 vh2Var = this.d;
            if (i == 7 || i == 14) {
                return qe2.w(2, vh2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((fr6) ci9Var.a).getCurrentObject();
                if (vh2Var.R != 1 && (currentObject instanceof k2d) && ((k2d) currentObject).self) {
                    return false;
                }
            } else {
                int b = ci9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == vh2Var.A0) {
                            return qe2.y(13, vh2Var.n);
                        }
                        if (b == vh2Var.M0) {
                            return qe2.y(2, vh2Var.n);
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
        vh2 vh2Var = this.d;
        int i2 = vh2Var.H0;
        if (i >= i2 && i < vh2Var.I0) {
            return (TLObject) vh2Var.I.get(i - i2);
        }
        int i3 = vh2Var.X0;
        if (i >= i3 && i < vh2Var.Y0) {
            return (TLObject) vh2Var.K.get(i - i3);
        }
        int i4 = vh2Var.a1;
        if (i < i4 || i >= vh2Var.b1) {
            return null;
        }
        return (TLObject) vh2Var.J.get(i - i4);
    }

    @Override // gh9
    public final int b() {
        return this.d.g1;
    }

    @Override // gh9
    public final int d(int i) {
        vh2 vh2Var = this.d;
        if (i == vh2Var.C0 || i == vh2Var.D0 || i == vh2Var.y0 || i == vh2Var.w0) {
            return 2;
        }
        if (i >= vh2Var.H0 && i < vh2Var.I0) {
            return 0;
        }
        if (i >= vh2Var.a1 && i < vh2Var.b1) {
            return 0;
        }
        if (i >= vh2Var.X0 && i < vh2Var.Y0) {
            return 0;
        }
        if (i == vh2Var.F0 || i == vh2Var.J0 || i == vh2Var.K0) {
            return 3;
        }
        if (i == vh2Var.G0 || i == vh2Var.V || i == vh2Var.Q0 || i == vh2Var.v0 || i == vh2Var.s0) {
            return 5;
        }
        if (i == vh2Var.e1 || i == vh2Var.S0 || i == vh2Var.U0 || i == vh2Var.x0 || i == vh2Var.B0 || i == vh2Var.N0 || i == vh2Var.P0 || i == vh2Var.m1 || i == vh2Var.r0 || i == vh2Var.u0) {
            return 1;
        }
        if (i == vh2Var.f1) {
            return 4;
        }
        if (i == vh2Var.E0) {
            return 6;
        }
        if (i == vh2Var.j0 || i == vh2Var.k0 || i == vh2Var.p0 || i == vh2Var.l0 || i == vh2Var.m0 || i == vh2Var.W || i == vh2Var.h0 || i == vh2Var.i0 || i == vh2Var.o0 || i == vh2Var.T0) {
            return 7;
        }
        if (i == vh2Var.c1 || i == vh2Var.W0 || i == vh2Var.Z0 || i == vh2Var.j1) {
            return 8;
        }
        if (i == vh2Var.R0) {
            return 9;
        }
        if (i == vh2Var.d1) {
            return 10;
        }
        if (i == vh2Var.i1) {
            return 11;
        }
        if (i == vh2Var.A0 || i == vh2Var.M0 || i == vh2Var.O0) {
            return 12;
        }
        if (vh2Var.y0(i)) {
            return 13;
        }
        if (i == vh2Var.X) {
            return 14;
        }
        if (i == vh2Var.V0) {
            return 15;
        }
        if (i == vh2Var.k1 || i == vh2Var.l1 || i == vh2Var.q0) {
            return 16;
        }
        return i == vh2Var.t0 ? 17 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:472:0x0865, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x087e, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x087c, code lost:
    
        if (r3.n.megagroup == false) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0bcf  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        int i2;
        Object[] objArr;
        long j;
        CharSequence charSequence;
        boolean z;
        long j2;
        int i3;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z3;
        long j3;
        long j4;
        int i4;
        Object[] objArr2;
        TLObject O0;
        boolean z4;
        CharSequence charSequence2;
        k2d b2;
        CharSequence M0;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        k2d b22;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        dxb dxbVar;
        dxb dxbVar2;
        vh2 vh2Var = this.d;
        int i6 = ci9Var.f;
        View view = ci9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                fr6 fr6Var = (fr6) view;
                fr6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < vh2Var.H0 || i >= (i2 = vh2Var.I0)) {
                    if (i >= vh2Var.X0 && i < (i2 = vh2Var.Y0)) {
                        if (qe2.T(vh2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = vh2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (qe2.T(vh2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof k2d) {
                    j = 0;
                    long j5 = ((k2d) E).id;
                    tL_chatBannedRights = null;
                    z = false;
                    z2 = false;
                    i3 = 0;
                    z3 = false;
                    j2 = j5;
                    j4 = 0;
                    charSequence = "";
                    j3 = 0;
                } else {
                    j = 0;
                    if (E instanceof TLRPC.ChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                        long G1 = dc7.G1(channelParticipant.peer);
                        j4 = channelParticipant.kicked_by;
                        charSequence = "";
                        j3 = channelParticipant.promoted_by;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = channelParticipant.banned_rights;
                        int i8 = channelParticipant.date;
                        boolean z7 = channelParticipant instanceof TLRPC.TL_channelParticipantBanned;
                        z2 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                        z3 = z7;
                        i3 = i8;
                        tL_chatBannedRights = tL_chatBannedRights3;
                        j2 = G1;
                    } else {
                        charSequence = "";
                        if (E instanceof TLRPC.ChatParticipant) {
                            TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) E;
                            long j6 = chatParticipant.user_id;
                            int i9 = chatParticipant.date;
                            boolean z8 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                            z = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                            j2 = j6;
                            i3 = i9;
                            z2 = z8;
                            tL_chatBannedRights = null;
                            z3 = false;
                            j3 = 0;
                            j4 = 0;
                        }
                    }
                }
                boolean z9 = z;
                if (j2 > j) {
                    i4 = i2;
                    O0 = vh2Var.getMessagesController().b2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = vh2Var.getMessagesController().O0(Long.valueOf(-j2));
                }
                if (O0 != null) {
                    int i10 = vh2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    fr6Var.c(O0, null, (!objArr2 == true || i3 == 0) ? null : fj6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (b2 = vh2Var.getMessagesController().b2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (b2.id == j2) {
                                        M0 = fj6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = fj6.a0(null, null, 2131751231, faf.r(b2));
                                    }
                                    fr6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = fj6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                fr6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (b22 = vh2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = fj6.a0(null, null, 2131743147, faf.r(b22));
                            }
                            fr6Var.c(O0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && vh2Var.H.view_messages != z10) {
                                sb2.append(fj6.M0(2131743120, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && vh2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743110, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || vh2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && vh2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(fj6.M0(2131743115, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && vh2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(fj6.M0(2131743109, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && vh2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(fj6.M0(2131743116, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && vh2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(fj6.M0(2131743118, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && vh2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(fj6.M0(2131743108, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && vh2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(fj6.M0(2131743112, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743117, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && vh2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743111, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && vh2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743114, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && vh2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743123, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && vh2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743122, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && vh2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743121, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && vh2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743124, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && vh2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743113, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && vh2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(fj6.M0(2131743125, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        fr6Var.c(O0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                fje fjeVar = (fje) view;
                if (i != vh2Var.B0) {
                    if (i != vh2Var.e1) {
                        if (i != vh2Var.S0) {
                            if (i != vh2Var.r0) {
                                if (i != vh2Var.u0) {
                                    if (i != vh2Var.N0) {
                                        if (i != vh2Var.P0) {
                                            if (i != vh2Var.x0) {
                                                if (i != vh2Var.U0) {
                                                    if (i == vh2Var.m1) {
                                                        fjeVar.setText(fj6.M0(vh2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!vh2Var.u1) {
                                                    fjeVar.setText(fj6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    fjeVar.setText(fj6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                fjeVar.setText(fj6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            fjeVar.setText(fj6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        fjeVar.setText(fj6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    fjeVar.setText(fj6.a0(null, null, 2131749065, dc.R0(vh2Var.getMessagesController().r4.a2.f()), String.valueOf(((int) (vh2Var.getMessagesController().r4.K3.i * ((vh2Var.D1 * (vh2Var.getMessagesController().r4.a2.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                fjeVar.setText(fj6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int v0 = vh2.v0(vh2Var.s1);
                            if (vh2Var.r != null && v0 != 0) {
                                fjeVar.setText(fj6.a0(null, null, 2131744801, v0 < 60 ? fj6.G(v0, "Seconds", new Object[0]) : v0 < 3600 ? fj6.G(v0 / 60, "Minutes", new Object[0]) : fj6.G((v0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                fjeVar.setText(fj6.M0(2131744802, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = vh2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!vh2Var.s || vh2Var.h1 != 0) {
                                        fjeVar.setText("");
                                        break;
                                    } else {
                                        fjeVar.setText(fj6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (vh2Var.C0 == -1) {
                                fjeVar.setText("");
                                break;
                            } else if (!vh2Var.s) {
                                fjeVar.setText(fj6.M0(2131748251, "MegaAdminsInfo"));
                                break;
                            } else {
                                fjeVar.setText(fj6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!vh2Var.s) {
                            if (!vh2Var.w) {
                                fjeVar.setText(fj6.M0(2131747772, null));
                                break;
                            } else {
                                fjeVar.setText(fj6.M0(2131747773, null));
                                break;
                            }
                        } else {
                            fjeVar.setText(fj6.M0(2131747774, null));
                            break;
                        }
                    }
                } else {
                    fjeVar.setText(fj6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                br6 br6Var = (br6) view;
                br6Var.a(yle.g6, yle.A6);
                if (i != vh2Var.C0) {
                    if (i != vh2Var.y0) {
                        if (i != vh2Var.D0) {
                            if (i == vh2Var.w0) {
                                br6Var.a(yle.p6, yle.o6);
                                br6Var.b(R.drawable.msg_channel, 5, fj6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            br6Var.a(yle.p6, yle.o6);
                            if ((!vh2Var.T || vh2Var.U) && vh2Var.c1 == -1 && !vh2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            br6Var.b(R.drawable.msg_link2, 5, fj6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        br6Var.b(R.drawable.msg_log, 5, fj6.M0(2131751002, null), vh2Var.A0 > vh2Var.y0);
                        break;
                    }
                } else {
                    int i12 = vh2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    br6Var.a(yle.p6, yle.o6);
                                    if (vh2Var.D0 != -1 || ((!vh2Var.T || vh2Var.U) && vh2Var.c1 == -1 && !vh2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!vh2Var.s) {
                                        br6Var.b(R.drawable.msg_contact_add, 5, fj6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        br6Var.b(R.drawable.msg_contact_add, 5, fj6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                br6Var.a(yle.p6, yle.o6);
                                br6Var.b(R.drawable.msg_admin_add, 5, fj6.M0(2131752471, "ChannelAddAdmin"), !vh2Var.T || vh2Var.U);
                                break;
                            }
                        } else {
                            br6Var.b(R.drawable.msg_user_remove, 5, fj6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        br6Var.a(yle.p6, yle.o6);
                        br6Var.b(R.drawable.msg_contact_add, 5, fj6.M0(2131752470, "ChannelAddException"), vh2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                bm5 bm5Var = (bm5) view;
                if (i != vh2Var.G0) {
                    if (i != vh2Var.V) {
                        if (i != vh2Var.Q0) {
                            if (i != vh2Var.v0) {
                                if (i == vh2Var.s0) {
                                    bm5Var.setText(fj6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                bm5Var.setText(fj6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            bm5Var.setText(fj6.M0(2131744804, null));
                            break;
                        }
                    } else {
                        bm5Var.setText(fj6.M0(vh2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (vh2Var.R != 0) {
                    bm5Var.setText(fj6.M0(2131752233, null));
                    break;
                } else {
                    dxb dxbVar3 = vh2Var.r;
                    int size = dxbVar3 != null ? dxbVar3.kicked_count : vh2Var.I.size();
                    if (size == 0) {
                        bm5Var.setText(fj6.M0(2131752387, null));
                        break;
                    } else {
                        bm5Var.setText(fj6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                nke nkeVar = (nke) view;
                String M02 = fj6.M0(2131752389, "ChannelBlacklist");
                dxb dxbVar4 = vh2Var.r;
                nkeVar.c(M02, String.format("%d", Integer.valueOf(dxbVar4 != null ? dxbVar4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                sie sieVar = (sie) view;
                sieVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = sieVar.getCheckBox();
                int i13 = yle.l7;
                int i14 = yle.P6;
                int i15 = yle.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = sieVar.getTag() != null && ((Integer) sieVar.getTag()).intValue() == i;
                sieVar.setTag(Integer.valueOf(i));
                if (i == vh2Var.j0) {
                    sieVar.d(fj6.M0(vh2Var.w ? 2131751890 : 2131743131, null), (vh2Var.H.change_info || qe2.t0(vh2Var.n)) ? false : true, vh2Var.o0 != -1, z26);
                } else if (i == vh2Var.p0) {
                    sieVar.d(fj6.M0(2131751889, null), !vh2Var.H.manage_linked_peers, false, z26);
                } else if (i == vh2Var.k0) {
                    sieVar.d(fj6.M0(2131743126, "UserRestrictionsInviteUsers"), !vh2Var.H.invite_users, true, z26);
                } else if (i == vh2Var.l0) {
                    sieVar.d(fj6.M0(2131743107, null), (vh2Var.H.pin_messages || qe2.t0(vh2Var.n)) ? false : true, true, z26);
                } else if (i == vh2Var.m0) {
                    sieVar.d(fj6.M0(2131743128, null), !vh2Var.H.edit_rank, true, z26);
                } else if (i == vh2Var.W) {
                    sieVar.d(fj6.M0(2131743100, "UserRestrictionsSendText"), !vh2Var.H.send_plain, true, z26);
                } else if (i == vh2Var.T0) {
                    sieVar.d(fj6.M0(2131749051, null), vh2Var.u1, false, z26);
                    sieVar.getCheckBox().setDrawIconType(0);
                    sieVar.getCheckBox().d(yle.G6, yle.H6, i15, i15);
                } else if (i == vh2Var.X) {
                    int w0 = vh2.w0(vh2Var.H);
                    sieVar.d(fj6.M0(2131743105, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    sieVar.a(new ay4(this, sieVar, r13, b), oq1.o(w0, "/10"), !vh2Var.o1);
                } else if (i == vh2Var.h0) {
                    sieVar.d(fj6.M0(2131743101, "UserRestrictionsSendStickers"), !vh2Var.H.send_stickers, true, z26);
                } else if (i == vh2Var.i0) {
                    sieVar.d(fj6.M0(2131743127, "UserRestrictionsEmbedLinks"), !vh2Var.H.embed_links, true, z26);
                } else if (i == vh2Var.g0) {
                    sieVar.d(fj6.M0(2131743103, "UserRestrictionsSendPollsShort"), !vh2Var.H.send_polls, true, false);
                } else if (i == vh2Var.o0) {
                    sieVar.d(fj6.M0(2131751623, "CreateTopicsPermission"), !vh2Var.H.manage_topics, false, z26);
                }
                if (i == vh2Var.l0 || i == vh2Var.j0) {
                    i5 = ((e) vh2Var).currentAccount;
                    if (qe2.Z(i5, vh2Var.Q)) {
                        sieVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!qe2.w(2, vh2Var.n)) {
                    sieVar.setIcon(0);
                    break;
                } else if ((i == vh2Var.k0 && !qe2.y(3, vh2Var.n)) || ((i == vh2Var.l0 && !qe2.y(0, vh2Var.n)) || ((i == vh2Var.j0 && !qe2.y(1, vh2Var.n)) || ((i == vh2Var.o0 && !qe2.y(15, vh2Var.n)) || (qe2.t0(vh2Var.n) && (i == vh2Var.l0 || i == vh2Var.j0)))))) {
                    sieVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    sieVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                kd5 kd5Var = (kd5) view;
                if (i != vh2Var.c1) {
                    if (i != vh2Var.Z0) {
                        if (i != vh2Var.W0) {
                            if (i == vh2Var.j1) {
                                kd5Var.setText("");
                                break;
                            }
                        } else if (qe2.T(vh2Var.n) && !vh2Var.n.megagroup) {
                            kd5Var.setText(fj6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            kd5Var.setText(fj6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        kd5Var.setText(fj6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (qe2.T(vh2Var.n) && !vh2Var.n.megagroup) {
                    kd5Var.setText(fj6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    kd5Var.setText(fj6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                lp4 lp4Var = (lp4) view;
                if (vh2Var.R != 0) {
                    lp4Var.setItemsCount(1);
                    break;
                } else {
                    dxb dxbVar5 = vh2Var.r;
                    lp4Var.setItemsCount(dxbVar5 != null ? dxbVar5.kicked_count : 1);
                    break;
                }
            case 12:
                pie pieVar = (pie) view;
                if (i != vh2Var.A0) {
                    if (i != vh2Var.M0) {
                        if (i == vh2Var.O0) {
                            pieVar.getCheckBox().setIcon(0);
                            String M03 = fj6.M0(2131752310, null);
                            bxb bxbVar = vh2Var.n;
                            if (bxbVar != null && (tL_chatBannedRights2 = bxbVar.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            pieVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = pieVar.getCheckBox();
                        if (qe2.y(2, vh2Var.n) && ((dxbVar = vh2Var.r) == null || dxbVar.participants_hidden || vh2Var.u0() >= vh2Var.getMessagesController().r4.J1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = fj6.M0(2131752336, null);
                        dxb dxbVar6 = vh2Var.r;
                        pieVar.l(M04, dxbVar6 != null && dxbVar6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = pieVar.getCheckBox();
                    if (qe2.y(13, vh2Var.n) && ((dxbVar2 = vh2Var.r) == null || dxbVar2.antispam || vh2Var.u0() >= vh2Var.getMessagesController().r4.I1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = fj6.M0(2131752404, "ChannelAntiSpam");
                    dxb dxbVar7 = vh2Var.r;
                    if (dxbVar7 != null && dxbVar7.antispam) {
                        r13 = true;
                    }
                    pieVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                oi2 oi2Var = (oi2) view;
                boolean z27 = oi2Var.getTag() != null && ((Integer) oi2Var.getTag()).intValue() == i;
                oi2Var.setTag(Integer.valueOf(i));
                if (i != vh2Var.Y) {
                    if (i != vh2Var.Z) {
                        if (i != vh2Var.a0) {
                            if (i != vh2Var.b0) {
                                if (i != vh2Var.c0) {
                                    if (i != vh2Var.d0) {
                                        if (i != vh2Var.e0) {
                                            if (i != vh2Var.f0) {
                                                if (i != vh2Var.n0) {
                                                    if (i != vh2Var.g0) {
                                                        oi2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        oi2Var.e(fj6.M0(2131745125, "SendMediaPolls"), "", !vh2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    oi2Var.e(fj6.M0(2131743102, null), "", !vh2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = fj6.M0(2131745133, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = vh2Var.H;
                                                oi2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            oi2Var.e(fj6.M0(2131745129, "SendMediaPermissionRound"), "", !vh2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        oi2Var.e(fj6.M0(2131745126, "SendMediaPermissionVoice"), "", !vh2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    oi2Var.e(fj6.M0(2131745132, "SendMediaPermissionFiles"), "", !vh2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                oi2Var.e(fj6.M0(2131745131, "SendMediaPermissionMusic"), "", !vh2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            oi2Var.e(fj6.M0(2131745128, "SendMediaPermissionStickersGifs"), "", !vh2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        oi2Var.e(fj6.M0(2131745127, "SendMediaPermissionVideos"), "", !vh2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    oi2Var.e(fj6.M0(2131745130, "SendMediaPermissionPhotos"), "", !vh2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                tie tieVar = (tie) view;
                if (i != vh2Var.k1) {
                    if (i != vh2Var.l1) {
                        if (i == vh2Var.q0) {
                            tieVar.f(fj6.M0(2131749068, null), vh2Var.B1, false);
                            break;
                        }
                    } else {
                        tieVar.f(fj6.M0(2131752218, null), vh2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = fj6.M0(2131752220, null);
                    boolean z28 = vh2Var.y1;
                    tieVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                zwa zwaVar = (zwa) view;
                if (i == vh2Var.t0) {
                    int[] a = zwa.a(new int[]{1, 10, 50, 100, ex7.d3, ex7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) vh2Var.getMessagesController().r4.Z1.f());
                    int k = (int) Utilities.k(vh2Var.D1, vh2Var.getMessagesController().r4.Z1.f(), 1L);
                    ay1 ay1Var = new ay1((byte) 13);
                    ywa ywaVar = new ywa();
                    ywaVar.c = a;
                    ywaVar.d = (byte) 20;
                    ywaVar.e = ay1Var;
                    zwaVar.d(k, ywaVar, new ng2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        vh2 vh2Var = this.d;
        switch (i) {
            case 0:
                int i2 = vh2Var.R;
                fr6 fr6Var = new fr6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, vh2Var.h1 == 0);
                fr6Var.setDelegate(new qh2(this, false ? 1 : 0));
                view2 = fr6Var;
                view = view2;
                break;
            case 1:
                view = new fje(context);
                break;
            case 2:
                view = new br6(context, null);
                break;
            case 3:
                view = new tma(context, (y69) null);
                break;
            case 4:
                fje fjeVar = new fje(context);
                if (!vh2Var.s) {
                    if (!vh2Var.w) {
                        fjeVar.setText(fj6.M0(2131747772, null));
                        view = fjeVar;
                        break;
                    } else {
                        fjeVar.setText(fj6.M0(2131747773, null));
                        view = fjeVar;
                        break;
                    }
                } else {
                    fjeVar.setText(fj6.M0(2131747774, null));
                    view = fjeVar;
                    break;
                }
            case 5:
                bm5 bm5Var = new bm5(this.c, yle.F6, 21, 11, false, null);
                bm5Var.setHeight(43);
                view2 = bm5Var;
                view = view2;
                break;
            case 6:
                view = new nke(context);
                break;
            case 7:
            case 14:
                view = new sie(context);
                break;
            case 8:
                uleVar = ((e) vh2Var).resourceProvider;
                View kd5Var = new kd5(26, uleVar, context);
                kd5Var.setBackground(null);
                view = kd5Var;
                break;
            case 9:
            default:
                xwa xwaVar = new xwa(context, null);
                xwaVar.b(vh2Var.s1, null, fj6.M0(2131744799, "SlowmodeOff"), fj6.a0(null, null, 2131744798, 5), fj6.a0(null, null, 2131744798, 10), fj6.a0(null, null, 2131744798, 30), fj6.a0(null, null, 2131744800, 1), fj6.a0(null, null, 2131744800, 5), fj6.a0(null, null, 2131744800, 15), fj6.a0(null, null, 2131744803, 1));
                xwaVar.setCallback(new qh2(this, b));
                view = xwaVar;
                break;
            case 10:
                view = new th6(context, nm.M(40.0f), nm.M(120.0f));
                break;
            case 11:
                lp4 lp4Var = new lp4(context, null);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(6);
                lp4Var.x = false;
                lp4Var.setUseHeaderOffset(false);
                lp4Var.setPaddingLeft(nm.M(5.0f));
                oh9 oh9Var = new oh9(-1, -1);
                int M = nm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) oh9Var).topMargin = nm.M(30.0f);
                lp4Var.setLayoutParams(oh9Var);
                view = lp4Var;
                break;
            case 12:
                pie pieVar = new pie(23, vh2Var.getResourceProvider(), this.c, false, true);
                pieVar.x = (byte) 50;
                view = pieVar;
                break;
            case 13:
                oi2 oi2Var = new oi2(4, 21, vh2Var.getResourceProvider(), this.c, false);
                oi2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                oi2Var.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                oi2Var.setEnabled(true);
                view = oi2Var;
                break;
            case 15:
                xwa xwaVar2 = new xwa(context, null);
                Drawable[] drawableArr = {vh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), vh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), vh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), vh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), vh2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = vh2Var.v1;
                xwaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                xwaVar2.setCallback(new qh2(this, r5));
                view2 = xwaVar2;
                view = view2;
                break;
            case 16:
                view = new tie(context, vh2Var.getResourceProvider());
                break;
            case 17:
                view = new zwa(context, vh2Var.getResourceProvider());
                break;
        }
        return new mg9(view);
    }
}
