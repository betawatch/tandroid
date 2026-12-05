// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ff2 extends sd9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ gf2 e;

    public ff2(gf2 gf2Var, Context context) {
        this.e = gf2Var;
        if (gf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        TLRPC.Chat chat;
        int i = ue9Var.f;
        gf2 gf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = gf2Var.Q;
        int i2 = gf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = gf2Var.O;
        if (!gf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !gf2Var.L)) || i != 4 || ue9Var.b() != gf2Var.f0)) {
            if (!gf2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = ue9Var.b();
                if (b == gf2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = gf2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !gf2Var.L) {
                        return false;
                    }
                    if (b == gf2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !gf2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == gf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == gf2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == gf2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == gf2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == gf2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == gf2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == gf2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == gf2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == gf2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == gf2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == gf2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == gf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == gf2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == gf2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == gf2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == gf2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == gf2Var.o0) {
                                return tL_chatAdminRights.manage_linked_peers;
                            }
                        }
                    }
                }
            }
            if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                return false;
            }
        }
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.e.W;
    }

    @Override // yd9
    public final long c(int i) {
        gf2 gf2Var = this.e;
        if (gf2Var.E != 2) {
            return -1L;
        }
        if (i == gf2Var.X) {
            return 1L;
        }
        if (i == gf2Var.Y) {
            return 2L;
        }
        if (i == gf2Var.Z) {
            return 3L;
        }
        if (i == gf2Var.c0) {
            return 4L;
        }
        if (i == gf2Var.d0) {
            return 5L;
        }
        if (i == gf2Var.e0) {
            return 6L;
        }
        if (i == gf2Var.f0) {
            return 7L;
        }
        if (i == gf2Var.g0) {
            return 8L;
        }
        if (i == gf2Var.h0) {
            return 9L;
        }
        if (i == gf2Var.i0) {
            return 10L;
        }
        if (i == gf2Var.p0) {
            return 11L;
        }
        if (i == gf2Var.q0) {
            return 12L;
        }
        if (i == gf2Var.r0) {
            return 13L;
        }
        if (i == gf2Var.s0) {
            return 14L;
        }
        if (i == gf2Var.t0) {
            return 15L;
        }
        if (i == gf2Var.u0) {
            return 16L;
        }
        if (i == gf2Var.v0) {
            return 17L;
        }
        if (i == gf2Var.w0) {
            return 18L;
        }
        if (i == gf2Var.x0) {
            return 19L;
        }
        if (i == gf2Var.z0) {
            return 20L;
        }
        if (i == gf2Var.C0) {
            return 21L;
        }
        if (i == gf2Var.I0) {
            return 22L;
        }
        if (i == gf2Var.J0) {
            return 23L;
        }
        if (i == gf2Var.K0) {
            return 24L;
        }
        if (i == gf2Var.L0) {
            return 25L;
        }
        if (i == gf2Var.M0) {
            return 26L;
        }
        if (i == gf2Var.N0) {
            return 27L;
        }
        if (i == gf2Var.y0) {
            return 28L;
        }
        if (i == gf2Var.n0) {
            return 29L;
        }
        if (i == gf2Var.D0) {
            return 30L;
        }
        if (i == gf2Var.F0) {
            return 31L;
        }
        if (i == gf2Var.E0) {
            return 32L;
        }
        if (i == gf2Var.G0) {
            return 33L;
        }
        if (i == gf2Var.H0) {
            return 34L;
        }
        if (i == gf2Var.A0) {
            return 35L;
        }
        if (i == gf2Var.O0) {
            return 36L;
        }
        if (i == gf2Var.Q0) {
            return 37L;
        }
        if (i == gf2Var.R0) {
            return 38L;
        }
        if (i == gf2Var.S0) {
            return 39L;
        }
        if (i == gf2Var.T0) {
            return 40L;
        }
        if (i == gf2Var.V0) {
            return 41L;
        }
        if (i == gf2Var.W0) {
            return 42L;
        }
        if (i == gf2Var.X0) {
            return 43L;
        }
        if (i == gf2Var.a0) {
            return 44L;
        }
        if (i == gf2Var.j0) {
            return 45L;
        }
        if (i == gf2Var.k0) {
            return 46L;
        }
        if (i == gf2Var.l0) {
            return 47L;
        }
        if (i == gf2Var.m0) {
            return 48L;
        }
        if (i == gf2Var.o0) {
            return 49L;
        }
        return i == gf2Var.b0 ? 50L : 0L;
    }

    @Override // yd9
    public final int d(int i) {
        gf2 gf2Var = this.e;
        if (i == gf2Var.I0 || i == gf2Var.K0 || i == gf2Var.J0 || i == gf2Var.C0 || i == gf2Var.D0 || i == gf2Var.F0 || i == gf2Var.E0 || i == gf2Var.H0 || i == gf2Var.G0 || i == gf2Var.k0 || i == gf2Var.Q0 || i == gf2Var.R0 || i == gf2Var.S0 || i == gf2Var.V0 || i == gf2Var.W0 || i == gf2Var.X0) {
            return 10;
        }
        if (i == gf2Var.A0 || i == gf2Var.O0 || i == gf2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == gf2Var.p0 || i == gf2Var.r0 || i == gf2Var.M0 || i == gf2Var.t0) {
            return 5;
        }
        if (i == 2 || i == gf2Var.v0) {
            return 3;
        }
        if (i == gf2Var.Y || i == gf2Var.Z || i == gf2Var.a0 || i == gf2Var.c0 || i == gf2Var.d0 || i == gf2Var.e0 || i == gf2Var.g0 || i == gf2Var.h0 || i == gf2Var.i0 || i == gf2Var.j0 || i == gf2Var.z0 || i == gf2Var.f0 || i == gf2Var.L0 || i == gf2Var.X || i == gf2Var.n0 || i == gf2Var.l0 || i == gf2Var.o0 || i == gf2Var.b0) {
            return 4;
        }
        if (i == gf2Var.s0 || i == gf2Var.x0 || i == gf2Var.m0) {
            return 1;
        }
        if (i == gf2Var.N0) {
            return 6;
        }
        if (i == gf2Var.w0) {
            return 11;
        }
        return i == gf2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        int i2;
        boolean z;
        gf2 gf2Var = this.e;
        boolean z2 = gf2Var.V;
        boolean z3 = gf2Var.G;
        boolean z4 = gf2Var.F;
        TLRPC.User user = gf2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = gf2Var.O;
        int i3 = gf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = gf2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = gf2Var.Q;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        switch (i4) {
            case 0:
                ((jic) view).a(i3 == 2 ? ag6.L0(2131753141) : null, user);
                break;
            case 1:
                tsb tsbVar = (tsb) view;
                if (i != gf2Var.m0) {
                    if (i != gf2Var.s0) {
                        if (i == gf2Var.x0) {
                            tsbVar.setText(i3 == 0 ? ag6.Z(2131751263, (bjc.D(user) && gf2Var.x.creator) ? ag6.L0(2131752389) : ag6.L0(2131752487)) : ag6.Z(2131751233, bjc.r(user)));
                            break;
                        }
                    } else {
                        tsbVar.setText(ag6.L0(2131751282));
                        break;
                    }
                } else {
                    tsbVar.setText(ag6.L0(2131751266));
                    break;
                }
                break;
            case 2:
                bub bubVar = (bub) view;
                if (i != gf2Var.q0) {
                    if (i == gf2Var.u0) {
                        TextView textView = bubVar.getTextView();
                        int i5 = lvb.G6;
                        jwb.X(textView, i5, null);
                        bubVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            bubVar.b(ag6.L0(2131751272), false);
                            break;
                        } else {
                            bubVar.b(ag6.L0(2131751279), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = bubVar.getTextView();
                    int i6 = lvb.p7;
                    jwb.X(textView2, i6, null);
                    bubVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            bubVar.b(ag6.L0(2131743320), false);
                            break;
                        }
                    } else {
                        bubVar.b(ag6.L0(2131751262), false);
                        break;
                    }
                }
                break;
            case 3:
                pj5 pj5Var = (pj5) view;
                if (i != 2) {
                    if (i == gf2Var.v0) {
                        pj5Var.setText(ag6.L0(2131751264));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            pj5Var.setText(ag6.L0(2131743319));
                            break;
                        }
                    } else {
                        pj5Var.setText(ag6.L0(2131751246));
                        break;
                    }
                } else {
                    pj5Var.setText(ag6.L0(2131752962));
                    break;
                }
                break;
            case 4:
            case 9:
                final gsb gsbVar = (gsb) view;
                boolean z5 = i3 != 2 || gf2Var.L;
                TLRPC.Chat chat = gf2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == gf2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = gf2Var.P;
                    int i7 = (tL_chatBannedRights2.send_photos || tL_chatBannedRights.send_photos) ? 0 : 1;
                    if (!tL_chatBannedRights2.send_videos && !tL_chatBannedRights.send_videos) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_stickers && !tL_chatBannedRights.send_stickers) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_audios && !tL_chatBannedRights.send_audios) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_docs && !tL_chatBannedRights.send_docs) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_voices && !tL_chatBannedRights.send_voices) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_roundvideos && !tL_chatBannedRights.send_roundvideos) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.embed_links && !tL_chatBannedRights.embed_links && !tL_chatBannedRights2.send_plain && !tL_chatBannedRights.send_plain) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_polls && !tL_chatBannedRights.send_polls) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_reactions && !tL_chatBannedRights.send_reactions) {
                        i7++;
                    }
                    gsbVar.d(ag6.M0(2131743286, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    gsbVar.a(new Runnable(this) { // from class: ef2
                        public final /* synthetic */ ff2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            gsb gsbVar2 = gsbVar;
                            ff2 ff2Var = this.b;
                            switch (b2) {
                                case 0:
                                    gf2 gf2Var2 = ff2Var.e;
                                    if (gsbVar2.isEnabled()) {
                                        if (!gf2Var2.b0()) {
                                            boolean z7 = gsbVar2.d.h;
                                            gsbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = gf2Var2.P;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            pl.X3(gf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gf2Var2.getParentActivity());
                                            String M0 = ag6.M0(2131743315, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = ag6.M0(2131743313, null);
                                            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                            qdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (gsbVar2.isEnabled()) {
                                        boolean z8 = gsbVar2.d.h;
                                        gsbVar2.setChecked(z8);
                                        gf2 gf2Var3 = ff2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = gf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        pl.X3(gf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (gsbVar2.isEnabled()) {
                                        boolean z10 = gsbVar2.d.h;
                                        gsbVar2.setChecked(z10);
                                        gf2 gf2Var4 = ff2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = gf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        pl.X3(gf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, cq1.o(i7, "/10"), !gf2Var.B0);
                    gsbVar.setIcon(gf2Var.b0() ? R.drawable.permission_locked : 0);
                } else if (i == gf2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    gsbVar.d(ag6.M0(2131752346, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    gsbVar.a(new Runnable(this) { // from class: ef2
                        public final /* synthetic */ ff2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            gsb gsbVar2 = gsbVar;
                            ff2 ff2Var = this.b;
                            switch (b22) {
                                case 0:
                                    gf2 gf2Var2 = ff2Var.e;
                                    if (gsbVar2.isEnabled()) {
                                        if (!gf2Var2.b0()) {
                                            boolean z7 = gsbVar2.d.h;
                                            gsbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = gf2Var2.P;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            pl.X3(gf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gf2Var2.getParentActivity());
                                            String M0 = ag6.M0(2131743315, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = ag6.M0(2131743313, null);
                                            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                            qdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (gsbVar2.isEnabled()) {
                                        boolean z8 = gsbVar2.d.h;
                                        gsbVar2.setChecked(z8);
                                        gf2 gf2Var3 = ff2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = gf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        pl.X3(gf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (gsbVar2.isEnabled()) {
                                        boolean z10 = gsbVar2.d.h;
                                        gsbVar2.setChecked(z10);
                                        gf2 gf2Var4 = ff2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = gf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        pl.X3(gf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, cq1.o(i9, "/3"), !gf2Var.P0);
                } else if (i == gf2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    gsbVar.d(ag6.L0(2131752345), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    gsbVar.a(new Runnable(this) { // from class: ef2
                        public final /* synthetic */ ff2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            gsb gsbVar2 = gsbVar;
                            ff2 ff2Var = this.b;
                            switch (b22) {
                                case 0:
                                    gf2 gf2Var2 = ff2Var.e;
                                    if (gsbVar2.isEnabled()) {
                                        if (!gf2Var2.b0()) {
                                            boolean z7 = gsbVar2.d.h;
                                            gsbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = gf2Var2.P;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            pl.X3(gf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gf2Var2.getParentActivity());
                                            String M0 = ag6.M0(2131743315, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = ag6.M0(2131743313, null);
                                            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                                            qdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (gsbVar2.isEnabled()) {
                                        boolean z8 = gsbVar2.d.h;
                                        gsbVar2.setChecked(z8);
                                        gf2 gf2Var3 = ff2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = gf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        pl.X3(gf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (gsbVar2.isEnabled()) {
                                        boolean z10 = gsbVar2.d.h;
                                        gsbVar2.setChecked(z10);
                                        gf2 gf2Var4 = ff2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = gf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        pl.X3(gf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, cq1.o(i11, "/3"), !gf2Var.U0);
                } else if (i == gf2Var.X) {
                    gsbVar.c(ag6.L0(2131748439), gf2Var.L, true);
                    gsbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == gf2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            gsbVar.c(ag6.L0(2131751924), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            gsbVar.c(ag6.L0(2131751281), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            gsbVar.c(ag6.L0(2131751280), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            gsbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == gf2Var.z0) {
                            gsbVar.setEnabled((gf2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        gsbVar.c(ag6.L0(z3 ? 2131751924 : 2131743312), (gf2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, gf2Var.n0 != -1);
                        gsbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == gf2Var.Z) {
                    gsbVar.c(ag6.L0(2131751269), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.b0) {
                    if (bjc.v(user)) {
                        gsbVar.c(ag6.L0(z4 ? 2131751284 : 2131751283), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        gsbVar.c(ag6.L0(2131751247), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.a0) {
                    gsbVar.c(ag6.L0(2131751271), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.c0) {
                    gsbVar.c(ag6.L0(2131751276), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.d0) {
                    if (z4) {
                        gsbVar.c(ag6.L0(2131751278), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        gsbVar.c(ag6.L0(2131751273), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.e0) {
                    gsbVar.c(ag6.L0(2131751288), z5 && tL_chatAdminRights2.add_admins, (gf2Var.g0 != -1 && z4) || gf2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.f0) {
                    gsbVar.c(ag6.L0(2131751260), z5 && tL_chatAdminRights2.anonymous, gf2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.l0) {
                    String L0 = ag6.L0(2131751267);
                    TLRPC.ChatFull chatFull = gf2Var.y;
                    if (chatFull != null && user != null) {
                        if ((gf2Var.r ? gf2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            gsbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                gsbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    gsbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.g0) {
                    gsbVar.c(ag6.L0(z3 ? 2131751925 : 2131751285), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.o0) {
                    gsbVar.c(ag6.L0(2131751923), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.L0) {
                    gsbVar.c(ag6.L0(2131744499), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        gsbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == gf2Var.n0) {
                    if (i3 == 0) {
                        gsbVar.c(ag6.L0(2131748435), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        gsbVar.c(ag6.L0(2131751657), (gf2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        gsbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            gsbVar.c(ag6.L0(2131748435), z5 && tL_chatAdminRights2.manage_topics, z2);
                            gsbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == gf2Var.h0) {
                    if (i3 == 0) {
                        if (ne2.P(3, chat)) {
                            gsbVar.c(ag6.L0(2131751287), tL_chatAdminRights2.invite_users, true);
                        } else {
                            gsbVar.c(ag6.L0(2131751286), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        gsbVar.c(ag6.L0(2131743307), (gf2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        gsbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            gsbVar.c(ag6.L0(2131751286), z5 && tL_chatAdminRights2.invite_users, true);
                            gsbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == gf2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        gsbVar.c(ag6.L0(2131751270), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            gsbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        gsbVar.c(ag6.L0(2131743288), (gf2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        gsbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == gf2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        gsbVar.c(ag6.L0(2131751274), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            gsbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        gsbVar.c(ag6.L0(2131743309), (gf2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        gsbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == gf2Var.z0) {
                    gsbVar.c(ag6.L0(2131743287), (gf2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    gsbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                mja mjaVar = (mja) view;
                if (i3 != 2 || (i != gf2Var.p0 && i != gf2Var.x0)) {
                    mjaVar.setAlpha(1.0f);
                    break;
                } else {
                    mjaVar.setAlpha(gf2Var.K);
                    break;
                }
                break;
            case 6:
                nsb nsbVar = (nsb) view;
                if (i == gf2Var.N0) {
                    int i12 = gf2Var.P.until_date;
                    nsbVar.c(ag6.M0(2131743310, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? ag6.M0(2131743280, null) : ag6.v(gf2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                mo8 mo8Var = (mo8) view;
                String M0 = (bjc.D(user) && gf2Var.x.creator) ? ag6.M0(2131752389, null) : ag6.M0(2131752487, null);
                this.d = true;
                mo8Var.getTextView().setEnabled(gf2Var.J || gf2Var.x.creator);
                mo8Var.getTextView().setSingleLine(true);
                mo8Var.getTextView().setImeOptions(6);
                mo8Var.o(gf2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                ii2 ii2Var = (ii2) view;
                boolean z7 = ii2Var.getTag() != null && ((Integer) ii2Var.getTag()).intValue() == i;
                ii2Var.setTag(Integer.valueOf(i));
                if (i != gf2Var.I0) {
                    if (i != gf2Var.K0) {
                        if (i != gf2Var.J0) {
                            if (i != gf2Var.C0) {
                                if (i != gf2Var.D0) {
                                    if (i != gf2Var.k0) {
                                        if (i != gf2Var.E0) {
                                            if (i != gf2Var.F0) {
                                                if (i != gf2Var.G0) {
                                                    if (i != gf2Var.H0) {
                                                        if (i != gf2Var.Q0) {
                                                            if (i != gf2Var.R0) {
                                                                if (i != gf2Var.S0) {
                                                                    if (i != gf2Var.V0) {
                                                                        if (i != gf2Var.W0) {
                                                                            if (i == gf2Var.X0) {
                                                                                ii2Var.e(ag6.M0(2131751277, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ii2Var.e(ag6.M0(2131751275, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ii2Var.e(ag6.M0(2131751268, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ii2Var.e(ag6.M0(2131751278, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ii2Var.e(ag6.M0(2131751276, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ii2Var.e(ag6.M0(2131751269, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ii2Var.e(ag6.M0(2131745278, null), "", (gf2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ii2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ii2Var.e(ag6.M0(2131745275, null), "", (gf2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ii2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ii2Var.e(ag6.M0(2131745281, null), "", (gf2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ii2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ii2Var.e(ag6.M0(2131745280, null), "", (gf2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ii2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ii2Var.e(ag6.M0(2131743283, null), "", (gf2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ii2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ii2Var.e(ag6.M0(2131745276, null), "", (gf2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ii2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ii2Var.e(ag6.M0(2131745279, null), "", (gf2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ii2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ii2Var.e(ag6.M0(2131745274, null), "", (gf2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ii2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = ag6.M0(2131743308, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = gf2Var.P;
                        ii2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ii2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ii2Var.e(ag6.M0(2131745277, null), "", (gf2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ii2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((crb) view).a(gf2Var.w, gf2Var.T, i3 == 0, false, new jg2(this, (byte) 22));
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View jicVar;
        View pj5Var;
        int i2;
        hvb hvbVar;
        Context context = this.c;
        gf2 gf2Var = this.e;
        switch (i) {
            case 0:
                jicVar = new jic(context, null);
                jwb.h(lvb.d6, null, jicVar);
                break;
            case 1:
                jicVar = new tsb(context);
                break;
            case 2:
            default:
                jicVar = new bub(context);
                jwb.h(lvb.d6, null, jicVar);
                break;
            case 3:
                pj5Var = new pj5(this.c, lvb.L6, 21, 15, true, null);
                jwb.h(lvb.d6, null, pj5Var);
                jicVar = pj5Var;
                break;
            case 4:
            case 9:
                jicVar = new gsb(context);
                jwb.h(lvb.d6, null, jicVar);
                break;
            case 5:
                jicVar = new mja(context, (io9) null);
                break;
            case 6:
                jicVar = new nsb(null, context, false);
                jwb.h(lvb.d6, null, jicVar);
                break;
            case 7:
                mo8 mo8Var = new mo8(context, 0, null, null);
                jwb.h(lvb.d6, null, mo8Var);
                mo8Var.c(new c7(this, (byte) 12));
                jicVar = mo8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                gf2Var.d = frameLayout;
                int i3 = lvb.a7;
                jwb.h(i3, null, frameLayout);
                gf2Var.e = new FrameLayout(context);
                vn vnVar = new vn(context, true, false, false);
                gf2Var.f = vnVar;
                vnVar.setTypeface(pl.o());
                gf2Var.f.setTextColor(-1);
                gf2Var.f.setTextSize(pl.M(14.0f));
                gf2Var.f.setGravity(17);
                vn vnVar2 = gf2Var.f;
                StringBuilder sb = new StringBuilder(ag6.M0(2131754452, null));
                sb.append(" ");
                sb.append(ag6.M0(gf2Var.L ? 2131754451 : 2131754450, null));
                vnVar2.setText(sb.toString());
                gf2Var.e.addView(gf2Var.f, j0f.e(-2, -2, 17));
                gf2Var.e.setBackground(dvb.f(lvb.Fi, 4.0f));
                gf2Var.e.setOnClickListener(new s91(this, (byte) 14));
                gf2Var.d.addView(gf2Var.e, j0f.d(-1, 48.0f, rt7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                gf2Var.d.setLayoutParams(new ge9(-1, -2));
                View view = new View(context);
                jwb.h(i3, null, view);
                gf2Var.d.setClipChildren(false);
                gf2Var.d.setClipToPadding(false);
                gf2Var.d.addView(view, j0f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                jicVar = gf2Var.d;
                break;
            case 10:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, gf2Var.getResourceProvider());
                ii2Var.setPad(1);
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(lvb.V6, lvb.g7, lvb.k7);
                ii2Var.setEnabled(true);
                jwb.h(lvb.d6, null, ii2Var);
                jicVar = ii2Var;
                break;
            case 11:
                i2 = ((e) gf2Var).currentAccount;
                long j = -gf2Var.s;
                hvbVar = ((e) gf2Var).resourceProvider;
                pj5Var = new crb(i2, j, hvbVar, this.c);
                jicVar = pj5Var;
                break;
        }
        return new dd9(jicVar);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int b = ue9Var.b();
        gf2 gf2Var = this.e;
        if (b == gf2Var.v0) {
            gf2Var.r0(ue9Var.a);
        }
    }

    @Override // yd9
    public final void z(ue9 ue9Var) {
        int b = ue9Var.b();
        gf2 gf2Var = this.e;
        if (b != gf2Var.w0 || gf2Var.getParentActivity() == null) {
            return;
        }
        pl.v1(gf2Var.getParentActivity().getCurrentFocus());
    }
}
