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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eg2 extends qb9 {
    public final Context c;
    public final /* synthetic */ ig2 d;

    public eg2(ig2 ig2Var, Context context) {
        this.d = ig2Var;
        this.c = context;
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r6 != r5.O0) goto L33;
     */
    @Override // qb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 16) {
            ig2 ig2Var = this.d;
            if (i == 7 || i == 14) {
                return gd2.w(2, ig2Var.n);
            }
            if (i == 0) {
                Object currentObject = ((nn6) rc9Var.a).getCurrentObject();
                if (ig2Var.R != 1 && (currentObject instanceof s8d) && ((s8d) currentObject).self) {
                    return false;
                }
            } else {
                int b = rc9Var.b();
                if (i != 0 && i != 2 && i != 6) {
                    if (i == 12) {
                        if (b == ig2Var.A0) {
                            return gd2.y(13, ig2Var.n);
                        }
                        if (b == ig2Var.M0) {
                            return gd2.y(2, ig2Var.n);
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
        ig2 ig2Var = this.d;
        int i2 = ig2Var.H0;
        if (i >= i2 && i < ig2Var.I0) {
            return (TLObject) ig2Var.I.get(i - i2);
        }
        int i3 = ig2Var.X0;
        if (i >= i3 && i < ig2Var.Y0) {
            return (TLObject) ig2Var.K.get(i - i3);
        }
        int i4 = ig2Var.a1;
        if (i < i4 || i >= ig2Var.b1) {
            return null;
        }
        return (TLObject) ig2Var.J.get(i - i4);
    }

    @Override // vb9
    public final int b() {
        return this.d.g1;
    }

    @Override // vb9
    public final int d(int i) {
        ig2 ig2Var = this.d;
        if (i == ig2Var.C0 || i == ig2Var.D0 || i == ig2Var.y0 || i == ig2Var.w0) {
            return 2;
        }
        if (i >= ig2Var.H0 && i < ig2Var.I0) {
            return 0;
        }
        if (i >= ig2Var.a1 && i < ig2Var.b1) {
            return 0;
        }
        if (i >= ig2Var.X0 && i < ig2Var.Y0) {
            return 0;
        }
        if (i == ig2Var.F0 || i == ig2Var.J0 || i == ig2Var.K0) {
            return 3;
        }
        if (i == ig2Var.G0 || i == ig2Var.V || i == ig2Var.Q0 || i == ig2Var.v0 || i == ig2Var.s0) {
            return 5;
        }
        if (i == ig2Var.e1 || i == ig2Var.S0 || i == ig2Var.U0 || i == ig2Var.x0 || i == ig2Var.B0 || i == ig2Var.N0 || i == ig2Var.P0 || i == ig2Var.m1 || i == ig2Var.r0 || i == ig2Var.u0) {
            return 1;
        }
        if (i == ig2Var.f1) {
            return 4;
        }
        if (i == ig2Var.E0) {
            return 6;
        }
        if (i == ig2Var.j0 || i == ig2Var.k0 || i == ig2Var.p0 || i == ig2Var.l0 || i == ig2Var.m0 || i == ig2Var.W || i == ig2Var.h0 || i == ig2Var.i0 || i == ig2Var.o0 || i == ig2Var.T0) {
            return 7;
        }
        if (i == ig2Var.c1 || i == ig2Var.W0 || i == ig2Var.Z0 || i == ig2Var.j1) {
            return 8;
        }
        if (i == ig2Var.R0) {
            return 9;
        }
        if (i == ig2Var.d1) {
            return 10;
        }
        if (i == ig2Var.i1) {
            return 11;
        }
        if (i == ig2Var.A0 || i == ig2Var.M0 || i == ig2Var.O0) {
            return 12;
        }
        if (ig2Var.x0(i)) {
            return 13;
        }
        if (i == ig2Var.X) {
            return 14;
        }
        if (i == ig2Var.V0) {
            return 15;
        }
        if (i == ig2Var.k1 || i == ig2Var.l1 || i == ig2Var.q0) {
            return 16;
        }
        return i == ig2Var.t0 ? 17 : 0;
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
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
        s8d b2;
        CharSequence M0;
        boolean z5;
        CharSequence charSequence3;
        CharSequence charSequence4;
        s8d b22;
        CharSequence sb;
        int i5;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        lqb lqbVar;
        lqb lqbVar2;
        ig2 ig2Var = this.d;
        int i6 = rc9Var.f;
        View view = rc9Var.a;
        byte b = 5;
        int i7 = R.drawable.permission_locked;
        r14 = true;
        r14 = true;
        boolean z6 = true;
        switch (i6) {
            case 0:
                nn6 nn6Var = (nn6) view;
                nn6Var.setTag(Integer.valueOf(i));
                TLObject E = E(i);
                if (i < ig2Var.H0 || i >= (i2 = ig2Var.I0)) {
                    if (i >= ig2Var.X0 && i < (i2 = ig2Var.Y0)) {
                        if (gd2.T(ig2Var.n)) {
                            break;
                        }
                    } else {
                        i2 = ig2Var.b1;
                    }
                    objArr = false;
                } else {
                    if (gd2.T(ig2Var.n)) {
                        break;
                    }
                    objArr = false;
                }
                if (E instanceof s8d) {
                    j = 0;
                    long j5 = ((s8d) E).id;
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
                        long G1 = z77.G1(channelParticipant.peer);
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
                        if (E instanceof ksb) {
                            ksb ksbVar = (ksb) E;
                            long j6 = ksbVar.user_id;
                            int i9 = ksbVar.date;
                            boolean z8 = ksbVar instanceof osb;
                            z = ksbVar instanceof msb;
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
                    O0 = ig2Var.getMessagesController().b2(Long.valueOf(j2));
                    objArr2 = objArr;
                } else {
                    i4 = i2;
                    objArr2 = objArr;
                    O0 = ig2Var.getMessagesController().O0(Long.valueOf(-j2));
                }
                if (O0 != null) {
                    int i10 = ig2Var.R;
                    if (i10 != 3) {
                        if (i10 != 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    nn6Var.c(O0, null, (!objArr2 == true || i3 == 0) ? null : rf6.B(i3), i != i4 + (-1));
                                    break;
                                }
                            } else {
                                if (!z2) {
                                    if (!z9 || (b2 = ig2Var.getMessagesController().b2(Long.valueOf(j3))) == null) {
                                        z4 = false;
                                        charSequence2 = null;
                                    } else if (b2.id == j2) {
                                        M0 = rf6.M0(2131752455, null);
                                    } else {
                                        z4 = false;
                                        charSequence2 = rf6.a0(null, null, 2131751231, iif.r(b2));
                                    }
                                    nn6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                                    break;
                                } else {
                                    M0 = rf6.M0(2131752356, null);
                                }
                                charSequence2 = M0;
                                z4 = false;
                                nn6Var.c(O0, null, charSequence2, i == i4 + (-1) ? true : z4);
                            }
                        } else {
                            if (!z3 || (b22 = ig2Var.getMessagesController().b2(Long.valueOf(j4))) == null) {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = null;
                            } else {
                                z5 = true;
                                charSequence3 = null;
                                charSequence4 = rf6.a0(null, null, 2131743145, iif.r(b22));
                            }
                            nn6Var.c(O0, charSequence3, charSequence4, i != i4 + (-1) ? z5 : false);
                            break;
                        }
                    } else {
                        if (tL_chatBannedRights == null) {
                            sb = charSequence;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            boolean z10 = tL_chatBannedRights.view_messages;
                            if (z10 && ig2Var.H.view_messages != z10) {
                                sb2.append(rf6.M0(2131743118, "UserRestrictionsNoRead"));
                            }
                            if (tL_chatBannedRights.send_messages && ig2Var.H.send_plain != tL_chatBannedRights.send_plain) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743108, "UserRestrictionsNoSendText"));
                            }
                            boolean z11 = tL_chatBannedRights.send_media;
                            if (!z11 || ig2Var.H.send_media == z11) {
                                boolean z12 = tL_chatBannedRights.send_photos;
                                if (z12 && ig2Var.H.send_photos != z12) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(rf6.M0(2131743113, "UserRestrictionsNoSendPhotos"));
                                }
                                boolean z13 = tL_chatBannedRights.send_videos;
                                if (z13 && ig2Var.H.send_videos != z13) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(rf6.M0(2131743107, "UserRestrictionsNoSendVideos"));
                                }
                                boolean z14 = tL_chatBannedRights.send_audios;
                                if (z14 && ig2Var.H.send_audios != z14) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(rf6.M0(2131743114, "UserRestrictionsNoSendMusic"));
                                }
                                boolean z15 = tL_chatBannedRights.send_docs;
                                if (z15 && ig2Var.H.send_docs != z15) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(rf6.M0(2131743116, "UserRestrictionsNoSendDocs"));
                                }
                                boolean z16 = tL_chatBannedRights.send_voices;
                                if (z16 && ig2Var.H.send_voices != z16) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(rf6.M0(2131743106, "UserRestrictionsNoSendVoice"));
                                }
                                boolean z17 = tL_chatBannedRights.send_roundvideos;
                                if (z17 && ig2Var.H.send_roundvideos != z17) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(rf6.M0(2131743110, "UserRestrictionsNoSendRound"));
                                }
                            } else {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743115, "UserRestrictionsNoSendMedia"));
                            }
                            boolean z18 = tL_chatBannedRights.send_stickers;
                            if (z18 && ig2Var.H.send_stickers != z18) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743109, "UserRestrictionsNoSendStickers"));
                            }
                            boolean z19 = tL_chatBannedRights.send_polls;
                            if (z19 && ig2Var.H.send_polls != z19) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743112, "UserRestrictionsNoSendPolls"));
                            }
                            boolean z20 = tL_chatBannedRights.embed_links;
                            if (z20 && !tL_chatBannedRights.send_plain && ig2Var.H.embed_links != z20) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743121, "UserRestrictionsNoEmbedLinks"));
                            }
                            boolean z21 = tL_chatBannedRights.invite_users;
                            if (z21 && ig2Var.H.invite_users != z21) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743120, "UserRestrictionsNoInviteUsers"));
                            }
                            boolean z22 = tL_chatBannedRights.pin_messages;
                            if (z22 && ig2Var.H.pin_messages != z22) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743119, null));
                            }
                            boolean z23 = tL_chatBannedRights.edit_rank;
                            if (z23 && ig2Var.H.edit_rank != z23) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743122, null));
                            }
                            boolean z24 = tL_chatBannedRights.send_reactions;
                            if (z24 && ig2Var.H.send_reactions != z24) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743111, null));
                            }
                            boolean z25 = tL_chatBannedRights.change_info;
                            if (z25 && ig2Var.H.change_info != z25) {
                                if (sb2.length() != 0) {
                                    sb2.append(", ");
                                }
                                sb2.append(rf6.M0(2131743123, null));
                            }
                            if (sb2.length() != 0) {
                                sb2.replace(0, 1, sb2.substring(0, 1).toUpperCase());
                                sb2.append('.');
                            }
                            sb = sb2.toString();
                        }
                        nn6Var.c(O0, null, sb, i != i4 + (-1));
                        break;
                    }
                }
                break;
            case 1:
                hse hseVar = (hse) view;
                if (i != ig2Var.B0) {
                    if (i != ig2Var.e1) {
                        if (i != ig2Var.S0) {
                            if (i != ig2Var.r0) {
                                if (i != ig2Var.u0) {
                                    if (i != ig2Var.N0) {
                                        if (i != ig2Var.P0) {
                                            if (i != ig2Var.x0) {
                                                if (i != ig2Var.U0) {
                                                    if (i == ig2Var.m1) {
                                                        hseVar.setText(rf6.M0(ig2Var.y1 ? 2131752217 : 2131752221, null));
                                                        break;
                                                    }
                                                } else if (!ig2Var.u1) {
                                                    hseVar.setText(rf6.M0(2131749050, null));
                                                    break;
                                                } else {
                                                    hseVar.setText(rf6.M0(2131749049, null));
                                                    break;
                                                }
                                            } else {
                                                hseVar.setText(rf6.M0(2131752825, null));
                                                break;
                                            }
                                        } else {
                                            hseVar.setText(rf6.M0(2131752309, null));
                                            break;
                                        }
                                    } else {
                                        hseVar.setText(rf6.M0(2131752335, null));
                                        break;
                                    }
                                } else {
                                    hseVar.setText(rf6.a0(null, null, 2131749065, fc.R0(ig2Var.getMessagesController().r4.a2.f()), String.valueOf(((int) (ig2Var.getMessagesController().r4.K3.i * ((ig2Var.D1 * (ig2Var.getMessagesController().r4.a2.f() / 1000.0f)) / 1000.0d))) / 100.0d)));
                                    break;
                                }
                            } else {
                                hseVar.setText(rf6.M0(2131749067, null));
                                break;
                            }
                        } else {
                            int u0 = ig2.u0(ig2Var.s1);
                            if (ig2Var.r != null && u0 != 0) {
                                hseVar.setText(rf6.a0(null, null, 2131744799, u0 < 60 ? rf6.G(u0, "Seconds", new Object[0]) : u0 < 3600 ? rf6.G(u0 / 60, "Minutes", new Object[0]) : rf6.G((u0 / 60) / 60, "Hours", new Object[0])));
                                break;
                            } else {
                                hseVar.setText(rf6.M0(2131744800, null));
                                break;
                            }
                        }
                    } else {
                        int i11 = ig2Var.R;
                        if (i11 != 0 && i11 != 3) {
                            if (i11 != 1) {
                                if (i11 == 2) {
                                    if (!ig2Var.s || ig2Var.h1 != 0) {
                                        hseVar.setText("");
                                        break;
                                    } else {
                                        hseVar.setText(rf6.M0(2131752307, "ChannelMembersInfo"));
                                        break;
                                    }
                                }
                            } else if (ig2Var.C0 == -1) {
                                hseVar.setText("");
                                break;
                            } else if (!ig2Var.s) {
                                hseVar.setText(rf6.M0(2131748251, "MegaAdminsInfo"));
                                break;
                            } else {
                                hseVar.setText(rf6.M0(2131752452, "ChannelAdminsInfo"));
                                break;
                            }
                        } else if (!ig2Var.s) {
                            if (!ig2Var.w) {
                                hseVar.setText(rf6.M0(2131747772, null));
                                break;
                            } else {
                                hseVar.setText(rf6.M0(2131747773, null));
                                break;
                            }
                        } else {
                            hseVar.setText(rf6.M0(2131747774, null));
                            break;
                        }
                    }
                } else {
                    hseVar.setText(rf6.M0(2131752399, "ChannelAntiSpamInfo"));
                    break;
                }
                break;
            case 2:
                kn6 kn6Var = (kn6) view;
                kn6Var.a(ave.g6, ave.A6);
                if (i != ig2Var.C0) {
                    if (i != ig2Var.y0) {
                        if (i != ig2Var.D0) {
                            if (i == ig2Var.w0) {
                                kn6Var.a(ave.p6, ave.o6);
                                kn6Var.b(R.drawable.msg_channel, 5, rf6.M0(2131752826, "BroadcastGroupConvert"), false);
                                break;
                            }
                        } else {
                            kn6Var.a(ave.p6, ave.o6);
                            if ((!ig2Var.T || ig2Var.U) && ig2Var.c1 == -1 && !ig2Var.I.isEmpty()) {
                                r13 = true;
                            }
                            kn6Var.b(R.drawable.msg_link2, 5, rf6.M0(2131752333, "ChannelInviteViaLink"), r13);
                            break;
                        }
                    } else {
                        kn6Var.b(R.drawable.msg_log, 5, rf6.M0(2131751002, null), ig2Var.A0 > ig2Var.y0);
                        break;
                    }
                } else {
                    int i12 = ig2Var.R;
                    if (i12 != 3) {
                        if (i12 != 0) {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    kn6Var.a(ave.p6, ave.o6);
                                    if (ig2Var.D0 != -1 || ((!ig2Var.T || ig2Var.U) && ig2Var.c1 == -1 && !ig2Var.I.isEmpty())) {
                                        r13 = true;
                                    }
                                    if (!ig2Var.s) {
                                        kn6Var.b(R.drawable.msg_contact_add, 5, rf6.M0(2131754394, null), r13);
                                        break;
                                    } else {
                                        kn6Var.b(R.drawable.msg_contact_add, 5, rf6.M0(2131754376, null), r13);
                                        break;
                                    }
                                }
                            } else {
                                kn6Var.a(ave.p6, ave.o6);
                                kn6Var.b(R.drawable.msg_admin_add, 5, rf6.M0(2131752471, "ChannelAddAdmin"), !ig2Var.T || ig2Var.U);
                                break;
                            }
                        } else {
                            kn6Var.b(R.drawable.msg_user_remove, 5, rf6.M0(2131752388, "ChannelBlockUser"), false);
                            break;
                        }
                    } else {
                        kn6Var.a(ave.p6, ave.o6);
                        kn6Var.b(R.drawable.msg_contact_add, 5, rf6.M0(2131752470, "ChannelAddException"), ig2Var.H0 != -1);
                        break;
                    }
                }
                break;
            case 5:
                xi5 xi5Var = (xi5) view;
                if (i != ig2Var.G0) {
                    if (i != ig2Var.V) {
                        if (i != ig2Var.Q0) {
                            if (i != ig2Var.v0) {
                                if (i == ig2Var.s0) {
                                    xi5Var.setText(rf6.M0(2131749066, null));
                                    break;
                                }
                            } else {
                                xi5Var.setText(rf6.M0(2131752827, null));
                                break;
                            }
                        } else {
                            xi5Var.setText(rf6.M0(2131744802, null));
                            break;
                        }
                    } else {
                        xi5Var.setText(rf6.M0(ig2Var.w ? 2131751808 : 2131752261, null));
                        break;
                    }
                } else if (ig2Var.R != 0) {
                    xi5Var.setText(rf6.M0(2131752233, null));
                    break;
                } else {
                    lqb lqbVar3 = ig2Var.r;
                    int size = lqbVar3 != null ? lqbVar3.kicked_count : ig2Var.I.size();
                    if (size == 0) {
                        xi5Var.setText(rf6.M0(2131752387, null));
                        break;
                    } else {
                        xi5Var.setText(rf6.G(size, "RemovedUser", new Object[0]));
                        break;
                    }
                }
                break;
            case 6:
                pte pteVar = (pte) view;
                String M02 = rf6.M0(2131752389, "ChannelBlacklist");
                lqb lqbVar4 = ig2Var.r;
                pteVar.c(M02, String.format("%d", Integer.valueOf(lqbVar4 != null ? lqbVar4.kicked_count : 0)), false, false);
                break;
            case 7:
            case 14:
                ure ureVar = (ure) view;
                ureVar.getCheckBox().setDrawIconType(1);
                Switch checkBox = ureVar.getCheckBox();
                int i13 = ave.l7;
                int i14 = ave.P6;
                int i15 = ave.X5;
                checkBox.d(i13, i14, i15, i15);
                boolean z26 = ureVar.getTag() != null && ((Integer) ureVar.getTag()).intValue() == i;
                ureVar.setTag(Integer.valueOf(i));
                if (i == ig2Var.j0) {
                    ureVar.d(rf6.M0(ig2Var.w ? 2131751890 : 2131743129, null), (ig2Var.H.change_info || gd2.t0(ig2Var.n)) ? false : true, ig2Var.o0 != -1, z26);
                } else if (i == ig2Var.p0) {
                    ureVar.d(rf6.M0(2131751889, null), !ig2Var.H.manage_linked_peers, false, z26);
                } else if (i == ig2Var.k0) {
                    ureVar.d(rf6.M0(2131743124, "UserRestrictionsInviteUsers"), !ig2Var.H.invite_users, true, z26);
                } else if (i == ig2Var.l0) {
                    ureVar.d(rf6.M0(2131743105, null), (ig2Var.H.pin_messages || gd2.t0(ig2Var.n)) ? false : true, true, z26);
                } else if (i == ig2Var.m0) {
                    ureVar.d(rf6.M0(2131743126, null), !ig2Var.H.edit_rank, true, z26);
                } else if (i == ig2Var.W) {
                    ureVar.d(rf6.M0(2131743098, "UserRestrictionsSendText"), !ig2Var.H.send_plain, true, z26);
                } else if (i == ig2Var.T0) {
                    ureVar.d(rf6.M0(2131749051, null), ig2Var.u1, false, z26);
                    ureVar.getCheckBox().setDrawIconType(0);
                    ureVar.getCheckBox().d(ave.G6, ave.H6, i15, i15);
                } else if (i == ig2Var.X) {
                    int v0 = ig2.v0(ig2Var.H);
                    ureVar.d(rf6.M0(2131743103, "UserRestrictionsSendMedia"), v0 > 0, true, z26);
                    Locale locale = Locale.US;
                    ureVar.a(new kv4(this, ureVar, r13, b), vp1.o(v0, "/10"), !ig2Var.o1);
                } else if (i == ig2Var.h0) {
                    ureVar.d(rf6.M0(2131743099, "UserRestrictionsSendStickers"), !ig2Var.H.send_stickers, true, z26);
                } else if (i == ig2Var.i0) {
                    ureVar.d(rf6.M0(2131743125, "UserRestrictionsEmbedLinks"), !ig2Var.H.embed_links, true, z26);
                } else if (i == ig2Var.g0) {
                    ureVar.d(rf6.M0(2131743101, "UserRestrictionsSendPollsShort"), !ig2Var.H.send_polls, true, false);
                } else if (i == ig2Var.o0) {
                    ureVar.d(rf6.M0(2131751623, "CreateTopicsPermission"), !ig2Var.H.manage_topics, false, z26);
                }
                if (i == ig2Var.l0 || i == ig2Var.j0) {
                    i5 = ((e) ig2Var).currentAccount;
                    if (gd2.Z(i5, ig2Var.Q)) {
                        ureVar.setIcon(R.drawable.permission_locked);
                        break;
                    }
                }
                if (!gd2.w(2, ig2Var.n)) {
                    ureVar.setIcon(0);
                    break;
                } else if ((i == ig2Var.k0 && !gd2.y(3, ig2Var.n)) || ((i == ig2Var.l0 && !gd2.y(0, ig2Var.n)) || ((i == ig2Var.j0 && !gd2.y(1, ig2Var.n)) || ((i == ig2Var.o0 && !gd2.y(15, ig2Var.n)) || (gd2.t0(ig2Var.n) && (i == ig2Var.l0 || i == ig2Var.j0)))))) {
                    ureVar.setIcon(R.drawable.permission_locked);
                    break;
                } else {
                    ureVar.setIcon(0);
                    break;
                }
                break;
            case 8:
                qa5 qa5Var = (qa5) view;
                if (i != ig2Var.c1) {
                    if (i != ig2Var.Z0) {
                        if (i != ig2Var.W0) {
                            if (i == ig2Var.j1) {
                                qa5Var.setText("");
                                break;
                            }
                        } else if (gd2.T(ig2Var.n) && !ig2Var.n.megagroup) {
                            qa5Var.setText(rf6.M0(2131752357, "ChannelContacts"));
                            break;
                        } else {
                            qa5Var.setText(rf6.M0(2131749098, "GroupContacts"));
                            break;
                        }
                    } else {
                        qa5Var.setText(rf6.M0(2131752384, "ChannelBots"));
                        break;
                    }
                } else if (gd2.T(ig2Var.n) && !ig2Var.n.megagroup) {
                    qa5Var.setText(rf6.M0(2131752263, "ChannelOtherSubscribers"));
                    break;
                } else {
                    qa5Var.setText(rf6.M0(2131752265, "ChannelOtherMembers"));
                    break;
                }
                break;
            case 11:
                zm4 zm4Var = (zm4) view;
                if (ig2Var.R != 0) {
                    zm4Var.setItemsCount(1);
                    break;
                } else {
                    lqb lqbVar5 = ig2Var.r;
                    zm4Var.setItemsCount(lqbVar5 != null ? lqbVar5.kicked_count : 1);
                    break;
                }
            case 12:
                rre rreVar = (rre) view;
                if (i != ig2Var.A0) {
                    if (i != ig2Var.M0) {
                        if (i == ig2Var.O0) {
                            rreVar.getCheckBox().setIcon(0);
                            String M03 = rf6.M0(2131752310, null);
                            iqb iqbVar = ig2Var.n;
                            if (iqbVar != null && (tL_chatBannedRights2 = iqbVar.default_banned_rights) != null && tL_chatBannedRights2.edit_rank) {
                                z6 = false;
                            }
                            rreVar.l(M03, z6, false);
                            break;
                        }
                    } else {
                        Switch checkBox2 = rreVar.getCheckBox();
                        if (gd2.y(2, ig2Var.n) && ((lqbVar = ig2Var.r) == null || lqbVar.participants_hidden || ig2Var.t0() >= ig2Var.getMessagesController().r4.J1.f())) {
                            i7 = 0;
                        }
                        checkBox2.setIcon(i7);
                        String M04 = rf6.M0(2131752336, null);
                        lqb lqbVar6 = ig2Var.r;
                        rreVar.l(M04, lqbVar6 != null && lqbVar6.participants_hidden, false);
                        break;
                    }
                } else {
                    Switch checkBox3 = rreVar.getCheckBox();
                    if (gd2.y(13, ig2Var.n) && ((lqbVar2 = ig2Var.r) == null || lqbVar2.antispam || ig2Var.t0() >= ig2Var.getMessagesController().r4.I1.f())) {
                        i7 = 0;
                    }
                    checkBox3.setIcon(i7);
                    String M05 = rf6.M0(2131752404, "ChannelAntiSpam");
                    lqb lqbVar7 = ig2Var.r;
                    if (lqbVar7 != null && lqbVar7.antispam) {
                        r13 = true;
                    }
                    rreVar.n(R.drawable.msg_policy, M05, r13);
                    break;
                }
                break;
            case 13:
                bh2 bh2Var = (bh2) view;
                boolean z27 = bh2Var.getTag() != null && ((Integer) bh2Var.getTag()).intValue() == i;
                bh2Var.setTag(Integer.valueOf(i));
                if (i != ig2Var.Y) {
                    if (i != ig2Var.Z) {
                        if (i != ig2Var.a0) {
                            if (i != ig2Var.b0) {
                                if (i != ig2Var.c0) {
                                    if (i != ig2Var.d0) {
                                        if (i != ig2Var.e0) {
                                            if (i != ig2Var.f0) {
                                                if (i != ig2Var.n0) {
                                                    if (i != ig2Var.g0) {
                                                        bh2Var.setPad(1);
                                                        break;
                                                    } else {
                                                        bh2Var.e(rf6.M0(2131745125, "SendMediaPolls"), "", !ig2Var.H.send_polls, true, z27);
                                                        break;
                                                    }
                                                } else {
                                                    bh2Var.e(rf6.M0(2131743100, null), "", !ig2Var.H.send_reactions, false, z27);
                                                    break;
                                                }
                                            } else {
                                                String M06 = rf6.M0(2131745133, "SendMediaEmbededLinks");
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights4 = ig2Var.H;
                                                bh2Var.e(M06, "", (tL_chatBannedRights4.embed_links || tL_chatBannedRights4.send_plain) ? false : true, true, z27);
                                                break;
                                            }
                                        } else {
                                            bh2Var.e(rf6.M0(2131745129, "SendMediaPermissionRound"), "", !ig2Var.H.send_roundvideos, true, z27);
                                            break;
                                        }
                                    } else {
                                        bh2Var.e(rf6.M0(2131745126, "SendMediaPermissionVoice"), "", !ig2Var.H.send_voices, true, z27);
                                        break;
                                    }
                                } else {
                                    bh2Var.e(rf6.M0(2131745132, "SendMediaPermissionFiles"), "", !ig2Var.H.send_docs, true, z27);
                                    break;
                                }
                            } else {
                                bh2Var.e(rf6.M0(2131745131, "SendMediaPermissionMusic"), "", !ig2Var.H.send_audios, true, z27);
                                break;
                            }
                        } else {
                            bh2Var.e(rf6.M0(2131745128, "SendMediaPermissionStickersGifs"), "", !ig2Var.H.send_stickers, true, z27);
                            break;
                        }
                    } else {
                        bh2Var.e(rf6.M0(2131745127, "SendMediaPermissionVideos"), "", !ig2Var.H.send_videos, true, z27);
                        break;
                    }
                } else {
                    bh2Var.e(rf6.M0(2131745130, "SendMediaPermissionPhotos"), "", !ig2Var.H.send_photos, true, z27);
                    break;
                }
                break;
            case 16:
                vre vreVar = (vre) view;
                if (i != ig2Var.k1) {
                    if (i != ig2Var.l1) {
                        if (i == ig2Var.q0) {
                            vreVar.f(rf6.M0(2131749068, null), ig2Var.B1, false);
                            break;
                        }
                    } else {
                        vreVar.f(rf6.M0(2131752218, null), ig2Var.z1, false);
                        break;
                    }
                } else {
                    String M07 = rf6.M0(2131752220, null);
                    boolean z28 = ig2Var.y1;
                    vreVar.f(M07, z28, z28);
                    break;
                }
                break;
            case 17:
                hqa hqaVar = (hqa) view;
                if (i == ig2Var.t0) {
                    int[] a = hqa.a(new int[]{1, 10, 50, 100, ws7.d3, ws7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ig2Var.getMessagesController().r4.Z1.f());
                    int k = (int) Utilities.k(ig2Var.D1, ig2Var.getMessagesController().r4.Z1.f(), 1L);
                    zw1 zw1Var = new zw1((byte) 13);
                    gqa gqaVar = new gqa();
                    gqaVar.c = a;
                    gqaVar.d = (byte) 20;
                    gqaVar.e = zw1Var;
                    hqaVar.d(k, gqaVar, new af2(this, (byte) 23));
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        View view;
        View view2;
        byte b = 1;
        Context context = this.c;
        ig2 ig2Var = this.d;
        switch (i) {
            case 0:
                int i2 = ig2Var.R;
                nn6 nn6Var = new nn6((i2 == 0 || i2 == 3) ? 7 : 6, (i2 == 0 || i2 == 3) ? (byte) 6 : (byte) 2, null, this.c, ig2Var.h1 == 0);
                nn6Var.setDelegate(new dg2(this, false ? 1 : 0));
                view2 = nn6Var;
                view = view2;
                break;
            case 1:
                view = new hse(context);
                break;
            case 2:
                view = new kn6(context, null);
                break;
            case 3:
                view = new iga(context, (dd8) null);
                break;
            case 4:
                hse hseVar = new hse(context);
                if (!ig2Var.s) {
                    if (!ig2Var.w) {
                        hseVar.setText(rf6.M0(2131747772, null));
                        view = hseVar;
                        break;
                    } else {
                        hseVar.setText(rf6.M0(2131747773, null));
                        view = hseVar;
                        break;
                    }
                } else {
                    hseVar.setText(rf6.M0(2131747774, null));
                    view = hseVar;
                    break;
                }
            case 5:
                xi5 xi5Var = new xi5(this.c, ave.F6, 21, 11, false, null);
                xi5Var.setHeight(43);
                view2 = xi5Var;
                view = view2;
                break;
            case 6:
                view = new pte(context);
                break;
            case 7:
            case 14:
                view = new ure(context);
                break;
            case 8:
                wueVar = ((e) ig2Var).resourceProvider;
                View qa5Var = new qa5(26, wueVar, context);
                qa5Var.setBackground(null);
                view = qa5Var;
                break;
            case 9:
            default:
                fqa fqaVar = new fqa(context, null);
                fqaVar.b(ig2Var.s1, null, rf6.M0(2131744797, "SlowmodeOff"), rf6.a0(null, null, 2131744796, 5), rf6.a0(null, null, 2131744796, 10), rf6.a0(null, null, 2131744796, 30), rf6.a0(null, null, 2131744798, 1), rf6.a0(null, null, 2131744798, 5), rf6.a0(null, null, 2131744798, 15), rf6.a0(null, null, 2131744801, 1));
                fqaVar.setCallback(new dg2(this, b));
                view = fqaVar;
                break;
            case 10:
                view = new fe6(context, pm.M(40.0f), pm.M(120.0f));
                break;
            case 11:
                zm4 zm4Var = new zm4(context, null);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(6);
                zm4Var.x = false;
                zm4Var.setUseHeaderOffset(false);
                zm4Var.setPaddingLeft(pm.M(5.0f));
                dc9 dc9Var = new dc9(-1, -1);
                int M = pm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) dc9Var).topMargin = pm.M(30.0f);
                zm4Var.setLayoutParams(dc9Var);
                view = zm4Var;
                break;
            case 12:
                rre rreVar = new rre(23, ig2Var.getResourceProvider(), this.c, false, true);
                rreVar.x = (byte) 50;
                view = rreVar;
                break;
            case 13:
                bh2 bh2Var = new bh2(4, 21, ig2Var.getResourceProvider(), this.c, false);
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                bh2Var.setEnabled(true);
                view = bh2Var;
                break;
            case 15:
                fqa fqaVar2 = new fqa(context, null);
                Drawable[] drawableArr = {ig2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge), ig2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ig2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ig2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2), ig2Var.getParentActivity().getDrawable(R.drawable.mini_boost_profile_badge2)};
                int i3 = ig2Var.v1;
                fqaVar2.b(i3 > 0 ? i3 - 1 : 0, drawableArr, "1", "2", "3", "4", "5");
                fqaVar2.setCallback(new dg2(this, r5));
                view2 = fqaVar2;
                view = view2;
                break;
            case 16:
                view = new vre(context, ig2Var.getResourceProvider());
                break;
            case 17:
                view = new hqa(context, ig2Var.getResourceProvider());
                break;
        }
        return new bb9(view);
    }
}
