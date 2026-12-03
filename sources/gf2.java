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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gf2 extends lc9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ hf2 e;

    public gf2(hf2 hf2Var, Context context) {
        this.e = hf2Var;
        if (hf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        TLRPC.Chat chat;
        int i = pd9Var.f;
        hf2 hf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = hf2Var.Q;
        int i2 = hf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = hf2Var.O;
        if (!hf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !hf2Var.L)) || i != 4 || pd9Var.b() != hf2Var.f0)) {
            if (!hf2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = pd9Var.b();
                if (b == hf2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = hf2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !hf2Var.L) {
                        return false;
                    }
                    if (b == hf2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !hf2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == hf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == hf2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == hf2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == hf2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == hf2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == hf2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == hf2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == hf2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == hf2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == hf2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == hf2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == hf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == hf2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == hf2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == hf2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == hf2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == hf2Var.o0) {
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

    @Override // sc9
    public final int b() {
        return this.e.W;
    }

    @Override // sc9
    public final long c(int i) {
        hf2 hf2Var = this.e;
        if (hf2Var.E != 2) {
            return -1L;
        }
        if (i == hf2Var.X) {
            return 1L;
        }
        if (i == hf2Var.Y) {
            return 2L;
        }
        if (i == hf2Var.Z) {
            return 3L;
        }
        if (i == hf2Var.c0) {
            return 4L;
        }
        if (i == hf2Var.d0) {
            return 5L;
        }
        if (i == hf2Var.e0) {
            return 6L;
        }
        if (i == hf2Var.f0) {
            return 7L;
        }
        if (i == hf2Var.g0) {
            return 8L;
        }
        if (i == hf2Var.h0) {
            return 9L;
        }
        if (i == hf2Var.i0) {
            return 10L;
        }
        if (i == hf2Var.p0) {
            return 11L;
        }
        if (i == hf2Var.q0) {
            return 12L;
        }
        if (i == hf2Var.r0) {
            return 13L;
        }
        if (i == hf2Var.s0) {
            return 14L;
        }
        if (i == hf2Var.t0) {
            return 15L;
        }
        if (i == hf2Var.u0) {
            return 16L;
        }
        if (i == hf2Var.v0) {
            return 17L;
        }
        if (i == hf2Var.w0) {
            return 18L;
        }
        if (i == hf2Var.x0) {
            return 19L;
        }
        if (i == hf2Var.z0) {
            return 20L;
        }
        if (i == hf2Var.C0) {
            return 21L;
        }
        if (i == hf2Var.I0) {
            return 22L;
        }
        if (i == hf2Var.J0) {
            return 23L;
        }
        if (i == hf2Var.K0) {
            return 24L;
        }
        if (i == hf2Var.L0) {
            return 25L;
        }
        if (i == hf2Var.M0) {
            return 26L;
        }
        if (i == hf2Var.N0) {
            return 27L;
        }
        if (i == hf2Var.y0) {
            return 28L;
        }
        if (i == hf2Var.n0) {
            return 29L;
        }
        if (i == hf2Var.D0) {
            return 30L;
        }
        if (i == hf2Var.F0) {
            return 31L;
        }
        if (i == hf2Var.E0) {
            return 32L;
        }
        if (i == hf2Var.G0) {
            return 33L;
        }
        if (i == hf2Var.H0) {
            return 34L;
        }
        if (i == hf2Var.A0) {
            return 35L;
        }
        if (i == hf2Var.O0) {
            return 36L;
        }
        if (i == hf2Var.Q0) {
            return 37L;
        }
        if (i == hf2Var.R0) {
            return 38L;
        }
        if (i == hf2Var.S0) {
            return 39L;
        }
        if (i == hf2Var.T0) {
            return 40L;
        }
        if (i == hf2Var.V0) {
            return 41L;
        }
        if (i == hf2Var.W0) {
            return 42L;
        }
        if (i == hf2Var.X0) {
            return 43L;
        }
        if (i == hf2Var.a0) {
            return 44L;
        }
        if (i == hf2Var.j0) {
            return 45L;
        }
        if (i == hf2Var.k0) {
            return 46L;
        }
        if (i == hf2Var.l0) {
            return 47L;
        }
        if (i == hf2Var.m0) {
            return 48L;
        }
        if (i == hf2Var.o0) {
            return 49L;
        }
        return i == hf2Var.b0 ? 50L : 0L;
    }

    @Override // sc9
    public final int d(int i) {
        hf2 hf2Var = this.e;
        if (i == hf2Var.I0 || i == hf2Var.K0 || i == hf2Var.J0 || i == hf2Var.C0 || i == hf2Var.D0 || i == hf2Var.F0 || i == hf2Var.E0 || i == hf2Var.H0 || i == hf2Var.G0 || i == hf2Var.k0 || i == hf2Var.Q0 || i == hf2Var.R0 || i == hf2Var.S0 || i == hf2Var.V0 || i == hf2Var.W0 || i == hf2Var.X0) {
            return 10;
        }
        if (i == hf2Var.A0 || i == hf2Var.O0 || i == hf2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == hf2Var.p0 || i == hf2Var.r0 || i == hf2Var.M0 || i == hf2Var.t0) {
            return 5;
        }
        if (i == 2 || i == hf2Var.v0) {
            return 3;
        }
        if (i == hf2Var.Y || i == hf2Var.Z || i == hf2Var.a0 || i == hf2Var.c0 || i == hf2Var.d0 || i == hf2Var.e0 || i == hf2Var.g0 || i == hf2Var.h0 || i == hf2Var.i0 || i == hf2Var.j0 || i == hf2Var.z0 || i == hf2Var.f0 || i == hf2Var.L0 || i == hf2Var.X || i == hf2Var.n0 || i == hf2Var.l0 || i == hf2Var.o0 || i == hf2Var.b0) {
            return 4;
        }
        if (i == hf2Var.s0 || i == hf2Var.x0 || i == hf2Var.m0) {
            return 1;
        }
        if (i == hf2Var.N0) {
            return 6;
        }
        if (i == hf2Var.w0) {
            return 11;
        }
        return i == hf2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        int i2;
        boolean z;
        hf2 hf2Var = this.e;
        boolean z2 = hf2Var.V;
        boolean z3 = hf2Var.G;
        boolean z4 = hf2Var.F;
        TLRPC.User user = hf2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = hf2Var.O;
        int i3 = hf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = hf2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = hf2Var.Q;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        switch (i4) {
            case 0:
                ((ugc) view).a(i3 == 2 ? qf6.L0(2131753141) : null, user);
                break;
            case 1:
                grb grbVar = (grb) view;
                if (i != hf2Var.m0) {
                    if (i != hf2Var.s0) {
                        if (i == hf2Var.x0) {
                            grbVar.setText(i3 == 0 ? qf6.Z(2131751263, (mhc.D(user) && hf2Var.x.creator) ? qf6.L0(2131752389) : qf6.L0(2131752487)) : qf6.Z(2131751233, mhc.r(user)));
                            break;
                        }
                    } else {
                        grbVar.setText(qf6.L0(2131751282));
                        break;
                    }
                } else {
                    grbVar.setText(qf6.L0(2131751266));
                    break;
                }
                break;
            case 2:
                osb osbVar = (osb) view;
                if (i != hf2Var.q0) {
                    if (i == hf2Var.u0) {
                        TextView textView = osbVar.getTextView();
                        int i5 = wtb.G6;
                        uub.X(textView, i5, null);
                        osbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            osbVar.b(qf6.L0(2131751272), false);
                            break;
                        } else {
                            osbVar.b(qf6.L0(2131751279), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = osbVar.getTextView();
                    int i6 = wtb.p7;
                    uub.X(textView2, i6, null);
                    osbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            osbVar.b(qf6.L0(2131743362), false);
                            break;
                        }
                    } else {
                        osbVar.b(qf6.L0(2131751262), false);
                        break;
                    }
                }
                break;
            case 3:
                hj5 hj5Var = (hj5) view;
                if (i != 2) {
                    if (i == hf2Var.v0) {
                        hj5Var.setText(qf6.L0(2131751264));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            hj5Var.setText(qf6.L0(2131743361));
                            break;
                        }
                    } else {
                        hj5Var.setText(qf6.L0(2131751246));
                        break;
                    }
                } else {
                    hj5Var.setText(qf6.L0(2131752962));
                    break;
                }
                break;
            case 4:
            case 9:
                final tqb tqbVar = (tqb) view;
                boolean z5 = i3 != 2 || hf2Var.L;
                TLRPC.Chat chat = hf2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == hf2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = hf2Var.P;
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
                    tqbVar.d(qf6.M0(2131743328, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    tqbVar.a(new Runnable(this) { // from class: ff2
                        public final /* synthetic */ gf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            tqb tqbVar2 = tqbVar;
                            gf2 gf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    hf2 hf2Var2 = gf2Var.e;
                                    if (tqbVar2.isEnabled()) {
                                        if (!hf2Var2.b0()) {
                                            boolean z7 = tqbVar2.d.h;
                                            tqbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = hf2Var2.P;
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
                                            pl.X3(hf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hf2Var2.getParentActivity());
                                            String M0 = qf6.M0(2131743357, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = qf6.M0(2131743355, null);
                                            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                            qdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (tqbVar2.isEnabled()) {
                                        boolean z8 = tqbVar2.d.h;
                                        tqbVar2.setChecked(z8);
                                        hf2 hf2Var3 = gf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = hf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        pl.X3(hf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (tqbVar2.isEnabled()) {
                                        boolean z10 = tqbVar2.d.h;
                                        tqbVar2.setChecked(z10);
                                        hf2 hf2Var4 = gf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = hf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        pl.X3(hf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dq1.o(i7, "/10"), !hf2Var.B0);
                    tqbVar.setIcon(hf2Var.b0() ? R.drawable.permission_locked : 0);
                } else if (i == hf2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    tqbVar.d(qf6.M0(2131752346, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    tqbVar.a(new Runnable(this) { // from class: ff2
                        public final /* synthetic */ gf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            tqb tqbVar2 = tqbVar;
                            gf2 gf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    hf2 hf2Var2 = gf2Var.e;
                                    if (tqbVar2.isEnabled()) {
                                        if (!hf2Var2.b0()) {
                                            boolean z7 = tqbVar2.d.h;
                                            tqbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = hf2Var2.P;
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
                                            pl.X3(hf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hf2Var2.getParentActivity());
                                            String M0 = qf6.M0(2131743357, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = qf6.M0(2131743355, null);
                                            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                            qdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (tqbVar2.isEnabled()) {
                                        boolean z8 = tqbVar2.d.h;
                                        tqbVar2.setChecked(z8);
                                        hf2 hf2Var3 = gf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = hf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        pl.X3(hf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (tqbVar2.isEnabled()) {
                                        boolean z10 = tqbVar2.d.h;
                                        tqbVar2.setChecked(z10);
                                        hf2 hf2Var4 = gf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = hf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        pl.X3(hf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dq1.o(i9, "/3"), !hf2Var.P0);
                } else if (i == hf2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    tqbVar.d(qf6.L0(2131752345), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    tqbVar.a(new Runnable(this) { // from class: ff2
                        public final /* synthetic */ gf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            tqb tqbVar2 = tqbVar;
                            gf2 gf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    hf2 hf2Var2 = gf2Var.e;
                                    if (tqbVar2.isEnabled()) {
                                        if (!hf2Var2.b0()) {
                                            boolean z7 = tqbVar2.d.h;
                                            tqbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = hf2Var2.P;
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
                                            pl.X3(hf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hf2Var2.getParentActivity());
                                            String M0 = qf6.M0(2131743357, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            qdVar.U = qf6.M0(2131743355, null);
                                            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                            qdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (tqbVar2.isEnabled()) {
                                        boolean z8 = tqbVar2.d.h;
                                        tqbVar2.setChecked(z8);
                                        hf2 hf2Var3 = gf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = hf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        pl.X3(hf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (tqbVar2.isEnabled()) {
                                        boolean z10 = tqbVar2.d.h;
                                        tqbVar2.setChecked(z10);
                                        hf2 hf2Var4 = gf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = hf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        pl.X3(hf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dq1.o(i11, "/3"), !hf2Var.U0);
                } else if (i == hf2Var.X) {
                    tqbVar.c(qf6.L0(2131748439), hf2Var.L, true);
                    tqbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == hf2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            tqbVar.c(qf6.L0(2131751924), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            tqbVar.c(qf6.L0(2131751281), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            tqbVar.c(qf6.L0(2131751280), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            tqbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == hf2Var.z0) {
                            tqbVar.setEnabled((hf2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        tqbVar.c(qf6.L0(z3 ? 2131751924 : 2131743354), (hf2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, hf2Var.n0 != -1);
                        tqbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == hf2Var.Z) {
                    tqbVar.c(qf6.L0(2131751269), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.b0) {
                    if (mhc.v(user)) {
                        tqbVar.c(qf6.L0(z4 ? 2131751284 : 2131751283), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        tqbVar.c(qf6.L0(2131751247), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.a0) {
                    tqbVar.c(qf6.L0(2131751271), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.c0) {
                    tqbVar.c(qf6.L0(2131751276), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.d0) {
                    if (z4) {
                        tqbVar.c(qf6.L0(2131751278), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        tqbVar.c(qf6.L0(2131751273), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.e0) {
                    tqbVar.c(qf6.L0(2131751288), z5 && tL_chatAdminRights2.add_admins, (hf2Var.g0 != -1 && z4) || hf2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.f0) {
                    tqbVar.c(qf6.L0(2131751260), z5 && tL_chatAdminRights2.anonymous, hf2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.l0) {
                    String L0 = qf6.L0(2131751267);
                    TLRPC.ChatFull chatFull = hf2Var.y;
                    if (chatFull != null && user != null) {
                        if ((hf2Var.r ? hf2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            tqbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                tqbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    tqbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.g0) {
                    tqbVar.c(qf6.L0(z3 ? 2131751925 : 2131751285), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.o0) {
                    tqbVar.c(qf6.L0(2131751923), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.L0) {
                    tqbVar.c(qf6.L0(2131744541), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        tqbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == hf2Var.n0) {
                    if (i3 == 0) {
                        tqbVar.c(qf6.L0(2131748435), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        tqbVar.c(qf6.L0(2131751657), (hf2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        tqbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            tqbVar.c(qf6.L0(2131748435), z5 && tL_chatAdminRights2.manage_topics, z2);
                            tqbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == hf2Var.h0) {
                    if (i3 == 0) {
                        if (oe2.P(3, chat)) {
                            tqbVar.c(qf6.L0(2131751287), tL_chatAdminRights2.invite_users, true);
                        } else {
                            tqbVar.c(qf6.L0(2131751286), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        tqbVar.c(qf6.L0(2131743349), (hf2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        tqbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            tqbVar.c(qf6.L0(2131751286), z5 && tL_chatAdminRights2.invite_users, true);
                            tqbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == hf2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        tqbVar.c(qf6.L0(2131751270), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            tqbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        tqbVar.c(qf6.L0(2131743330), (hf2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        tqbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == hf2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        tqbVar.c(qf6.L0(2131751274), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            tqbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        tqbVar.c(qf6.L0(2131743351), (hf2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        tqbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == hf2Var.z0) {
                    tqbVar.c(qf6.L0(2131743329), (hf2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    tqbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                fia fiaVar = (fia) view;
                if (i3 != 2 || (i != hf2Var.p0 && i != hf2Var.x0)) {
                    fiaVar.setAlpha(1.0f);
                    break;
                } else {
                    fiaVar.setAlpha(hf2Var.K);
                    break;
                }
                break;
            case 6:
                arb arbVar = (arb) view;
                if (i == hf2Var.N0) {
                    int i12 = hf2Var.P.until_date;
                    arbVar.c(qf6.M0(2131743352, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? qf6.M0(2131743322, null) : qf6.v(hf2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                fn8 fn8Var = (fn8) view;
                String M0 = (mhc.D(user) && hf2Var.x.creator) ? qf6.M0(2131752389, null) : qf6.M0(2131752487, null);
                this.d = true;
                fn8Var.getTextView().setEnabled(hf2Var.J || hf2Var.x.creator);
                fn8Var.getTextView().setSingleLine(true);
                fn8Var.getTextView().setImeOptions(6);
                fn8Var.o(hf2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                ji2 ji2Var = (ji2) view;
                boolean z7 = ji2Var.getTag() != null && ((Integer) ji2Var.getTag()).intValue() == i;
                ji2Var.setTag(Integer.valueOf(i));
                if (i != hf2Var.I0) {
                    if (i != hf2Var.K0) {
                        if (i != hf2Var.J0) {
                            if (i != hf2Var.C0) {
                                if (i != hf2Var.D0) {
                                    if (i != hf2Var.k0) {
                                        if (i != hf2Var.E0) {
                                            if (i != hf2Var.F0) {
                                                if (i != hf2Var.G0) {
                                                    if (i != hf2Var.H0) {
                                                        if (i != hf2Var.Q0) {
                                                            if (i != hf2Var.R0) {
                                                                if (i != hf2Var.S0) {
                                                                    if (i != hf2Var.V0) {
                                                                        if (i != hf2Var.W0) {
                                                                            if (i == hf2Var.X0) {
                                                                                ji2Var.e(qf6.M0(2131751277, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ji2Var.e(qf6.M0(2131751275, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ji2Var.e(qf6.M0(2131751268, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ji2Var.e(qf6.M0(2131751278, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ji2Var.e(qf6.M0(2131751276, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ji2Var.e(qf6.M0(2131751269, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ji2Var.e(qf6.M0(2131745318, null), "", (hf2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ji2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ji2Var.e(qf6.M0(2131745315, null), "", (hf2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ji2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ji2Var.e(qf6.M0(2131745321, null), "", (hf2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ji2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ji2Var.e(qf6.M0(2131745320, null), "", (hf2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ji2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ji2Var.e(qf6.M0(2131743325, null), "", (hf2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ji2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ji2Var.e(qf6.M0(2131745316, null), "", (hf2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ji2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ji2Var.e(qf6.M0(2131745319, null), "", (hf2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ji2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ji2Var.e(qf6.M0(2131745314, null), "", (hf2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ji2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = qf6.M0(2131743350, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = hf2Var.P;
                        ji2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ji2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ji2Var.e(qf6.M0(2131745317, null), "", (hf2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ji2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((ppb) view).a(hf2Var.w, hf2Var.T, i3 == 0, false, new kg2(this, (byte) 22));
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View ugcVar;
        View hj5Var;
        int i2;
        stb stbVar;
        Context context = this.c;
        hf2 hf2Var = this.e;
        switch (i) {
            case 0:
                ugcVar = new ugc(context, null);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 1:
                ugcVar = new grb(context);
                break;
            case 2:
            default:
                ugcVar = new osb(context);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 3:
                hj5Var = new hj5(this.c, wtb.L6, 21, 15, true, null);
                uub.h(wtb.d6, null, hj5Var);
                ugcVar = hj5Var;
                break;
            case 4:
            case 9:
                ugcVar = new tqb(context);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 5:
                ugcVar = new fia(context, (ep9) null);
                break;
            case 6:
                ugcVar = new arb(null, context, false);
                uub.h(wtb.d6, null, ugcVar);
                break;
            case 7:
                fn8 fn8Var = new fn8(context, 0, null, null);
                uub.h(wtb.d6, null, fn8Var);
                fn8Var.c(new b7(this, (byte) 12));
                ugcVar = fn8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                hf2Var.d = frameLayout;
                int i3 = wtb.a7;
                uub.h(i3, null, frameLayout);
                hf2Var.e = new FrameLayout(context);
                vn vnVar = new vn(context, true, false, false);
                hf2Var.f = vnVar;
                vnVar.setTypeface(pl.o());
                hf2Var.f.setTextColor(-1);
                hf2Var.f.setTextSize(pl.M(14.0f));
                hf2Var.f.setGravity(17);
                vn vnVar2 = hf2Var.f;
                StringBuilder sb = new StringBuilder(qf6.M0(2131754452, null));
                sb.append(" ");
                sb.append(qf6.M0(hf2Var.L ? 2131754451 : 2131754450, null));
                vnVar2.setText(sb.toString());
                hf2Var.e.addView(hf2Var.f, sye.e(-2, -2, 17));
                hf2Var.e.setBackground(otb.f(wtb.Fi, 4.0f));
                hf2Var.e.setOnClickListener(new s91(this, (byte) 14));
                hf2Var.d.addView(hf2Var.e, sye.d(-1, 48.0f, es7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                hf2Var.d.setLayoutParams(new bd9(-1, -2));
                View view = new View(context);
                uub.h(i3, null, view);
                hf2Var.d.setClipChildren(false);
                hf2Var.d.setClipToPadding(false);
                hf2Var.d.addView(view, sye.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ugcVar = hf2Var.d;
                break;
            case 10:
                ji2 ji2Var = new ji2(this.c, 4, 21, false, hf2Var.getResourceProvider());
                ji2Var.setPad(1);
                ji2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ji2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                ji2Var.setEnabled(true);
                uub.h(wtb.d6, null, ji2Var);
                ugcVar = ji2Var;
                break;
            case 11:
                i2 = ((e) hf2Var).currentAccount;
                long j = -hf2Var.s;
                stbVar = ((e) hf2Var).resourceProvider;
                hj5Var = new ppb(i2, j, stbVar, this.c);
                ugcVar = hj5Var;
                break;
        }
        return new wb9(ugcVar);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int b = pd9Var.b();
        hf2 hf2Var = this.e;
        if (b == hf2Var.v0) {
            hf2Var.r0(pd9Var.a);
        }
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        int b = pd9Var.b();
        hf2 hf2Var = this.e;
        if (b != hf2Var.w0 || hf2Var.getParentActivity() == null) {
            return;
        }
        pl.v1(hf2Var.getParentActivity().getCurrentFocus());
    }
}
