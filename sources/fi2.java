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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fi2 extends ai9 {
    public final Context c;
    public final /* synthetic */ ji2 d;

    public fi2(ji2 ji2Var, Context context) {
        this.d = ji2Var;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.L0) goto L33;
     */
    @Override // ai9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 16) {
            ji2 ji2Var = this.d;
            if (i == 7 || i == 14) {
                return bf2.w(2, ji2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((xq6) cj9Var.a).getCurrentObject();
                if (ji2Var.O != 1 && (currentObject instanceof TLRPC.User) && ((TLRPC.User) currentObject).self) {
                    return false;
                }
            } else {
                int b = cj9Var.b();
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

    @Override // gi9
    public final int b() {
        return this.d.d1;
    }

    @Override // gi9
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        TLRPC.User Z1;
        CharSequence M02;
        boolean z6;
        CharSequence charSequence2;
        CharSequence charSequence3;
        TLRPC.User Z12;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        ji2 ji2Var = this.d;
        int i6 = cj9Var.f;
        View view = cj9Var.a;
        CharSequence charSequence4 = "";
        int i7 = R.drawable.permission_locked;
        r13 = true;
        r13 = true;
        boolean z7 = true;
        switch (i6) {
            case 0:
                xq6 xq6Var = (xq6) view;
                xq6Var.setTag(Integer.valueOf(i));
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
                    long F1 = fc7.F1(channelParticipant.peer);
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
                    j3 = F1;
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
                    M0 = ji2Var.getMessagesController().Z1(Long.valueOf(j3));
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
                                    xq6Var.c(M0, null, (!objArr2 == true || i3 == 0) ? null : wi6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z4 || (Z1 = ji2Var.getMessagesController().Z1(Long.valueOf(j4))) == null) {
                                        z5 = false;
                                        charSequence = null;
                                    } else if (Z1.id == j3) {
                                        M02 = wi6.M0(2131752487, null);
                                    } else {
                                        z5 = false;
                                        charSequence = wi6.a0(null, null, 2131751264, moc.r(Z1));
                                    }
                                    xq6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                                    break;
                                } else {
                                    M02 = wi6.M0(2131752388, null);
                                }
                                charSequence = M02;
                                z5 = false;
                                xq6Var.c(M0, null, charSequence, i == i4 + (-1) ? true : z5);
                            }
                        } else {
                            if (!z3 || (Z12 = ji2Var.getMessagesController().Z1(Long.valueOf(j2))) == null) {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = null;
                            } else {
                                z6 = true;
                                charSequence2 = null;
                                charSequence3 = wi6.a0(null, null, 2131743209, moc.r(Z12));
                            }
                            xq6Var.c(M0, charSequence2, charSequence3, i != i4 + (-1) ? z6 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights != null) {
                            StringBuilder sb = new StringBuilder();
                            boolean z11 = tL_chatBannedRights.view_messages;
                            if (z11 && ji2Var.E.view_messages != z11) {
                                sb.append(wi6.M0(2131743182, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && ji2Var.E.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743172, "UserRestrictionsNoSendText"));
                            }
                            boolean z12 = tL_chatBannedRights.send_media;
                            if (!z12 || ji2Var.E.send_media == z12) {
                                boolean z13 = tL_chatBannedRights.send_photos;
                                if (z13 && ji2Var.E.send_photos != z13) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(wi6.M0(2131743177, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_videos;
                                if (z14 && ji2Var.E.send_videos != z14) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(wi6.M0(2131743171, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z15 = tL_chatBannedRights.send_audios;
                                if (z15 && ji2Var.E.send_audios != z15) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(wi6.M0(2131743178, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z16 = tL_chatBannedRights.send_docs;
                                if (z16 && ji2Var.E.send_docs != z16) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(wi6.M0(2131743180, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z17 = tL_chatBannedRights.send_voices;
                                if (z17 && ji2Var.E.send_voices != z17) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(wi6.M0(2131743170, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z18 = tL_chatBannedRights.send_roundvideos;
                                if (z18 && ji2Var.E.send_roundvideos != z18) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(wi6.M0(2131743174, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743179, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z19 = tL_chatBannedRights.send_stickers;
                            if (z19 && ji2Var.E.send_stickers != z19) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743173, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z20 = tL_chatBannedRights.send_polls;
                            if (z20 && ji2Var.E.send_polls != z20) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743176, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z21 = tL_chatBannedRights.embed_links;
                            if (z21 && !tL_chatBannedRights.send_plain && ji2Var.E.embed_links != z21) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743185, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z22 = tL_chatBannedRights.invite_users;
                            if (z22 && ji2Var.E.invite_users != z22) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743184, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z23 = tL_chatBannedRights.pin_messages;
                            if (z23 && ji2Var.E.pin_messages != z23) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743183, null));
                            }
                            boolean z24 = tL_chatBannedRights.edit_rank;
                            if (z24 && ji2Var.E.edit_rank != z24) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743186, null));
                            }
                            boolean z25 = tL_chatBannedRights.send_reactions;
                            if (z25 && ji2Var.E.send_reactions != z25) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743175, null));
                            }
                            boolean z26 = tL_chatBannedRights.change_info;
                            if (z26 && ji2Var.E.change_info != z26) {
                                if (sb.length() != 0) {
                                    sb.append(", ");
                                }
                                sb.append(wi6.M0(2131743187, null));
                            }
                            if (sb.length() != 0) {
                                sb.replace(0, 1, sb.substring(0, 1).toUpperCase());
                                sb.append('.');
                            }
                            charSequence4 = sb.toString();
                        }
                        xq6Var.c(M0, null, charSequence4, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                wxb wxbVar = (wxb) view;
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
                                                        wxbVar.setText(wi6.M0(ji2Var.v1 ? 2131752249 : 2131752253, null));
                                                        break;
                                                    }
                                                } else if (!ji2Var.r1) {
                                                    wxbVar.setText(wi6.M0(2131749080, null));
                                                    break;
                                                } else {
                                                    wxbVar.setText(wi6.M0(2131749079, null));
                                                    break;
                                                }
                                            } else {
                                                wxbVar.setText(wi6.M0(2131752857, null));
                                                break;
                                            }
                                        } else {
                                            wxbVar.setText(wi6.M0(2131752341, null));
                                            break;
                                        }
                                    } else {
                                        wxbVar.setText(wi6.M0(2131752367, null));
                                        break;
                                    }
                                } else {
                                    wxbVar.setText(wi6.a0(null, null, 2131749095, fc.K0(ji2Var.getMessagesController().n4.X1.f()), String.valueOf(((int) (ji2Var.getMessagesController().n4.H3.i * ((ji2Var.A1 * (ji2Var.getMessagesController().n4.X1.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                wxbVar.setText(wi6.M0(2131749097, null));
                                break;
                            }
                        } else {
                            int n0 = ji2.n0(ji2Var.p1);
                            if (ji2Var.r != null && n0 != 0) {
                                wxbVar.setText(wi6.a0(null, null, 2131744862, n0 < 60 ? wi6.G(n0, "Seconds", new Object[0]) : n0 < 3600 ? wi6.G(n0 / 60, "Minutes", new Object[0]) : wi6.G((n0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                wxbVar.setText(wi6.M0(2131744863, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = ji2Var.O;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!ji2Var.s || ji2Var.e1 != 0) {
                                        wxbVar.setText("");
                                        break;
                                    } else {
                                        wxbVar.setText(wi6.M0(2131752339, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (ji2Var.z0 == -1) {
                                wxbVar.setText("");
                                break;
                            } else if (!ji2Var.s) {
                                wxbVar.setText(wi6.M0(2131748314, "MegaAdminsInfo"));
                                break;
                            } else {
                                wxbVar.setText(wi6.M0(2131752484, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!ji2Var.s) {
                            if (!ji2Var.w) {
                                wxbVar.setText(wi6.M0(2131747833, null));
                                break;
                            } else {
                                wxbVar.setText(wi6.M0(2131747834, null));
                                break;
                            }
                        } else {
                            wxbVar.setText(wi6.M0(2131747835, null));
                            break;
                        }
                    }
                } else {
                    wxbVar.setText(wi6.M0(2131752431, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                uq6 uq6Var = (uq6) view;
                uq6Var.a(p0c.g6, p0c.A6);
                if (i != ji2Var.z0) {
                    if (i != ji2Var.v0) {
                        if (i != ji2Var.A0) {
                            if (i == ji2Var.t0) {
                                uq6Var.a(p0c.p6, p0c.o6);
                                uq6Var.b(R.drawable.msg_channel, 5, wi6.M0(2131752858, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            uq6Var.a(p0c.p6, p0c.o6);
                            if ((!ji2Var.Q || ji2Var.R) && ji2Var.Z0 == -1 && !ji2Var.F.isEmpty()) {
                                r12 = true;
                            }
                            uq6Var.b(R.drawable.msg_link2, 5, wi6.M0(2131752365, "ChannelInviteViaLink"), r12);
                            break;
                        }
                    } else {
                        uq6Var.b(R.drawable.msg_log, 5, wi6.M0(2131751035, null), ji2Var.x0 > ji2Var.v0);
                        break;
                    }
                } else {
                    int i12 = ji2Var.O;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    uq6Var.a(p0c.p6, p0c.o6);
                                    if (ji2Var.A0 != -1 || ((!ji2Var.Q || ji2Var.R) && ji2Var.Z0 == -1 && !ji2Var.F.isEmpty())) {
                                        r12 = true;
                                    }
                                    if (!ji2Var.s) {
                                        uq6Var.b(R.drawable.msg_contact_add, 5, wi6.M0(2131754394, null), r12);
                                        break;
                                    } else {
                                        uq6Var.b(R.drawable.msg_contact_add, 5, wi6.M0(2131754376, null), r12);
                                        break;
                                    }
                                }
                            } else {
                                uq6Var.a(p0c.p6, p0c.o6);
                                uq6Var.b(R.drawable.msg_admin_add, 5, wi6.M0(2131752503, "ChannelAddAdmin"), !ji2Var.Q || ji2Var.R);
                                break;
                            }
                        } else {
                            uq6Var.b(R.drawable.msg_user_remove, 5, wi6.M0(2131752420, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        uq6Var.a(p0c.p6, p0c.o6);
                        uq6Var.b(R.drawable.msg_contact_add, 5, wi6.M0(2131752502, "ChannelAddException"), ji2Var.E0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                jm5 jm5Var = (jm5) view;
                if (i != ji2Var.D0) {
                    if (i != ji2Var.S) {
                        if (i != ji2Var.N0) {
                            if (i != ji2Var.s0) {
                                if (i == ji2Var.p0) {
                                    jm5Var.setText(wi6.M0(2131749096, null));
                                    break;
                                }
                            } else {
                                jm5Var.setText(wi6.M0(2131752859, null));
                                break;
                            }
                        } else {
                            jm5Var.setText(wi6.M0(2131744865, null));
                            break;
                        }
                    } else {
                        jm5Var.setText(wi6.M0(ji2Var.w ? 2131751841 : 2131752293, null));
                        break;
                    }
                } else if (ji2Var.O != 0) {
                    jm5Var.setText(wi6.M0(2131752265, null));
                    break;
                } else {
                    TLRPC.ChatFull chatFull3 = ji2Var.r;
                    int size = chatFull3 != null ? chatFull3.kicked_count : ji2Var.F.size();
                    if (size == 0) {
                        jm5Var.setText(wi6.M0(2131752419, null));
                        break;
                    } else {
                        jm5Var.setText(wi6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                fzb fzbVar = (fzb) view;
                String M03 = wi6.M0(2131752421, "ChannelBlacklist");
                TLRPC.ChatFull chatFull4 = ji2Var.r;
                fzbVar.c(M03, String.format("%d", Integer.valueOf(chatFull4 != null ? chatFull4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                jxb jxbVar = (jxb) view;
                jxbVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = jxbVar.getCheckBox();
                int i13 = p0c.l7;
                int i14 = p0c.P6;
                int i15 = p0c.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z27 = jxbVar.getTag() != null && ((Integer) jxbVar.getTag()).intValue() == i;
                jxbVar.setTag(Integer.valueOf(i));
                if (i == ji2Var.g0) {
                    jxbVar.d(wi6.M0(ji2Var.w ? 2131751923 : 2131743193, null), (ji2Var.E.change_info || bf2.t0(ji2Var.n)) ? false : true, ji2Var.l0 != -1, z27);
                } else if (i == ji2Var.m0) {
                    jxbVar.d(wi6.M0(2131751922, null), !ji2Var.E.manage_linked_peers, false, z27);
                } else if (i == ji2Var.h0) {
                    jxbVar.d(wi6.M0(2131743188, "UserRestrictionsInviteUsers"), !ji2Var.E.invite_users, true, z27);
                } else if (i == ji2Var.i0) {
                    jxbVar.d(wi6.M0(2131743169, null), (ji2Var.E.pin_messages || bf2.t0(ji2Var.n)) ? false : true, true, z27);
                } else if (i == ji2Var.j0) {
                    jxbVar.d(wi6.M0(2131743190, null), !ji2Var.E.edit_rank, true, z27);
                } else if (i == ji2Var.T) {
                    jxbVar.d(wi6.M0(2131743162, "UserRestrictionsSendText"), !ji2Var.E.send_plain, true, z27);
                } else if (i == ji2Var.Q0) {
                    jxbVar.d(wi6.M0(2131749081, null), ji2Var.r1, false, z27);
                    jxbVar.getCheckBox().setDrawIconType(0);
                    jxbVar.getCheckBox().d(p0c.G6, p0c.H6, i15, i15);
                } else if (i == ji2Var.U) {
                    int p0 = ji2.p0(ji2Var.E);
                    jxbVar.d(wi6.M0(2131743167, "UserRestrictionsSendMedia"), p0 > 0, true, z27);
                    Locale locale = Locale.US;
                    jxbVar.a(new dx4(this, jxbVar, false, (byte) 5), xr1.q(p0, "/10"), !ji2Var.l1);
                } else if (i == ji2Var.e0) {
                    jxbVar.d(wi6.M0(2131743163, "UserRestrictionsSendStickers"), !ji2Var.E.send_stickers, true, z27);
                } else if (i == ji2Var.f0) {
                    jxbVar.d(wi6.M0(2131743189, "UserRestrictionsEmbedLinks"), !ji2Var.E.embed_links, true, z27);
                } else if (i == ji2Var.d0) {
                    jxbVar.d(wi6.M0(2131743165, "UserRestrictionsSendPollsShort"), !ji2Var.E.send_polls, true, false);
                } else if (i == ji2Var.l0) {
                    jxbVar.d(wi6.M0(2131751656, "CreateTopicsPermission"), !ji2Var.E.manage_topics, false, z27);
                }
                if (i == ji2Var.i0 || i == ji2Var.g0) {
                    i5 = ((e) ji2Var).currentAccount;
                    if (bf2.Z(i5, ji2Var.N)) {
                        jxbVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!bf2.w(2, ji2Var.n)) {
                    jxbVar.setIcon(0);
                    break;
                } else if ((i == ji2Var.h0 && !bf2.y(3, ji2Var.n)) || ((i == ji2Var.i0 && !bf2.y(0, ji2Var.n)) || ((i == ji2Var.g0 && !bf2.y(1, ji2Var.n)) || ((i == ji2Var.l0 && !bf2.y(15, ji2Var.n)) || (bf2.t0(ji2Var.n) && (i == ji2Var.i0 || i == ji2Var.g0)))))) {
                    jxbVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    jxbVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                ec5 ec5Var = (ec5) view;
                if (i != ji2Var.Z0) {
                    if (i != ji2Var.W0) {
                        if (i != ji2Var.T0) {
                            if (i == ji2Var.g1) {
                                ec5Var.setText("");
                                break;
                            }
                        } else if (bf2.T(ji2Var.n) && !ji2Var.n.megagroup) {
                            ec5Var.setText(wi6.M0(2131752389, "ChannelContacts"));
                            break;
                        } else {
                            ec5Var.setText(wi6.M0(2131749128, "GroupContacts"));
                            break;
                        }
                    } else {
                        ec5Var.setText(wi6.M0(2131752416, "ChannelBots"));
                        break;
                    }
                } else if (bf2.T(ji2Var.n) && !ji2Var.n.megagroup) {
                    ec5Var.setText(wi6.M0(2131752295, "ChannelOtherSubscribers"));
                    break;
                } else {
                    ec5Var.setText(wi6.M0(2131752297, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                po4 po4Var = (po4) view;
                if (ji2Var.O != 0) {
                    po4Var.setItemsCount(1);
                    break;
                } else {
                    TLRPC.ChatFull chatFull5 = ji2Var.r;
                    po4Var.setItemsCount(chatFull5 != null ? chatFull5.kicked_count : 1);
                    break;
                }
            case 12:
                gxb gxbVar = (gxb) view;
                if (i != ji2Var.x0) {
                    if (i != ji2Var.J0) {
                        if (i == ji2Var.L0) {
                            gxbVar.getCheckBox().setIcon(0);
                            String M04 = wi6.M0(2131752342, null);
                            TLRPC.Chat chat = ji2Var.n;
                            if (chat != null && (tL_chatBannedRights2 = chat.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z7 = false;
                            }
                            gxbVar.l(M04, z7, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = gxbVar.getCheckBox();
                        if (bf2.y(2, ji2Var.n) && ((chatFull = ji2Var.r) == null || chatFull.participants_hidden || ji2Var.m0() >= ji2Var.getMessagesController().n4.G1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M05 = wi6.M0(2131752368, null);
                        TLRPC.ChatFull chatFull6 = ji2Var.r;
                        gxbVar.l(M05, chatFull6 != null && chatFull6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = gxbVar.getCheckBox();
                    if (bf2.y(13, ji2Var.n) && ((chatFull2 = ji2Var.r) == null || chatFull2.antispam || ji2Var.m0() >= ji2Var.getMessagesController().n4.F1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M06 = wi6.M0(2131752436, "ChannelAntiSpam");
                    TLRPC.ChatFull chatFull7 = ji2Var.r;
                    if (chatFull7 != null && chatFull7.antispam) {
                        r12 = true;
                    }
                    gxbVar.n(R.drawable.msg_policy, M06, r12);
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
                                                        dj2Var.e(wi6.M0(2131745186, "SendMediaPolls"), "", !ji2Var.E.send_polls, true, z28);
                                                        break;
                                                    }
                                                } else {
                                                    dj2Var.e(wi6.M0(2131743164, null), "", !ji2Var.E.send_reactions, false, z28);
                                                    break;
                                                }
                                            } else {
                                                String M07 = wi6.M0(2131745194, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = ji2Var.E;
                                                dj2Var.e(M07, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z28);
                                                break;
                                            }
                                        } else {
                                            dj2Var.e(wi6.M0(2131745190, "SendMediaPermissionRound"), "", !ji2Var.E.send_roundvideos, true, z28);
                                            break;
                                        }
                                    } else {
                                        dj2Var.e(wi6.M0(2131745187, "SendMediaPermissionVoice"), "", !ji2Var.E.send_voices, true, z28);
                                        break;
                                    }
                                } else {
                                    dj2Var.e(wi6.M0(2131745193, "SendMediaPermissionFiles"), "", !ji2Var.E.send_docs, true, z28);
                                    break;
                                }
                            } else {
                                dj2Var.e(wi6.M0(2131745192, "SendMediaPermissionMusic"), "", !ji2Var.E.send_audios, true, z28);
                                break;
                            }
                        } else {
                            dj2Var.e(wi6.M0(2131745189, "SendMediaPermissionStickersGifs"), "", !ji2Var.E.send_stickers, true, z28);
                            break;
                        }
                    } else {
                        dj2Var.e(wi6.M0(2131745188, "SendMediaPermissionVideos"), "", !ji2Var.E.send_videos, true, z28);
                        break;
                    }
                } else {
                    dj2Var.e(wi6.M0(2131745191, "SendMediaPermissionPhotos"), "", !ji2Var.E.send_photos, true, z28);
                    break;
                }
                break;
            case 16:
                kxb kxbVar = (kxb) view;
                if (i != ji2Var.h1) {
                    if (i != ji2Var.i1) {
                        if (i == ji2Var.n0) {
                            kxbVar.f(wi6.M0(2131749098, null), ji2Var.y1, false);
                            break;
                        }
                    } else {
                        kxbVar.f(wi6.M0(2131752250, null), ji2Var.w1, false);
                        break;
                    }
                } else {
                    String M08 = wi6.M0(2131752252, null);
                    boolean z29 = ji2Var.v1;
                    kxbVar.f(M08, z29, z29);
                    break;
                }
                break;
            case 17:
                tya tyaVar = (tya) view;
                if (i == ji2Var.q0) {
                    int[] a = tya.a(new int[]{1, 10, 50, 100, xw7.d3, xw7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ji2Var.getMessagesController().n4.W1.f());
                    int k = (int) Utilities.k(ji2Var.A1, ji2Var.getMessagesController().n4.W1.f(), 1L);
                    i32 i32Var = new i32((byte) 10);
                    sya syaVar = new sya();
                    syaVar.c = a;
                    syaVar.d = (byte) 20;
                    syaVar.e = i32Var;
                    tyaVar.d(k, syaVar, new ah2(this, (byte) 24));
                    break;
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        ji2 ji2Var = this.d;
        switch (i) {
            case 0:
                int i2 = ji2Var.O;
                xq6 xq6Var = new xq6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, ji2Var.e1 == 0);
                xq6Var.setDelegate(new ei2(this, false ? 1 : 0));
                view2 = xq6Var;
                view = view2;
                break;
            case 1:
                view = new wxb(context);
                break;
            case 2:
                view = new uq6(context, null);
                break;
            case 3:
                view = new aoa(context, (nu9) null);
                break;
            case 4:
                wxb wxbVar = new wxb(context);
                if (!ji2Var.s) {
                    if (!ji2Var.w) {
                        wxbVar.setText(wi6.M0(2131747833, null));
                        view = wxbVar;
                        break;
                    } else {
                        wxbVar.setText(wi6.M0(2131747834, null));
                        view = wxbVar;
                        break;
                    }
                } else {
                    wxbVar.setText(wi6.M0(2131747835, null));
                    view = wxbVar;
                    break;
                }
            case 5:
                jm5 jm5Var = new jm5(this.c, p0c.F6, 21, 11, false, null);
                jm5Var.setHeight(43);
                view2 = jm5Var;
                view = view2;
                break;
            case 6:
                view = new fzb(context);
                break;
            case 7:
            case 14:
                view = new jxb(context);
                break;
            case 8:
                k0cVar = ((e) ji2Var).resourceProvider;
                View ec5Var = new ec5(26, k0cVar, context);
                ec5Var.setBackground(null);
                view = ec5Var;
                break;
            case 9:
            default:
                rya ryaVar = new rya(context, null);
                ryaVar.b(ji2Var.p1, null, wi6.M0(2131744860, "SlowmodeOff"), wi6.a0(null, null, 2131744859, 5), wi6.a0(null, null, 2131744859, 10), wi6.a0(null, null, 2131744859, 30), wi6.a0(null, null, 2131744861, 1), wi6.a0(null, null, 2131744861, 5), wi6.a0(null, null, 2131744861, 15), wi6.a0(null, null, 2131744864, 1));
                ryaVar.setCallback(new ei2(this, b));
                view = ryaVar;
                break;
            case 10:
                view = new bi6(context, bm.M(40.0f), bm.M(120.0f));
                break;
            case 11:
                po4 po4Var = new po4(context, null);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(6);
                po4Var.x = false;
                po4Var.setUseHeaderOffset(false);
                po4Var.setPaddingLeft(bm.M(5.0f));
                oi9 oi9Var = new oi9(-1, -1);
                int M = bm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) oi9Var).topMargin = bm.M(30.0f);
                po4Var.setLayoutParams(oi9Var);
                view = po4Var;
                break;
            case 12:
                gxb gxbVar = new gxb(23, ji2Var.getResourceProvider(), this.c, false, true);
                gxbVar.x = (byte) 50;
                view = gxbVar;
                break;
            case 13:
                dj2 dj2Var = new dj2(4, 21, ji2Var.getResourceProvider(), this.c, false);
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                dj2Var.setEnabled(true);
                view = dj2Var;
                break;
            case 15:
                rya ryaVar2 = new rya(context, null);
                Drawable[] drawableArr = {ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ji2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = ji2Var.s1;
                ryaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                ryaVar2.setCallback(new ei2(this, r5));
                view2 = ryaVar2;
                view = view2;
                break;
            case 16:
                view = new kxb(context, ji2Var.getResourceProvider());
                break;
            case 17:
                view = new tya(context, ji2Var.getResourceProvider());
                break;
        }
        return new lh9(view);
    }
}
