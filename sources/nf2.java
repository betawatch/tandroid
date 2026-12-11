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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nf2 extends xe9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ of2 e;

    public nf2(of2 of2Var, Context context) {
        this.e = of2Var;
        if (of2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        TLRPC.Chat chat;
        int i = zf9Var.f;
        of2 of2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = of2Var.Q;
        int i2 = of2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = of2Var.O;
        if (!of2Var.x.creator || ((i2 != 0 && (i2 != 2 || !of2Var.L)) || i != 4 || zf9Var.b() != of2Var.f0)) {
            if (!of2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = zf9Var.b();
                if (b == of2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = of2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !of2Var.L) {
                        return false;
                    }
                    if (b == of2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !of2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == of2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == of2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == of2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == of2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == of2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == of2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == of2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == of2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == of2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == of2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == of2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == of2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == of2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == of2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == of2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == of2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == of2Var.o0) {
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

    @Override // df9
    public final int b() {
        return this.e.W;
    }

    @Override // df9
    public final long c(int i) {
        of2 of2Var = this.e;
        if (of2Var.E != 2) {
            return -1L;
        }
        if (i == of2Var.X) {
            return 1L;
        }
        if (i == of2Var.Y) {
            return 2L;
        }
        if (i == of2Var.Z) {
            return 3L;
        }
        if (i == of2Var.c0) {
            return 4L;
        }
        if (i == of2Var.d0) {
            return 5L;
        }
        if (i == of2Var.e0) {
            return 6L;
        }
        if (i == of2Var.f0) {
            return 7L;
        }
        if (i == of2Var.g0) {
            return 8L;
        }
        if (i == of2Var.h0) {
            return 9L;
        }
        if (i == of2Var.i0) {
            return 10L;
        }
        if (i == of2Var.p0) {
            return 11L;
        }
        if (i == of2Var.q0) {
            return 12L;
        }
        if (i == of2Var.r0) {
            return 13L;
        }
        if (i == of2Var.s0) {
            return 14L;
        }
        if (i == of2Var.t0) {
            return 15L;
        }
        if (i == of2Var.u0) {
            return 16L;
        }
        if (i == of2Var.v0) {
            return 17L;
        }
        if (i == of2Var.w0) {
            return 18L;
        }
        if (i == of2Var.x0) {
            return 19L;
        }
        if (i == of2Var.z0) {
            return 20L;
        }
        if (i == of2Var.C0) {
            return 21L;
        }
        if (i == of2Var.I0) {
            return 22L;
        }
        if (i == of2Var.J0) {
            return 23L;
        }
        if (i == of2Var.K0) {
            return 24L;
        }
        if (i == of2Var.L0) {
            return 25L;
        }
        if (i == of2Var.M0) {
            return 26L;
        }
        if (i == of2Var.N0) {
            return 27L;
        }
        if (i == of2Var.y0) {
            return 28L;
        }
        if (i == of2Var.n0) {
            return 29L;
        }
        if (i == of2Var.D0) {
            return 30L;
        }
        if (i == of2Var.F0) {
            return 31L;
        }
        if (i == of2Var.E0) {
            return 32L;
        }
        if (i == of2Var.G0) {
            return 33L;
        }
        if (i == of2Var.H0) {
            return 34L;
        }
        if (i == of2Var.A0) {
            return 35L;
        }
        if (i == of2Var.O0) {
            return 36L;
        }
        if (i == of2Var.Q0) {
            return 37L;
        }
        if (i == of2Var.R0) {
            return 38L;
        }
        if (i == of2Var.S0) {
            return 39L;
        }
        if (i == of2Var.T0) {
            return 40L;
        }
        if (i == of2Var.V0) {
            return 41L;
        }
        if (i == of2Var.W0) {
            return 42L;
        }
        if (i == of2Var.X0) {
            return 43L;
        }
        if (i == of2Var.a0) {
            return 44L;
        }
        if (i == of2Var.j0) {
            return 45L;
        }
        if (i == of2Var.k0) {
            return 46L;
        }
        if (i == of2Var.l0) {
            return 47L;
        }
        if (i == of2Var.m0) {
            return 48L;
        }
        if (i == of2Var.o0) {
            return 49L;
        }
        return i == of2Var.b0 ? 50L : 0L;
    }

    @Override // df9
    public final int d(int i) {
        of2 of2Var = this.e;
        if (i == of2Var.I0 || i == of2Var.K0 || i == of2Var.J0 || i == of2Var.C0 || i == of2Var.D0 || i == of2Var.F0 || i == of2Var.E0 || i == of2Var.H0 || i == of2Var.G0 || i == of2Var.k0 || i == of2Var.Q0 || i == of2Var.R0 || i == of2Var.S0 || i == of2Var.V0 || i == of2Var.W0 || i == of2Var.X0) {
            return 10;
        }
        if (i == of2Var.A0 || i == of2Var.O0 || i == of2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == of2Var.p0 || i == of2Var.r0 || i == of2Var.M0 || i == of2Var.t0) {
            return 5;
        }
        if (i == 2 || i == of2Var.v0) {
            return 3;
        }
        if (i == of2Var.Y || i == of2Var.Z || i == of2Var.a0 || i == of2Var.c0 || i == of2Var.d0 || i == of2Var.e0 || i == of2Var.g0 || i == of2Var.h0 || i == of2Var.i0 || i == of2Var.j0 || i == of2Var.z0 || i == of2Var.f0 || i == of2Var.L0 || i == of2Var.X || i == of2Var.n0 || i == of2Var.l0 || i == of2Var.o0 || i == of2Var.b0) {
            return 4;
        }
        if (i == of2Var.s0 || i == of2Var.x0 || i == of2Var.m0) {
            return 1;
        }
        if (i == of2Var.N0) {
            return 6;
        }
        if (i == of2Var.w0) {
            return 11;
        }
        return i == of2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        int i2;
        boolean z;
        of2 of2Var = this.e;
        boolean z2 = of2Var.V;
        boolean z3 = of2Var.G;
        boolean z4 = of2Var.F;
        TLRPC.User user = of2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = of2Var.O;
        int i3 = of2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = of2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = of2Var.Q;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        switch (i4) {
            case 0:
                ((zic) view).a(i3 == 2 ? jh6.L0(2131753143) : null, user);
                break;
            case 1:
                rtb rtbVar = (rtb) view;
                if (i != of2Var.m0) {
                    if (i != of2Var.s0) {
                        if (i == of2Var.x0) {
                            rtbVar.setText(i3 == 0 ? jh6.Z(2131751265, (rjc.D(user) && of2Var.x.creator) ? jh6.L0(2131752391) : jh6.L0(2131752489)) : jh6.Z(2131751235, rjc.r(user)));
                            break;
                        }
                    } else {
                        rtbVar.setText(jh6.L0(2131751284));
                        break;
                    }
                } else {
                    rtbVar.setText(jh6.L0(2131751268));
                    break;
                }
                break;
            case 2:
                avb avbVar = (avb) view;
                if (i != of2Var.q0) {
                    if (i == of2Var.u0) {
                        TextView textView = avbVar.getTextView();
                        int i5 = jwb.G6;
                        hxb.X(textView, i5, null);
                        avbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            avbVar.b(jh6.L0(2131751274), false);
                            break;
                        } else {
                            avbVar.b(jh6.L0(2131751281), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = avbVar.getTextView();
                    int i6 = jwb.p7;
                    hxb.X(textView2, i6, null);
                    avbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            avbVar.b(jh6.L0(2131743298), false);
                            break;
                        }
                    } else {
                        avbVar.b(jh6.L0(2131751264), false);
                        break;
                    }
                }
                break;
            case 3:
                yk5 yk5Var = (yk5) view;
                if (i != 2) {
                    if (i == of2Var.v0) {
                        yk5Var.setText(jh6.L0(2131751266));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            yk5Var.setText(jh6.L0(2131743297));
                            break;
                        }
                    } else {
                        yk5Var.setText(jh6.L0(2131751248));
                        break;
                    }
                } else {
                    yk5Var.setText(jh6.L0(2131752964));
                    break;
                }
                break;
            case 4:
            case 9:
                final etb etbVar = (etb) view;
                boolean z5 = i3 != 2 || of2Var.L;
                TLRPC.Chat chat = of2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == of2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = of2Var.P;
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
                    etbVar.d(jh6.M0(2131743264, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    etbVar.a(new Runnable(this) { // from class: mf2
                        public final /* synthetic */ nf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            etb etbVar2 = etbVar;
                            nf2 nf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    of2 of2Var2 = nf2Var.e;
                                    if (etbVar2.isEnabled()) {
                                        if (!of2Var2.c0()) {
                                            boolean z7 = etbVar2.d.h;
                                            etbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = of2Var2.P;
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
                                            am.Y3(of2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(of2Var2.getParentActivity());
                                            String M0 = jh6.M0(2131743293, null);
                                            ce ceVar = alertDialog$Builder.a;
                                            ceVar.S = M0;
                                            ceVar.U = jh6.M0(2131743291, null);
                                            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                            ceVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (etbVar2.isEnabled()) {
                                        boolean z8 = etbVar2.d.h;
                                        etbVar2.setChecked(z8);
                                        of2 of2Var3 = nf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = of2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        am.Y3(of2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (etbVar2.isEnabled()) {
                                        boolean z10 = etbVar2.d.h;
                                        etbVar2.setChecked(z10);
                                        of2 of2Var4 = nf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = of2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        am.Y3(of2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, kq1.p(i7, "/10"), !of2Var.B0);
                    etbVar.setIcon(of2Var.c0() ? R.drawable.permission_locked : 0);
                } else if (i == of2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    etbVar.d(jh6.M0(2131752348, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    etbVar.a(new Runnable(this) { // from class: mf2
                        public final /* synthetic */ nf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            etb etbVar2 = etbVar;
                            nf2 nf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    of2 of2Var2 = nf2Var.e;
                                    if (etbVar2.isEnabled()) {
                                        if (!of2Var2.c0()) {
                                            boolean z7 = etbVar2.d.h;
                                            etbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = of2Var2.P;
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
                                            am.Y3(of2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(of2Var2.getParentActivity());
                                            String M0 = jh6.M0(2131743293, null);
                                            ce ceVar = alertDialog$Builder.a;
                                            ceVar.S = M0;
                                            ceVar.U = jh6.M0(2131743291, null);
                                            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                            ceVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (etbVar2.isEnabled()) {
                                        boolean z8 = etbVar2.d.h;
                                        etbVar2.setChecked(z8);
                                        of2 of2Var3 = nf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = of2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        am.Y3(of2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (etbVar2.isEnabled()) {
                                        boolean z10 = etbVar2.d.h;
                                        etbVar2.setChecked(z10);
                                        of2 of2Var4 = nf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = of2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        am.Y3(of2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, kq1.p(i9, "/3"), !of2Var.P0);
                } else if (i == of2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    etbVar.d(jh6.L0(2131752347), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    etbVar.a(new Runnable(this) { // from class: mf2
                        public final /* synthetic */ nf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            etb etbVar2 = etbVar;
                            nf2 nf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    of2 of2Var2 = nf2Var.e;
                                    if (etbVar2.isEnabled()) {
                                        if (!of2Var2.c0()) {
                                            boolean z7 = etbVar2.d.h;
                                            etbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = of2Var2.P;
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
                                            am.Y3(of2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(of2Var2.getParentActivity());
                                            String M0 = jh6.M0(2131743293, null);
                                            ce ceVar = alertDialog$Builder.a;
                                            ceVar.S = M0;
                                            ceVar.U = jh6.M0(2131743291, null);
                                            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                            ceVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (etbVar2.isEnabled()) {
                                        boolean z8 = etbVar2.d.h;
                                        etbVar2.setChecked(z8);
                                        of2 of2Var3 = nf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = of2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        am.Y3(of2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (etbVar2.isEnabled()) {
                                        boolean z10 = etbVar2.d.h;
                                        etbVar2.setChecked(z10);
                                        of2 of2Var4 = nf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = of2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        am.Y3(of2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, kq1.p(i11, "/3"), !of2Var.U0);
                } else if (i == of2Var.X) {
                    etbVar.c(jh6.L0(2131748423), of2Var.L, true);
                    etbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == of2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            etbVar.c(jh6.L0(2131751926), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            etbVar.c(jh6.L0(2131751283), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            etbVar.c(jh6.L0(2131751282), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            etbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == of2Var.z0) {
                            etbVar.setEnabled((of2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        etbVar.c(jh6.L0(z3 ? 2131751926 : 2131743290), (of2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, of2Var.n0 != -1);
                        etbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == of2Var.Z) {
                    etbVar.c(jh6.L0(2131751271), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.b0) {
                    if (rjc.v(user)) {
                        etbVar.c(jh6.L0(z4 ? 2131751286 : 2131751285), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        etbVar.c(jh6.L0(2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.a0) {
                    etbVar.c(jh6.L0(2131751273), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.c0) {
                    etbVar.c(jh6.L0(2131751278), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.d0) {
                    if (z4) {
                        etbVar.c(jh6.L0(2131751280), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        etbVar.c(jh6.L0(2131751275), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.e0) {
                    etbVar.c(jh6.L0(2131751290), z5 && tL_chatAdminRights2.add_admins, (of2Var.g0 != -1 && z4) || of2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.f0) {
                    etbVar.c(jh6.L0(2131751262), z5 && tL_chatAdminRights2.anonymous, of2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.l0) {
                    String L0 = jh6.L0(2131751269);
                    TLRPC.ChatFull chatFull = of2Var.y;
                    if (chatFull != null && user != null) {
                        if ((of2Var.r ? of2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            etbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                etbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    etbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.g0) {
                    etbVar.c(jh6.L0(z3 ? 2131751927 : 2131751287), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.o0) {
                    etbVar.c(jh6.L0(2131751925), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.L0) {
                    etbVar.c(jh6.L0(2131744477), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        etbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == of2Var.n0) {
                    if (i3 == 0) {
                        etbVar.c(jh6.L0(2131748419), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        etbVar.c(jh6.L0(2131751659), (of2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        etbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            etbVar.c(jh6.L0(2131748419), z5 && tL_chatAdminRights2.manage_topics, z2);
                            etbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == of2Var.h0) {
                    if (i3 == 0) {
                        if (ve2.P(3, chat)) {
                            etbVar.c(jh6.L0(2131751289), tL_chatAdminRights2.invite_users, true);
                        } else {
                            etbVar.c(jh6.L0(2131751288), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        etbVar.c(jh6.L0(2131743285), (of2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        etbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            etbVar.c(jh6.L0(2131751288), z5 && tL_chatAdminRights2.invite_users, true);
                            etbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == of2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        etbVar.c(jh6.L0(2131751272), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            etbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        etbVar.c(jh6.L0(2131743266), (of2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        etbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == of2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        etbVar.c(jh6.L0(2131751276), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            etbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        etbVar.c(jh6.L0(2131743287), (of2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        etbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == of2Var.z0) {
                    etbVar.c(jh6.L0(2131743265), (of2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    etbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                mka mkaVar = (mka) view;
                if (i3 != 2 || (i != of2Var.p0 && i != of2Var.x0)) {
                    mkaVar.setAlpha(1.0f);
                    break;
                } else {
                    mkaVar.setAlpha(of2Var.K);
                    break;
                }
                break;
            case 6:
                ltb ltbVar = (ltb) view;
                if (i == of2Var.N0) {
                    int i12 = of2Var.P.until_date;
                    ltbVar.c(jh6.M0(2131743288, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? jh6.M0(2131743258, null) : jh6.v(of2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                qp8 qp8Var = (qp8) view;
                String M0 = (rjc.D(user) && of2Var.x.creator) ? jh6.M0(2131752391, null) : jh6.M0(2131752489, null);
                this.d = true;
                qp8Var.getTextView().setEnabled(of2Var.J || of2Var.x.creator);
                qp8Var.getTextView().setSingleLine(true);
                qp8Var.getTextView().setImeOptions(6);
                qp8Var.o(of2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                ri2 ri2Var = (ri2) view;
                boolean z7 = ri2Var.getTag() != null && ((Integer) ri2Var.getTag()).intValue() == i;
                ri2Var.setTag(Integer.valueOf(i));
                if (i != of2Var.I0) {
                    if (i != of2Var.K0) {
                        if (i != of2Var.J0) {
                            if (i != of2Var.C0) {
                                if (i != of2Var.D0) {
                                    if (i != of2Var.k0) {
                                        if (i != of2Var.E0) {
                                            if (i != of2Var.F0) {
                                                if (i != of2Var.G0) {
                                                    if (i != of2Var.H0) {
                                                        if (i != of2Var.Q0) {
                                                            if (i != of2Var.R0) {
                                                                if (i != of2Var.S0) {
                                                                    if (i != of2Var.V0) {
                                                                        if (i != of2Var.W0) {
                                                                            if (i == of2Var.X0) {
                                                                                ri2Var.e(jh6.M0(2131751279, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ri2Var.e(jh6.M0(2131751277, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ri2Var.e(jh6.M0(2131751270, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ri2Var.e(jh6.M0(2131751280, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ri2Var.e(jh6.M0(2131751278, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ri2Var.e(jh6.M0(2131751271, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ri2Var.e(jh6.M0(2131745256, null), "", (of2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ri2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ri2Var.e(jh6.M0(2131745253, null), "", (of2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ri2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ri2Var.e(jh6.M0(2131745259, null), "", (of2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ri2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ri2Var.e(jh6.M0(2131745258, null), "", (of2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ri2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ri2Var.e(jh6.M0(2131743261, null), "", (of2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ri2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ri2Var.e(jh6.M0(2131745254, null), "", (of2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ri2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ri2Var.e(jh6.M0(2131745257, null), "", (of2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ri2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ri2Var.e(jh6.M0(2131745252, null), "", (of2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ri2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = jh6.M0(2131743286, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = of2Var.P;
                        ri2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ri2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ri2Var.e(jh6.M0(2131745255, null), "", (of2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ri2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((asb) view).a(of2Var.w, of2Var.T, i3 == 0, false, new rg2(this, (byte) 22));
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View zicVar;
        View yk5Var;
        int i2;
        ewb ewbVar;
        Context context = this.c;
        of2 of2Var = this.e;
        switch (i) {
            case 0:
                zicVar = new zic(context, null);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 1:
                zicVar = new rtb(context);
                break;
            case 2:
            default:
                zicVar = new avb(context);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 3:
                yk5Var = new yk5(this.c, jwb.L6, 21, 15, true, null);
                hxb.h(jwb.d6, null, yk5Var);
                zicVar = yk5Var;
                break;
            case 4:
            case 9:
                zicVar = new etb(context);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 5:
                zicVar = new mka(context, (gp9) null);
                break;
            case 6:
                zicVar = new ltb(null, context, false);
                hxb.h(jwb.d6, null, zicVar);
                break;
            case 7:
                qp8 qp8Var = new qp8(context, 0, null, null);
                hxb.h(jwb.d6, null, qp8Var);
                qp8Var.c(new d7(this, (byte) 11));
                zicVar = qp8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                of2Var.d = frameLayout;
                int i3 = jwb.a7;
                hxb.h(i3, null, frameLayout);
                of2Var.e = new FrameLayout(context);
                io ioVar = new io(context, true, false, false);
                of2Var.f = ioVar;
                ioVar.setTypeface(am.o());
                of2Var.f.setTextColor(-1);
                of2Var.f.setTextSize(am.M(14.0f));
                of2Var.f.setGravity(17);
                io ioVar2 = of2Var.f;
                StringBuilder sb = new StringBuilder(jh6.M0(2131754452, null));
                sb.append(" ");
                sb.append(jh6.M0(of2Var.L ? 2131754451 : 2131754450, null));
                ioVar2.setText(sb.toString());
                of2Var.e.addView(of2Var.f, b1f.e(-2, -2, 17));
                of2Var.e.setBackground(awb.f(jwb.Di, 4.0f));
                of2Var.e.setOnClickListener(new u81(this, (byte) 15));
                of2Var.d.addView(of2Var.e, b1f.d(-1, 48.0f, ru7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                of2Var.d.setLayoutParams(new lf9(-1, -2));
                View view = new View(context);
                hxb.h(i3, null, view);
                of2Var.d.setClipChildren(false);
                of2Var.d.setClipToPadding(false);
                of2Var.d.addView(view, b1f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                zicVar = of2Var.d;
                break;
            case 10:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, of2Var.getResourceProvider());
                ri2Var.setPad(1);
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                ri2Var.setEnabled(true);
                hxb.h(jwb.d6, null, ri2Var);
                zicVar = ri2Var;
                break;
            case 11:
                i2 = ((e) of2Var).currentAccount;
                long j = -of2Var.s;
                ewbVar = ((e) of2Var).resourceProvider;
                yk5Var = new asb(i2, j, ewbVar, this.c);
                zicVar = yk5Var;
                break;
        }
        return new ie9(zicVar);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int b = zf9Var.b();
        of2 of2Var = this.e;
        if (b == of2Var.v0) {
            of2Var.s0(zf9Var.a);
        }
    }

    @Override // df9
    public final void z(zf9 zf9Var) {
        int b = zf9Var.b();
        of2 of2Var = this.e;
        if (b != of2Var.w0 || of2Var.getParentActivity() == null) {
            return;
        }
        am.w1(of2Var.getParentActivity().getCurrentFocus());
    }
}
