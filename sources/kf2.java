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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kf2 extends be9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ lf2 e;

    public kf2(lf2 lf2Var, Context context) {
        this.e = lf2Var;
        if (lf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        TLRPC.Chat chat;
        int i = ef9Var.f;
        lf2 lf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = lf2Var.Q;
        int i2 = lf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.O;
        if (!lf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !lf2Var.L)) || i != 4 || ef9Var.b() != lf2Var.f0)) {
            if (!lf2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = ef9Var.b();
                if (b == lf2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = lf2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !lf2Var.L) {
                        return false;
                    }
                    if (b == lf2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !lf2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == lf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == lf2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == lf2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == lf2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == lf2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == lf2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == lf2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == lf2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == lf2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == lf2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == lf2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == lf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == lf2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == lf2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == lf2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == lf2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == lf2Var.o0) {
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

    @Override // ie9
    public final int b() {
        return this.e.W;
    }

    @Override // ie9
    public final long c(int i) {
        lf2 lf2Var = this.e;
        if (lf2Var.E != 2) {
            return -1L;
        }
        if (i == lf2Var.X) {
            return 1L;
        }
        if (i == lf2Var.Y) {
            return 2L;
        }
        if (i == lf2Var.Z) {
            return 3L;
        }
        if (i == lf2Var.c0) {
            return 4L;
        }
        if (i == lf2Var.d0) {
            return 5L;
        }
        if (i == lf2Var.e0) {
            return 6L;
        }
        if (i == lf2Var.f0) {
            return 7L;
        }
        if (i == lf2Var.g0) {
            return 8L;
        }
        if (i == lf2Var.h0) {
            return 9L;
        }
        if (i == lf2Var.i0) {
            return 10L;
        }
        if (i == lf2Var.p0) {
            return 11L;
        }
        if (i == lf2Var.q0) {
            return 12L;
        }
        if (i == lf2Var.r0) {
            return 13L;
        }
        if (i == lf2Var.s0) {
            return 14L;
        }
        if (i == lf2Var.t0) {
            return 15L;
        }
        if (i == lf2Var.u0) {
            return 16L;
        }
        if (i == lf2Var.v0) {
            return 17L;
        }
        if (i == lf2Var.w0) {
            return 18L;
        }
        if (i == lf2Var.x0) {
            return 19L;
        }
        if (i == lf2Var.z0) {
            return 20L;
        }
        if (i == lf2Var.C0) {
            return 21L;
        }
        if (i == lf2Var.I0) {
            return 22L;
        }
        if (i == lf2Var.J0) {
            return 23L;
        }
        if (i == lf2Var.K0) {
            return 24L;
        }
        if (i == lf2Var.L0) {
            return 25L;
        }
        if (i == lf2Var.M0) {
            return 26L;
        }
        if (i == lf2Var.N0) {
            return 27L;
        }
        if (i == lf2Var.y0) {
            return 28L;
        }
        if (i == lf2Var.n0) {
            return 29L;
        }
        if (i == lf2Var.D0) {
            return 30L;
        }
        if (i == lf2Var.F0) {
            return 31L;
        }
        if (i == lf2Var.E0) {
            return 32L;
        }
        if (i == lf2Var.G0) {
            return 33L;
        }
        if (i == lf2Var.H0) {
            return 34L;
        }
        if (i == lf2Var.A0) {
            return 35L;
        }
        if (i == lf2Var.O0) {
            return 36L;
        }
        if (i == lf2Var.Q0) {
            return 37L;
        }
        if (i == lf2Var.R0) {
            return 38L;
        }
        if (i == lf2Var.S0) {
            return 39L;
        }
        if (i == lf2Var.T0) {
            return 40L;
        }
        if (i == lf2Var.V0) {
            return 41L;
        }
        if (i == lf2Var.W0) {
            return 42L;
        }
        if (i == lf2Var.X0) {
            return 43L;
        }
        if (i == lf2Var.a0) {
            return 44L;
        }
        if (i == lf2Var.j0) {
            return 45L;
        }
        if (i == lf2Var.k0) {
            return 46L;
        }
        if (i == lf2Var.l0) {
            return 47L;
        }
        if (i == lf2Var.m0) {
            return 48L;
        }
        if (i == lf2Var.o0) {
            return 49L;
        }
        return i == lf2Var.b0 ? 50L : 0L;
    }

    @Override // ie9
    public final int d(int i) {
        lf2 lf2Var = this.e;
        if (i == lf2Var.I0 || i == lf2Var.K0 || i == lf2Var.J0 || i == lf2Var.C0 || i == lf2Var.D0 || i == lf2Var.F0 || i == lf2Var.E0 || i == lf2Var.H0 || i == lf2Var.G0 || i == lf2Var.k0 || i == lf2Var.Q0 || i == lf2Var.R0 || i == lf2Var.S0 || i == lf2Var.V0 || i == lf2Var.W0 || i == lf2Var.X0) {
            return 10;
        }
        if (i == lf2Var.A0 || i == lf2Var.O0 || i == lf2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == lf2Var.p0 || i == lf2Var.r0 || i == lf2Var.M0 || i == lf2Var.t0) {
            return 5;
        }
        if (i == 2 || i == lf2Var.v0) {
            return 3;
        }
        if (i == lf2Var.Y || i == lf2Var.Z || i == lf2Var.a0 || i == lf2Var.c0 || i == lf2Var.d0 || i == lf2Var.e0 || i == lf2Var.g0 || i == lf2Var.h0 || i == lf2Var.i0 || i == lf2Var.j0 || i == lf2Var.z0 || i == lf2Var.f0 || i == lf2Var.L0 || i == lf2Var.X || i == lf2Var.n0 || i == lf2Var.l0 || i == lf2Var.o0 || i == lf2Var.b0) {
            return 4;
        }
        if (i == lf2Var.s0 || i == lf2Var.x0 || i == lf2Var.m0) {
            return 1;
        }
        if (i == lf2Var.N0) {
            return 6;
        }
        if (i == lf2Var.w0) {
            return 11;
        }
        return i == lf2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        lf2 lf2Var = this.e;
        boolean z2 = lf2Var.V;
        boolean z3 = lf2Var.G;
        boolean z4 = lf2Var.F;
        TLRPC.User user = lf2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.O;
        int i3 = lf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = lf2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = lf2Var.Q;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        switch (i4) {
            case 0:
                ((qic) view).a(i3 == 2 ? fg6.L0(2131753142) : null, user);
                break;
            case 1:
                atb atbVar = (atb) view;
                if (i != lf2Var.m0) {
                    if (i != lf2Var.s0) {
                        if (i == lf2Var.x0) {
                            atbVar.setText(i3 == 0 ? fg6.Z(2131751264, (ijc.D(user) && lf2Var.x.creator) ? fg6.L0(2131752390) : fg6.L0(2131752488)) : fg6.Z(2131751234, ijc.r(user)));
                            break;
                        }
                    } else {
                        atbVar.setText(fg6.L0(2131751283));
                        break;
                    }
                } else {
                    atbVar.setText(fg6.L0(2131751267));
                    break;
                }
                break;
            case 2:
                iub iubVar = (iub) view;
                if (i != lf2Var.q0) {
                    if (i == lf2Var.u0) {
                        TextView textView = iubVar.getTextView();
                        int i5 = svb.G6;
                        qwb.X(textView, i5, null);
                        iubVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            iubVar.b(fg6.L0(2131751273), false);
                            break;
                        } else {
                            iubVar.b(fg6.L0(2131751280), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = iubVar.getTextView();
                    int i6 = svb.p7;
                    qwb.X(textView2, i6, null);
                    iubVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            iubVar.b(fg6.L0(2131743321), false);
                            break;
                        }
                    } else {
                        iubVar.b(fg6.L0(2131751263), false);
                        break;
                    }
                }
                break;
            case 3:
                vj5 vj5Var = (vj5) view;
                if (i != 2) {
                    if (i == lf2Var.v0) {
                        vj5Var.setText(fg6.L0(2131751265));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            vj5Var.setText(fg6.L0(2131743320));
                            break;
                        }
                    } else {
                        vj5Var.setText(fg6.L0(2131751247));
                        break;
                    }
                } else {
                    vj5Var.setText(fg6.L0(2131752963));
                    break;
                }
                break;
            case 4:
            case 9:
                final nsb nsbVar = (nsb) view;
                boolean z5 = i3 != 2 || lf2Var.L;
                TLRPC.Chat chat = lf2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == lf2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = lf2Var.P;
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
                    nsbVar.d(fg6.M0(2131743287, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    nsbVar.a(new Runnable(this) { // from class: jf2
                        public final /* synthetic */ kf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            nsb nsbVar2 = nsbVar;
                            kf2 kf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    lf2 lf2Var2 = kf2Var.e;
                                    if (nsbVar2.isEnabled()) {
                                        if (!lf2Var2.b0()) {
                                            boolean z7 = nsbVar2.d.h;
                                            nsbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var2.P;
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
                                            ul.X3(lf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf2Var2.getParentActivity());
                                            String M0 = fg6.M0(2131743316, null);
                                            wd wdVar = alertDialog$Builder.a;
                                            wdVar.S = M0;
                                            wdVar.U = fg6.M0(2131743314, null);
                                            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                            wdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (nsbVar2.isEnabled()) {
                                        boolean z8 = nsbVar2.d.h;
                                        nsbVar2.setChecked(z8);
                                        lf2 lf2Var3 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = lf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        ul.X3(lf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (nsbVar2.isEnabled()) {
                                        boolean z10 = nsbVar2.d.h;
                                        nsbVar2.setChecked(z10);
                                        lf2 lf2Var4 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = lf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        ul.X3(lf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, iq1.p(i7, "/10"), !lf2Var.B0);
                    nsbVar.setIcon(lf2Var.b0() ? R.drawable.permission_locked : 0);
                } else if (i == lf2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    nsbVar.d(fg6.M0(2131752347, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    nsbVar.a(new Runnable(this) { // from class: jf2
                        public final /* synthetic */ kf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            nsb nsbVar2 = nsbVar;
                            kf2 kf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    lf2 lf2Var2 = kf2Var.e;
                                    if (nsbVar2.isEnabled()) {
                                        if (!lf2Var2.b0()) {
                                            boolean z7 = nsbVar2.d.h;
                                            nsbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var2.P;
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
                                            ul.X3(lf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf2Var2.getParentActivity());
                                            String M0 = fg6.M0(2131743316, null);
                                            wd wdVar = alertDialog$Builder.a;
                                            wdVar.S = M0;
                                            wdVar.U = fg6.M0(2131743314, null);
                                            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                            wdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (nsbVar2.isEnabled()) {
                                        boolean z8 = nsbVar2.d.h;
                                        nsbVar2.setChecked(z8);
                                        lf2 lf2Var3 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = lf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        ul.X3(lf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (nsbVar2.isEnabled()) {
                                        boolean z10 = nsbVar2.d.h;
                                        nsbVar2.setChecked(z10);
                                        lf2 lf2Var4 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = lf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        ul.X3(lf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, iq1.p(i9, "/3"), !lf2Var.P0);
                } else if (i == lf2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    nsbVar.d(fg6.L0(2131752346), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    nsbVar.a(new Runnable(this) { // from class: jf2
                        public final /* synthetic */ kf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            nsb nsbVar2 = nsbVar;
                            kf2 kf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    lf2 lf2Var2 = kf2Var.e;
                                    if (nsbVar2.isEnabled()) {
                                        if (!lf2Var2.b0()) {
                                            boolean z7 = nsbVar2.d.h;
                                            nsbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var2.P;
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
                                            ul.X3(lf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf2Var2.getParentActivity());
                                            String M0 = fg6.M0(2131743316, null);
                                            wd wdVar = alertDialog$Builder.a;
                                            wdVar.S = M0;
                                            wdVar.U = fg6.M0(2131743314, null);
                                            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                            wdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (nsbVar2.isEnabled()) {
                                        boolean z8 = nsbVar2.d.h;
                                        nsbVar2.setChecked(z8);
                                        lf2 lf2Var3 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = lf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        ul.X3(lf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (nsbVar2.isEnabled()) {
                                        boolean z10 = nsbVar2.d.h;
                                        nsbVar2.setChecked(z10);
                                        lf2 lf2Var4 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = lf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        ul.X3(lf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, iq1.p(i11, "/3"), !lf2Var.U0);
                } else if (i == lf2Var.X) {
                    nsbVar.c(fg6.L0(2131748440), lf2Var.L, true);
                    nsbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == lf2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            nsbVar.c(fg6.L0(2131751925), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            nsbVar.c(fg6.L0(2131751282), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            nsbVar.c(fg6.L0(2131751281), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            nsbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == lf2Var.z0) {
                            nsbVar.setEnabled((lf2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        nsbVar.c(fg6.L0(z3 ? 2131751925 : 2131743313), (lf2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, lf2Var.n0 != -1);
                        nsbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == lf2Var.Z) {
                    nsbVar.c(fg6.L0(2131751270), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.b0) {
                    if (ijc.v(user)) {
                        nsbVar.c(fg6.L0(z4 ? 2131751285 : 2131751284), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        nsbVar.c(fg6.L0(2131751248), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.a0) {
                    nsbVar.c(fg6.L0(2131751272), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.c0) {
                    nsbVar.c(fg6.L0(2131751277), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.d0) {
                    if (z4) {
                        nsbVar.c(fg6.L0(2131751279), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        nsbVar.c(fg6.L0(2131751274), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.e0) {
                    nsbVar.c(fg6.L0(2131751289), z5 && tL_chatAdminRights2.add_admins, (lf2Var.g0 != -1 && z4) || lf2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.f0) {
                    nsbVar.c(fg6.L0(2131751261), z5 && tL_chatAdminRights2.anonymous, lf2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.l0) {
                    String L0 = fg6.L0(2131751268);
                    TLRPC.ChatFull chatFull = lf2Var.y;
                    if (chatFull != null && user != null) {
                        if ((lf2Var.r ? lf2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            nsbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                nsbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    nsbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.g0) {
                    nsbVar.c(fg6.L0(z3 ? 2131751926 : 2131751286), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.o0) {
                    nsbVar.c(fg6.L0(2131751924), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.L0) {
                    nsbVar.c(fg6.L0(2131744500), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        nsbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.n0) {
                    if (i3 == 0) {
                        nsbVar.c(fg6.L0(2131748436), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        nsbVar.c(fg6.L0(2131751658), (lf2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        nsbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            nsbVar.c(fg6.L0(2131748436), z5 && tL_chatAdminRights2.manage_topics, z2);
                            nsbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == lf2Var.h0) {
                    if (i3 == 0) {
                        if (se2.P(3, chat)) {
                            nsbVar.c(fg6.L0(2131751288), tL_chatAdminRights2.invite_users, true);
                        } else {
                            nsbVar.c(fg6.L0(2131751287), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        nsbVar.c(fg6.L0(2131743308), (lf2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        nsbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            nsbVar.c(fg6.L0(2131751287), z5 && tL_chatAdminRights2.invite_users, true);
                            nsbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == lf2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        nsbVar.c(fg6.L0(2131751271), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            nsbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        nsbVar.c(fg6.L0(2131743289), (lf2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        nsbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == lf2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        nsbVar.c(fg6.L0(2131751275), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            nsbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        nsbVar.c(fg6.L0(2131743310), (lf2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        nsbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == lf2Var.z0) {
                    nsbVar.c(fg6.L0(2131743288), (lf2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    nsbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                xja xjaVar = (xja) view;
                if (i3 != 2 || (i != lf2Var.p0 && i != lf2Var.x0)) {
                    xjaVar.setAlpha(1.0f);
                    break;
                } else {
                    xjaVar.setAlpha(lf2Var.K);
                    break;
                }
                break;
            case 6:
                usb usbVar = (usb) view;
                if (i == lf2Var.N0) {
                    int i12 = lf2Var.P.until_date;
                    usbVar.c(fg6.M0(2131743311, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? fg6.M0(2131743281, null) : fg6.v(lf2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                to8 to8Var = (to8) view;
                String M0 = (ijc.D(user) && lf2Var.x.creator) ? fg6.M0(2131752390, null) : fg6.M0(2131752488, null);
                this.d = true;
                to8Var.getTextView().setEnabled(lf2Var.J || lf2Var.x.creator);
                to8Var.getTextView().setSingleLine(true);
                to8Var.getTextView().setImeOptions(6);
                to8Var.o(lf2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                ni2 ni2Var = (ni2) view;
                boolean z7 = ni2Var.getTag() != null && ((Integer) ni2Var.getTag()).intValue() == i;
                ni2Var.setTag(Integer.valueOf(i));
                if (i != lf2Var.I0) {
                    if (i != lf2Var.K0) {
                        if (i != lf2Var.J0) {
                            if (i != lf2Var.C0) {
                                if (i != lf2Var.D0) {
                                    if (i != lf2Var.k0) {
                                        if (i != lf2Var.E0) {
                                            if (i != lf2Var.F0) {
                                                if (i != lf2Var.G0) {
                                                    if (i != lf2Var.H0) {
                                                        if (i != lf2Var.Q0) {
                                                            if (i != lf2Var.R0) {
                                                                if (i != lf2Var.S0) {
                                                                    if (i != lf2Var.V0) {
                                                                        if (i != lf2Var.W0) {
                                                                            if (i == lf2Var.X0) {
                                                                                ni2Var.e(fg6.M0(2131751278, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ni2Var.e(fg6.M0(2131751276, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ni2Var.e(fg6.M0(2131751269, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ni2Var.e(fg6.M0(2131751279, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ni2Var.e(fg6.M0(2131751277, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ni2Var.e(fg6.M0(2131751270, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ni2Var.e(fg6.M0(2131745279, null), "", (lf2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ni2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ni2Var.e(fg6.M0(2131745276, null), "", (lf2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ni2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ni2Var.e(fg6.M0(2131745282, null), "", (lf2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ni2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ni2Var.e(fg6.M0(2131745281, null), "", (lf2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ni2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ni2Var.e(fg6.M0(2131743284, null), "", (lf2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ni2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ni2Var.e(fg6.M0(2131745277, null), "", (lf2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ni2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ni2Var.e(fg6.M0(2131745280, null), "", (lf2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ni2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ni2Var.e(fg6.M0(2131745275, null), "", (lf2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ni2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = fg6.M0(2131743309, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var.P;
                        ni2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ni2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ni2Var.e(fg6.M0(2131745278, null), "", (lf2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ni2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((jrb) view).a(lf2Var.w, lf2Var.T, i3 == 0, false, new og2(this, (byte) 22));
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View qicVar;
        View vj5Var;
        int i2;
        nvb nvbVar;
        Context context = this.c;
        lf2 lf2Var = this.e;
        switch (i) {
            case 0:
                qicVar = new qic(context, null);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 1:
                qicVar = new atb(context);
                break;
            case 2:
            default:
                qicVar = new iub(context);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 3:
                vj5Var = new vj5(this.c, svb.L6, 21, 15, true, null);
                qwb.h(svb.d6, null, vj5Var);
                qicVar = vj5Var;
                break;
            case 4:
            case 9:
                qicVar = new nsb(context);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 5:
                qicVar = new xja(context, (to9) null);
                break;
            case 6:
                qicVar = new usb(null, context, false);
                qwb.h(svb.d6, null, qicVar);
                break;
            case 7:
                to8 to8Var = new to8(context, 0, null, null);
                qwb.h(svb.d6, null, to8Var);
                to8Var.c(new d7(this, (byte) 12));
                qicVar = to8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                lf2Var.d = frameLayout;
                int i3 = svb.a7;
                qwb.h(i3, null, frameLayout);
                lf2Var.e = new FrameLayout(context);
                ao aoVar = new ao(context, true, false, false);
                lf2Var.f = aoVar;
                aoVar.setTypeface(ul.o());
                lf2Var.f.setTextColor(-1);
                lf2Var.f.setTextSize(ul.M(14.0f));
                lf2Var.f.setGravity(17);
                ao aoVar2 = lf2Var.f;
                StringBuilder sb = new StringBuilder(fg6.M0(2131754452, null));
                sb.append(" ");
                sb.append(fg6.M0(lf2Var.L ? 2131754451 : 2131754450, null));
                aoVar2.setText(sb.toString());
                lf2Var.e.addView(lf2Var.f, n0f.e(-2, -2, 17));
                lf2Var.e.setBackground(jvb.f(svb.Di, 4.0f));
                lf2Var.e.setOnClickListener(new x91(this, (byte) 14));
                lf2Var.d.addView(lf2Var.e, n0f.d(-1, 48.0f, yt7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                lf2Var.d.setLayoutParams(new qe9(-1, -2));
                View view = new View(context);
                qwb.h(i3, null, view);
                lf2Var.d.setClipChildren(false);
                lf2Var.d.setClipToPadding(false);
                lf2Var.d.addView(view, n0f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                qicVar = lf2Var.d;
                break;
            case 10:
                ni2 ni2Var = new ni2(this.c, 4, 21, false, lf2Var.getResourceProvider());
                ni2Var.setPad(1);
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                ni2Var.setEnabled(true);
                qwb.h(svb.d6, null, ni2Var);
                qicVar = ni2Var;
                break;
            case 11:
                i2 = ((e) lf2Var).currentAccount;
                long j = -lf2Var.s;
                nvbVar = ((e) lf2Var).resourceProvider;
                vj5Var = new jrb(i2, j, nvbVar, this.c);
                qicVar = vj5Var;
                break;
        }
        return new md9(qicVar);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int b = ef9Var.b();
        lf2 lf2Var = this.e;
        if (b == lf2Var.v0) {
            lf2Var.r0(ef9Var.a);
        }
    }

    @Override // ie9
    public final void z(ef9 ef9Var) {
        int b = ef9Var.b();
        lf2 lf2Var = this.e;
        if (b != lf2Var.w0 || lf2Var.getParentActivity() == null) {
            return;
        }
        ul.v1(lf2Var.getParentActivity().getCurrentFocus());
    }
}
