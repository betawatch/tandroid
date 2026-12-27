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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dk2 extends no9 {
    public final Context c;
    public final /* synthetic */ hk2 d;

    public dk2(hk2 hk2Var, Context context) {
        this.d = hk2Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // no9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 16) {
            hk2 hk2Var = this.d;
            if (i == 7 || i == 14) {
                return yg2.w(2, hk2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((sw6) pp9Var.a).getCurrentObject();
                if (hk2Var.R != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = pp9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == hk2Var.A0) {
                            return yg2.y(13, hk2Var.n);
                        }
                        if (b == hk2Var.M0) {
                            return yg2.y(2, hk2Var.n);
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
        hk2 hk2Var = this.d;
        int i2 = hk2Var.H0;
        if (i >= i2 && i < hk2Var.I0) {
            return (TLObject) hk2Var.I.get(i - i2);
        }
        int i3 = hk2Var.X0;
        if (i >= i3 && i < hk2Var.Y0) {
            return (TLObject) hk2Var.K.get(i - i3);
        }
        int i4 = hk2Var.a1;
        if (i < i4 || i >= hk2Var.b1) {
            return null;
        }
        return (TLObject) hk2Var.J.get(i - i4);
    }

    @Override // to9
    public final int b() {
        return this.d.g1;
    }

    @Override // to9
    public final int d(int i) {
        hk2 hk2Var = this.d;
        if (i == hk2Var.C0 || i == hk2Var.D0 || i == hk2Var.y0 || i == hk2Var.w0) {
            return 2;
        }
        if (i >= hk2Var.H0 && i < hk2Var.I0) {
            return 0;
        }
        if (i >= hk2Var.a1 && i < hk2Var.b1) {
            return 0;
        }
        if (i >= hk2Var.X0 && i < hk2Var.Y0) {
            return 0;
        }
        if (i == hk2Var.F0 || i == hk2Var.J0 || i == hk2Var.K0) {
            return 3;
        }
        if (i == hk2Var.G0 || i == hk2Var.V || i == hk2Var.Q0 || i == hk2Var.v0 || i == hk2Var.s0) {
            return 5;
        }
        if (i == hk2Var.e1 || i == hk2Var.S0 || i == hk2Var.U0 || i == hk2Var.x0 || i == hk2Var.B0 || i == hk2Var.N0 || i == hk2Var.P0 || i == hk2Var.m1 || i == hk2Var.r0 || i == hk2Var.u0) {
            return 1;
        }
        if (i == hk2Var.f1) {
            return 4;
        }
        if (i == hk2Var.E0) {
            return 6;
        }
        if (i == hk2Var.j0 || i == hk2Var.k0 || i == hk2Var.p0 || i == hk2Var.l0 || i == hk2Var.m0 || i == hk2Var.W || i == hk2Var.h0 || i == hk2Var.i0 || i == hk2Var.o0 || i == hk2Var.T0) {
            return 7;
        }
        if (i == hk2Var.c1 || i == hk2Var.W0 || i == hk2Var.Z0 || i == hk2Var.j1) {
            return 8;
        }
        if (i == hk2Var.R0) {
            return 9;
        }
        if (i == hk2Var.d1) {
            return 10;
        }
        if (i == hk2Var.i1) {
            return 11;
        }
        if (i == hk2Var.A0 || i == hk2Var.M0 || i == hk2Var.O0) {
            return 12;
        }
        if (hk2Var.y0(i)) {
            return 13;
        }
        if (i == hk2Var.X) {
            return 14;
        }
        if (i == hk2Var.V0) {
            return 15;
        }
        if (i == hk2Var.k1 || i == hk2Var.l1 || i == hk2Var.q0) {
            return 16;
        }
        return i == hk2Var.t0 ? 17 : 0;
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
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
        TLRPC.User b2;
        CharSequence M0;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        TLRPC.User b22;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        hk2 hk2Var = this.d;
        int i6 = pp9Var.f;
        View view = pp9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                sw6 sw6Var = (sw6) view;
                sw6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < hk2Var.H0 || i >= (i2 = hk2Var.I0)) {
                    if (i >= hk2Var.X0 && i < (i2 = hk2Var.Y0)) {
                        if (yg2.T(hk2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = hk2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (yg2.T(hk2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof TLRPC.User) {
                    j = 0;
                    long j5 = ((TLRPC.User) E).id;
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
                        long F1 = vh7.F1(channelParticipant.peer);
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
                        j2 = F1;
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
                    O0 = hk2Var.getMessagesController().b2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = hk2Var.getMessagesController().O0(Long.valueOf(-j2));
                }
                if (O0 != null) {
                    int i10 = hk2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    sw6Var.c(O0, null, (!objArr2 == true || i3 == 0) ? null : qo6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (b2 = hk2Var.getMessagesController().b2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (b2.id == j2) {
                                        M0 = qo6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = qo6.a0(null, null, 2131751231, zfe.r(b2));
                                    }
                                    sw6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = qo6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                sw6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (b22 = hk2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = qo6.a0(null, null, 2131743181, zfe.r(b22));
                            }
                            sw6Var.c(O0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && hk2Var.H.view_messages != z10) {
                                sb2.append(qo6.M0(2131743154, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && hk2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743144, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || hk2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && hk2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(qo6.M0(2131743149, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && hk2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(qo6.M0(2131743143, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && hk2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(qo6.M0(2131743150, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && hk2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(qo6.M0(2131743152, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && hk2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(qo6.M0(2131743142, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && hk2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(qo6.M0(2131743146, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743151, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && hk2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743145, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && hk2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743148, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && hk2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743157, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && hk2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743156, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && hk2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743155, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && hk2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743158, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && hk2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743147, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && hk2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(qo6.M0(2131743159, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        sw6Var.c(O0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                xod xodVar = (xod) view;
                if (i != hk2Var.B0) {
                    if (i != hk2Var.e1) {
                        if (i != hk2Var.S0) {
                            if (i != hk2Var.r0) {
                                if (i != hk2Var.u0) {
                                    if (i != hk2Var.N0) {
                                        if (i != hk2Var.P0) {
                                            if (i != hk2Var.x0) {
                                                if (i != hk2Var.U0) {
                                                    if (i == hk2Var.m1) {
                                                        xodVar.setText(qo6.M0(hk2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!hk2Var.u1) {
                                                    xodVar.setText(qo6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    xodVar.setText(qo6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                xodVar.setText(qo6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            xodVar.setText(qo6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        xodVar.setText(qo6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    xodVar.setText(qo6.a0(null, null, 2131749065, fc.R0(hk2Var.getMessagesController().r4.Z1.f()), String.valueOf(((int) (hk2Var.getMessagesController().r4.J3.i * ((hk2Var.D1 * (hk2Var.getMessagesController().r4.Z1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                xodVar.setText(qo6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int v0 = hk2.v0(hk2Var.s1);
                            if (hk2Var.r != null && v0 != 0) {
                                xodVar.setText(qo6.a0(null, null, 2131744834, v0 < 60 ? qo6.G(v0, "Seconds", new Object[0]) : v0 < 3600 ? qo6.G(v0 / 60, "Minutes", new Object[0]) : qo6.G((v0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                xodVar.setText(qo6.M0(2131744835, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = hk2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!hk2Var.s || hk2Var.h1 != 0) {
                                        xodVar.setText("");
                                        break;
                                    } else {
                                        xodVar.setText(qo6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (hk2Var.C0 == -1) {
                                xodVar.setText("");
                                break;
                            } else if (!hk2Var.s) {
                                xodVar.setText(qo6.M0(2131748284, "MegaAdminsInfo"));
                                break;
                            } else {
                                xodVar.setText(qo6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!hk2Var.s) {
                            if (!hk2Var.w) {
                                xodVar.setText(qo6.M0(2131747805, null));
                                break;
                            } else {
                                xodVar.setText(qo6.M0(2131747806, null));
                                break;
                            }
                        } else {
                            xodVar.setText(qo6.M0(2131747807, null));
                            break;
                        }
                    }
                } else {
                    xodVar.setText(qo6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                ow6 ow6Var = (ow6) view;
                ow6Var.a(ord.g6, ord.A6);
                if (i != hk2Var.C0) {
                    if (i != hk2Var.y0) {
                        if (i != hk2Var.D0) {
                            if (i == hk2Var.w0) {
                                ow6Var.a(ord.p6, ord.o6);
                                ow6Var.b(R.drawable.msg_channel, 5, qo6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            ow6Var.a(ord.p6, ord.o6);
                            if ((!hk2Var.T || hk2Var.U) && hk2Var.c1 == -1 && !hk2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            ow6Var.b(R.drawable.msg_link2, 5, qo6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        ow6Var.b(R.drawable.msg_log, 5, qo6.M0(2131751002, null), hk2Var.A0 > hk2Var.y0);
                        break;
                    }
                } else {
                    int i12 = hk2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    ow6Var.a(ord.p6, ord.o6);
                                    if (hk2Var.D0 != -1 || ((!hk2Var.T || hk2Var.U) && hk2Var.c1 == -1 && !hk2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!hk2Var.s) {
                                        ow6Var.b(R.drawable.msg_contact_add, 5, qo6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        ow6Var.b(R.drawable.msg_contact_add, 5, qo6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                ow6Var.a(ord.p6, ord.o6);
                                ow6Var.b(R.drawable.msg_admin_add, 5, qo6.M0(2131752471, "ChannelAddAdmin"), !hk2Var.T || hk2Var.U);
                                break;
                            }
                        } else {
                            ow6Var.b(R.drawable.msg_user_remove, 5, qo6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        ow6Var.a(ord.p6, ord.o6);
                        ow6Var.b(R.drawable.msg_contact_add, 5, qo6.M0(2131752470, "ChannelAddException"), hk2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                or5 or5Var = (or5) view;
                if (i != hk2Var.G0) {
                    if (i != hk2Var.V) {
                        if (i != hk2Var.Q0) {
                            if (i != hk2Var.v0) {
                                if (i == hk2Var.s0) {
                                    or5Var.setText(qo6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                or5Var.setText(qo6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            or5Var.setText(qo6.M0(2131744837, null));
                            break;
                        }
                    } else {
                        or5Var.setText(qo6.M0(hk2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (hk2Var.R != 0) {
                    or5Var.setText(qo6.M0(2131752233, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = hk2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : hk2Var.I.size();
                    if (size == 0) {
                        or5Var.setText(qo6.M0(2131752387, null));
                        break;
                    } else {
                        or5Var.setText(qo6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                fqd fqdVar = (fqd) view;
                String M02 = qo6.M0(2131752389, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = hk2Var.r;
                fqdVar.c(M02, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                kod kodVar = (kod) view;
                kodVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = kodVar.getCheckBox();
                int i13 = ord.l7;
                int i14 = ord.P6;
                int i15 = ord.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = kodVar.getTag() != null && ((Integer) kodVar.getTag()).intValue() == i;
                kodVar.setTag(Integer.valueOf(i));
                if (i == hk2Var.j0) {
                    kodVar.d(qo6.M0(hk2Var.w ? 2131751890 : 2131743165, null), (hk2Var.H.change_info || yg2.t0(hk2Var.n)) ? false : true, hk2Var.o0 != -1, z26);
                } else if (i == hk2Var.p0) {
                    kodVar.d(qo6.M0(2131751889, null), !hk2Var.H.manage_linked_peers, false, z26);
                } else if (i == hk2Var.k0) {
                    kodVar.d(qo6.M0(2131743160, "UserRestrictionsInviteUsers"), !hk2Var.H.invite_users, true, z26);
                } else if (i == hk2Var.l0) {
                    kodVar.d(qo6.M0(2131743141, null), (hk2Var.H.pin_messages || yg2.t0(hk2Var.n)) ? false : true, true, z26);
                } else if (i == hk2Var.m0) {
                    kodVar.d(qo6.M0(2131743162, null), !hk2Var.H.edit_rank, true, z26);
                } else if (i == hk2Var.W) {
                    kodVar.d(qo6.M0(2131743134, "UserRestrictionsSendText"), !hk2Var.H.send_plain, true, z26);
                } else if (i == hk2Var.T0) {
                    kodVar.d(qo6.M0(2131749051, null), hk2Var.u1, false, z26);
                    kodVar.getCheckBox().setDrawIconType(0);
                    kodVar.getCheckBox().d(ord.G6, ord.H6, i15, i15);
                } else if (i == hk2Var.X) {
                    int w0 = hk2.w0(hk2Var.H);
                    kodVar.d(qo6.M0(2131743139, "UserRestrictionsSendMedia"), w0 > 0, true, z26);
                    Locale locale = Locale.US;
                    kodVar.a(new z15(this, kodVar, r13, b), xr1.o(w0, "/10"), !hk2Var.o1);
                } else if (i == hk2Var.h0) {
                    kodVar.d(qo6.M0(2131743135, "UserRestrictionsSendStickers"), !hk2Var.H.send_stickers, true, z26);
                } else if (i == hk2Var.i0) {
                    kodVar.d(qo6.M0(2131743161, "UserRestrictionsEmbedLinks"), !hk2Var.H.embed_links, true, z26);
                } else if (i == hk2Var.g0) {
                    kodVar.d(qo6.M0(2131743137, "UserRestrictionsSendPollsShort"), !hk2Var.H.send_polls, true, false);
                } else if (i == hk2Var.o0) {
                    kodVar.d(qo6.M0(2131751623, "CreateTopicsPermission"), !hk2Var.H.manage_topics, false, z26);
                }
                if (i == hk2Var.l0 || i == hk2Var.j0) {
                    i5 = ((e) hk2Var).currentAccount;
                    if (yg2.Z(i5, hk2Var.Q)) {
                        kodVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!yg2.w(2, hk2Var.n)) {
                    kodVar.setIcon(0);
                    break;
                } else if ((i == hk2Var.k0 && !yg2.y(3, hk2Var.n)) || ((i == hk2Var.l0 && !yg2.y(0, hk2Var.n)) || ((i == hk2Var.j0 && !yg2.y(1, hk2Var.n)) || ((i == hk2Var.o0 && !yg2.y(15, hk2Var.n)) || (yg2.t0(hk2Var.n) && (i == hk2Var.l0 || i == hk2Var.j0)))))) {
                    kodVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    kodVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                mh5 mh5Var = (mh5) view;
                if (i != hk2Var.c1) {
                    if (i != hk2Var.Z0) {
                        if (i != hk2Var.W0) {
                            if (i == hk2Var.j1) {
                                mh5Var.setText("");
                                break;
                            }
                        } else if (yg2.T(hk2Var.n) && !hk2Var.n.megagroup) {
                            mh5Var.setText(qo6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            mh5Var.setText(qo6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        mh5Var.setText(qo6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (yg2.T(hk2Var.n) && !hk2Var.n.megagroup) {
                    mh5Var.setText(qo6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    mh5Var.setText(qo6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                it4 it4Var = (it4) view;
                if (hk2Var.R != 0) {
                    it4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = hk2Var.r;
                    it4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                hod hodVar = (hod) view;
                if (i != hk2Var.A0) {
                    if (i != hk2Var.M0) {
                        if (i == hk2Var.O0) {
                            hodVar.getCheckBox().setIcon(0);
                            String M03 = qo6.M0(2131752310, null);
                            TLRPC.Chat chat = hk2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            hodVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = hodVar.getCheckBox();
                        if (yg2.y(2, hk2Var.n) && ((chatFull = hk2Var.r) == null || chatFull.participants_hidden || hk2Var.u0() >= hk2Var.getMessagesController().r4.I1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = qo6.M0(2131752336, null);
                        TLRPC.ChatFull chatFull6 = hk2Var.r;
                        hodVar.l(M04, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = hodVar.getCheckBox();
                    if (yg2.y(13, hk2Var.n) && ((chatFull2 = hk2Var.r) == null || chatFull2.antispam || hk2Var.u0() >= hk2Var.getMessagesController().r4.H1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = qo6.M0(2131752404, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = hk2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r13 = true;
                    }
                    hodVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                al2 al2Var = (al2) view;
                boolean z27 = al2Var.getTag() != null && ((Integer) al2Var.getTag()).intValue() == i;
                al2Var.setTag(Integer.valueOf(i));
                if (i != hk2Var.Y) {
                    if (i != hk2Var.Z) {
                        if (i != hk2Var.a0) {
                            if (i != hk2Var.b0) {
                                if (i != hk2Var.c0) {
                                    if (i != hk2Var.d0) {
                                        if (i != hk2Var.e0) {
                                            if (i != hk2Var.f0) {
                                                if (i != hk2Var.n0) {
                                                    if (i != hk2Var.g0) {
                                                        al2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        al2Var.e(qo6.M0(2131745158, "SendMediaPolls"), "", !hk2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    al2Var.e(qo6.M0(2131743136, null), "", !hk2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = qo6.M0(2131745166, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = hk2Var.H;
                                                al2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            al2Var.e(qo6.M0(2131745162, "SendMediaPermissionRound"), "", !hk2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        al2Var.e(qo6.M0(2131745159, "SendMediaPermissionVoice"), "", !hk2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    al2Var.e(qo6.M0(2131745165, "SendMediaPermissionFiles"), "", !hk2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                al2Var.e(qo6.M0(2131745164, "SendMediaPermissionMusic"), "", !hk2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            al2Var.e(qo6.M0(2131745161, "SendMediaPermissionStickersGifs"), "", !hk2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        al2Var.e(qo6.M0(2131745160, "SendMediaPermissionVideos"), "", !hk2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    al2Var.e(qo6.M0(2131745163, "SendMediaPermissionPhotos"), "", !hk2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                lod lodVar = (lod) view;
                if (i != hk2Var.k1) {
                    if (i != hk2Var.l1) {
                        if (i == hk2Var.q0) {
                            lodVar.f(qo6.M0(2131749068, null), hk2Var.B1, false);
                            break;
                        }
                    } else {
                        lodVar.f(qo6.M0(2131752218, null), hk2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = qo6.M0(2131752220, null);
                    boolean z28 = hk2Var.y1;
                    lodVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                g6b g6bVar = (g6b) view;
                if (i == hk2Var.t0) {
                    int[] a = g6b.a(new int[]{1, 10, 50, 100, e38.d3, e38.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) hk2Var.getMessagesController().r4.Y1.f());
                    int k = (int) Utilities.k(hk2Var.D1, hk2Var.getMessagesController().r4.Y1.f(), 1L);
                    uz1 uz1Var = new uz1((byte) 13);
                    f6b f6bVar = new f6b();
                    f6bVar.c = a;
                    f6bVar.d = (byte) 20;
                    f6bVar.e = uz1Var;
                    g6bVar.d(k, f6bVar, new yi2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        hk2 hk2Var = this.d;
        switch (i) {
            case 0:
                int i2 = hk2Var.R;
                sw6 sw6Var = new sw6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, hk2Var.h1 == 0);
                sw6Var.setDelegate(new ck2(this, false ? 1 : 0));
                view2 = sw6Var;
                view = view2;
                break;
            case 1:
                view = new xod(context);
                break;
            case 2:
                view = new ow6(context, null);
                break;
            case 3:
                view = new iva(context, (de9) null);
                break;
            case 4:
                xod xodVar = new xod(context);
                if (!hk2Var.s) {
                    if (!hk2Var.w) {
                        xodVar.setText(qo6.M0(2131747805, null));
                        view = xodVar;
                        break;
                    } else {
                        xodVar.setText(qo6.M0(2131747806, null));
                        view = xodVar;
                        break;
                    }
                } else {
                    xodVar.setText(qo6.M0(2131747807, null));
                    view = xodVar;
                    break;
                }
            case 5:
                or5 or5Var = new or5(this.c, ord.F6, 21, 11, false, null);
                or5Var.setHeight(43);
                view2 = or5Var;
                view = view2;
                break;
            case 6:
                view = new fqd(context);
                break;
            case 7:
            case 14:
                view = new kod(context);
                break;
            case 8:
                krdVar = ((e) hk2Var).resourceProvider;
                View mh5Var = new mh5(26, krdVar, context);
                mh5Var.setBackground(null);
                view = mh5Var;
                break;
            case 9:
            default:
                e6b e6bVar = new e6b(context, null);
                e6bVar.b(hk2Var.s1, null, qo6.M0(2131744832, "SlowmodeOff"), qo6.a0(null, null, 2131744831, 5), qo6.a0(null, null, 2131744831, 10), qo6.a0(null, null, 2131744831, 30), qo6.a0(null, null, 2131744833, 1), qo6.a0(null, null, 2131744833, 5), qo6.a0(null, null, 2131744833, 15), qo6.a0(null, null, 2131744836, 1));
                e6bVar.setCallback(new ck2(this, b));
                view = e6bVar;
                break;
            case 10:
                view = new vn6(context, an.M(40.0f), an.M(120.0f));
                break;
            case 11:
                it4 it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(6);
                it4Var.x = false;
                it4Var.setUseHeaderOffset(false);
                it4Var.setPaddingLeft(an.M(5.0f));
                bp9 bp9Var = new bp9(-1, -1);
                int M = an.M(12.0f);
                ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(30.0f);
                it4Var.setLayoutParams(bp9Var);
                view = it4Var;
                break;
            case 12:
                hod hodVar = new hod(23, hk2Var.getResourceProvider(), this.c, false, true);
                hodVar.x = (byte) 50;
                view = hodVar;
                break;
            case 13:
                al2 al2Var = new al2(4, 21, hk2Var.getResourceProvider(), this.c, false);
                al2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                al2Var.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                al2Var.setEnabled(true);
                view = al2Var;
                break;
            case 15:
                e6b e6bVar2 = new e6b(context, null);
                Drawable[] drawableArr = {hk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), hk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), hk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), hk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), hk2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = hk2Var.v1;
                e6bVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                e6bVar2.setCallback(new ck2(this, r5));
                view2 = e6bVar2;
                view = view2;
                break;
            case 16:
                view = new lod(context, hk2Var.getResourceProvider());
                break;
            case 17:
                view = new g6b(context, hk2Var.getResourceProvider());
                break;
        }
        return new yn9(view);
    }
}
