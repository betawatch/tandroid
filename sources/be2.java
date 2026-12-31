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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class be2 extends qb9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ ce2 e;

    public be2(ce2 ce2Var, Context context) {
        this.e = ce2Var;
        if (ce2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        iqb iqbVar;
        int i = rc9Var.f;
        ce2 ce2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = ce2Var.T;
        int i2 = ce2Var.H;
        jqb jqbVar = ce2Var.R;
        if (!ce2Var.x.creator || ((i2 != 0 && (i2 != 2 || !ce2Var.O)) || i != 4 || rc9Var.b() != ce2Var.i0)) {
            if (!ce2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = rc9Var.b();
                if (b == ce2Var.a0) {
                    if (!jqbVar.add_admins && ((iqbVar = ce2Var.x) == null || !iqbVar.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !ce2Var.O) {
                        return false;
                    }
                    if (b == ce2Var.b0) {
                        if (!jqbVar.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !ce2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == ce2Var.c0) {
                            return jqbVar.post_messages;
                        }
                        if (b == ce2Var.d0) {
                            return jqbVar.manage_direct_messages;
                        }
                        if (b == ce2Var.e0) {
                            return jqbVar.manage_welcome_messages;
                        }
                        if (b == ce2Var.f0) {
                            return jqbVar.edit_messages;
                        }
                        if (b == ce2Var.g0) {
                            return jqbVar.delete_messages;
                        }
                        if (b == ce2Var.O0) {
                            return jqbVar.manage_call;
                        }
                        if (b == ce2Var.h0) {
                            return jqbVar.add_admins;
                        }
                        if (b == ce2Var.i0) {
                            return jqbVar.anonymous;
                        }
                        if (b == ce2Var.j0) {
                            return jqbVar.ban_users;
                        }
                        if (b == ce2Var.k0) {
                            return jqbVar.invite_users;
                        }
                        if (b == ce2Var.l0) {
                            if (!jqbVar.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == ce2Var.m0) {
                                return jqbVar.manage_ranks;
                            }
                            if (b == ce2Var.q0) {
                                return jqbVar.manage_topics;
                            }
                            if (b == ce2Var.Y0) {
                                return jqbVar.post_stories;
                            }
                            if (b == ce2Var.Z0) {
                                return jqbVar.edit_stories;
                            }
                            if (b == ce2Var.a1) {
                                return jqbVar.delete_stories;
                            }
                            if (b == ce2Var.r0) {
                                return jqbVar.manage_linked_peers;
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

    @Override // vb9
    public final int b() {
        return this.e.Z;
    }

    @Override // vb9
    public final long c(int i) {
        ce2 ce2Var = this.e;
        if (ce2Var.H != 2) {
            return -1L;
        }
        if (i == ce2Var.a0) {
            return 1L;
        }
        if (i == ce2Var.b0) {
            return 2L;
        }
        if (i == ce2Var.c0) {
            return 3L;
        }
        if (i == ce2Var.f0) {
            return 4L;
        }
        if (i == ce2Var.g0) {
            return 5L;
        }
        if (i == ce2Var.h0) {
            return 6L;
        }
        if (i == ce2Var.i0) {
            return 7L;
        }
        if (i == ce2Var.j0) {
            return 8L;
        }
        if (i == ce2Var.k0) {
            return 9L;
        }
        if (i == ce2Var.l0) {
            return 10L;
        }
        if (i == ce2Var.s0) {
            return 11L;
        }
        if (i == ce2Var.t0) {
            return 12L;
        }
        if (i == ce2Var.u0) {
            return 13L;
        }
        if (i == ce2Var.v0) {
            return 14L;
        }
        if (i == ce2Var.w0) {
            return 15L;
        }
        if (i == ce2Var.x0) {
            return 16L;
        }
        if (i == ce2Var.y0) {
            return 17L;
        }
        if (i == ce2Var.z0) {
            return 18L;
        }
        if (i == ce2Var.A0) {
            return 19L;
        }
        if (i == ce2Var.C0) {
            return 20L;
        }
        if (i == ce2Var.F0) {
            return 21L;
        }
        if (i == ce2Var.L0) {
            return 22L;
        }
        if (i == ce2Var.M0) {
            return 23L;
        }
        if (i == ce2Var.N0) {
            return 24L;
        }
        if (i == ce2Var.O0) {
            return 25L;
        }
        if (i == ce2Var.P0) {
            return 26L;
        }
        if (i == ce2Var.Q0) {
            return 27L;
        }
        if (i == ce2Var.B0) {
            return 28L;
        }
        if (i == ce2Var.q0) {
            return 29L;
        }
        if (i == ce2Var.G0) {
            return 30L;
        }
        if (i == ce2Var.I0) {
            return 31L;
        }
        if (i == ce2Var.H0) {
            return 32L;
        }
        if (i == ce2Var.J0) {
            return 33L;
        }
        if (i == ce2Var.K0) {
            return 34L;
        }
        if (i == ce2Var.D0) {
            return 35L;
        }
        if (i == ce2Var.R0) {
            return 36L;
        }
        if (i == ce2Var.T0) {
            return 37L;
        }
        if (i == ce2Var.U0) {
            return 38L;
        }
        if (i == ce2Var.V0) {
            return 39L;
        }
        if (i == ce2Var.W0) {
            return 40L;
        }
        if (i == ce2Var.Y0) {
            return 41L;
        }
        if (i == ce2Var.Z0) {
            return 42L;
        }
        if (i == ce2Var.a1) {
            return 43L;
        }
        if (i == ce2Var.d0) {
            return 44L;
        }
        if (i == ce2Var.m0) {
            return 45L;
        }
        if (i == ce2Var.n0) {
            return 46L;
        }
        if (i == ce2Var.o0) {
            return 47L;
        }
        if (i == ce2Var.p0) {
            return 48L;
        }
        if (i == ce2Var.r0) {
            return 49L;
        }
        return i == ce2Var.e0 ? 50L : 0L;
    }

    @Override // vb9
    public final int d(int i) {
        ce2 ce2Var = this.e;
        if (i == ce2Var.L0 || i == ce2Var.N0 || i == ce2Var.M0 || i == ce2Var.F0 || i == ce2Var.G0 || i == ce2Var.I0 || i == ce2Var.H0 || i == ce2Var.K0 || i == ce2Var.J0 || i == ce2Var.n0 || i == ce2Var.T0 || i == ce2Var.U0 || i == ce2Var.V0 || i == ce2Var.Y0 || i == ce2Var.Z0 || i == ce2Var.a1) {
            return 10;
        }
        if (i == ce2Var.D0 || i == ce2Var.R0 || i == ce2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == ce2Var.s0 || i == ce2Var.u0 || i == ce2Var.P0 || i == ce2Var.w0) {
            return 5;
        }
        if (i == 2 || i == ce2Var.y0) {
            return 3;
        }
        if (i == ce2Var.b0 || i == ce2Var.c0 || i == ce2Var.d0 || i == ce2Var.f0 || i == ce2Var.g0 || i == ce2Var.h0 || i == ce2Var.j0 || i == ce2Var.k0 || i == ce2Var.l0 || i == ce2Var.m0 || i == ce2Var.C0 || i == ce2Var.i0 || i == ce2Var.O0 || i == ce2Var.a0 || i == ce2Var.q0 || i == ce2Var.o0 || i == ce2Var.r0 || i == ce2Var.e0) {
            return 4;
        }
        if (i == ce2Var.v0 || i == ce2Var.A0 || i == ce2Var.p0) {
            return 1;
        }
        if (i == ce2Var.Q0) {
            return 6;
        }
        if (i == ce2Var.z0) {
            return 11;
        }
        return i == ce2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        int i2;
        boolean z;
        ce2 ce2Var = this.e;
        boolean z2 = ce2Var.Y;
        boolean z3 = ce2Var.J;
        boolean z4 = ce2Var.I;
        s8d s8dVar = ce2Var.w;
        jqb jqbVar = ce2Var.R;
        int i3 = ce2Var.H;
        jqb jqbVar2 = ce2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = ce2Var.T;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        switch (i4) {
            case 0:
                ((vhf) view).a(i3 == 2 ? rf6.L0(2131753111) : null, s8dVar);
                break;
            case 1:
                hse hseVar = (hse) view;
                if (i != ce2Var.p0) {
                    if (i != ce2Var.v0) {
                        if (i == ce2Var.A0) {
                            hseVar.setText(i3 == 0 ? rf6.Z(2131751229, (iif.D(s8dVar) && ce2Var.x.creator) ? rf6.L0(2131752356) : rf6.L0(2131752457)) : rf6.Z(2131751199, iif.r(s8dVar)));
                            break;
                        }
                    } else {
                        hseVar.setText(rf6.L0(2131751248));
                        break;
                    }
                } else {
                    hseVar.setText(rf6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                pte pteVar = (pte) view;
                if (i != ce2Var.t0) {
                    if (i == ce2Var.x0) {
                        TextView textView = pteVar.getTextView();
                        int i5 = ave.A6;
                        bwe.X(textView, i5, null);
                        pteVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            pteVar.b(rf6.L0(2131751238), false);
                            break;
                        } else {
                            pteVar.b(rf6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = pteVar.getTextView();
                    int i6 = ave.j7;
                    bwe.X(textView2, i6, null);
                    pteVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            pteVar.b(rf6.L0(2131743137), false);
                            break;
                        }
                    } else {
                        pteVar.b(rf6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                xi5 xi5Var = (xi5) view;
                if (i != 2) {
                    if (i == ce2Var.y0) {
                        xi5Var.setText(rf6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (s8dVar == null || !s8dVar.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            xi5Var.setText(rf6.L0(2131743136));
                            break;
                        }
                    } else {
                        xi5Var.setText(rf6.L0(2131751212));
                        break;
                    }
                } else {
                    xi5Var.setText(rf6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final ure ureVar = (ure) view;
                boolean z5 = i3 != 2 || ce2Var.O;
                iqb iqbVar = ce2Var.x;
                boolean z6 = iqbVar != null && iqbVar.creator;
                if (i == ce2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ce2Var.S;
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
                    ureVar.d(rf6.M0(2131743103, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    ureVar.a(new Runnable(this) { // from class: ae2
                        public final /* synthetic */ be2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            ure ureVar2 = ureVar;
                            be2 be2Var = this.b;
                            switch (b2) {
                                case 0:
                                    ce2 ce2Var2 = be2Var.e;
                                    if (ureVar2.isEnabled()) {
                                        if (!ce2Var2.i0()) {
                                            boolean z7 = ureVar2.d.h;
                                            ureVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ce2Var2.S;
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
                                            pm.a4(ce2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ce2Var2.getParentActivity());
                                            String M0 = rf6.M0(2131743132, null);
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.V = M0;
                                            bfVar.X = rf6.M0(2131743130, null);
                                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                            bfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (ureVar2.isEnabled()) {
                                        boolean z8 = ureVar2.d.h;
                                        ureVar2.setChecked(z8);
                                        ce2 ce2Var3 = be2Var.e;
                                        jqb jqbVar3 = ce2Var3.Q;
                                        boolean z9 = !z8;
                                        jqbVar3.post_messages = z9;
                                        jqbVar3.edit_messages = z9;
                                        jqbVar3.delete_messages = z9;
                                        pm.a4(ce2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (ureVar2.isEnabled()) {
                                        boolean z10 = ureVar2.d.h;
                                        ureVar2.setChecked(z10);
                                        ce2 ce2Var4 = be2Var.e;
                                        jqb jqbVar4 = ce2Var4.Q;
                                        boolean z11 = !z10;
                                        jqbVar4.post_stories = z11;
                                        jqbVar4.edit_stories = z11;
                                        jqbVar4.delete_stories = z11;
                                        pm.a4(ce2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, vp1.o(i7, "/10"), !ce2Var.E0);
                    ureVar.setIcon(ce2Var.i0() ? R.drawable.permission_locked : 0);
                } else if (i == ce2Var.R0) {
                    ?? r4 = jqbVar2.post_messages;
                    int i8 = r4;
                    if (jqbVar2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (jqbVar2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    ureVar.d(rf6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    ureVar.a(new Runnable(this) { // from class: ae2
                        public final /* synthetic */ be2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            ure ureVar2 = ureVar;
                            be2 be2Var = this.b;
                            switch (b22) {
                                case 0:
                                    ce2 ce2Var2 = be2Var.e;
                                    if (ureVar2.isEnabled()) {
                                        if (!ce2Var2.i0()) {
                                            boolean z7 = ureVar2.d.h;
                                            ureVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ce2Var2.S;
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
                                            pm.a4(ce2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ce2Var2.getParentActivity());
                                            String M0 = rf6.M0(2131743132, null);
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.V = M0;
                                            bfVar.X = rf6.M0(2131743130, null);
                                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                            bfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (ureVar2.isEnabled()) {
                                        boolean z8 = ureVar2.d.h;
                                        ureVar2.setChecked(z8);
                                        ce2 ce2Var3 = be2Var.e;
                                        jqb jqbVar3 = ce2Var3.Q;
                                        boolean z9 = !z8;
                                        jqbVar3.post_messages = z9;
                                        jqbVar3.edit_messages = z9;
                                        jqbVar3.delete_messages = z9;
                                        pm.a4(ce2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (ureVar2.isEnabled()) {
                                        boolean z10 = ureVar2.d.h;
                                        ureVar2.setChecked(z10);
                                        ce2 ce2Var4 = be2Var.e;
                                        jqb jqbVar4 = ce2Var4.Q;
                                        boolean z11 = !z10;
                                        jqbVar4.post_stories = z11;
                                        jqbVar4.edit_stories = z11;
                                        jqbVar4.delete_stories = z11;
                                        pm.a4(ce2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, vp1.o(i9, "/3"), !ce2Var.S0);
                } else if (i == ce2Var.W0) {
                    ?? r42 = jqbVar2.post_stories;
                    int i10 = r42;
                    if (jqbVar2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (jqbVar2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    ureVar.d(rf6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    ureVar.a(new Runnable(this) { // from class: ae2
                        public final /* synthetic */ be2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            ure ureVar2 = ureVar;
                            be2 be2Var = this.b;
                            switch (b22) {
                                case 0:
                                    ce2 ce2Var2 = be2Var.e;
                                    if (ureVar2.isEnabled()) {
                                        if (!ce2Var2.i0()) {
                                            boolean z7 = ureVar2.d.h;
                                            ureVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ce2Var2.S;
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
                                            pm.a4(ce2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ce2Var2.getParentActivity());
                                            String M0 = rf6.M0(2131743132, null);
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.V = M0;
                                            bfVar.X = rf6.M0(2131743130, null);
                                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                            bfVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (ureVar2.isEnabled()) {
                                        boolean z8 = ureVar2.d.h;
                                        ureVar2.setChecked(z8);
                                        ce2 ce2Var3 = be2Var.e;
                                        jqb jqbVar3 = ce2Var3.Q;
                                        boolean z9 = !z8;
                                        jqbVar3.post_messages = z9;
                                        jqbVar3.edit_messages = z9;
                                        jqbVar3.delete_messages = z9;
                                        pm.a4(ce2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (ureVar2.isEnabled()) {
                                        boolean z10 = ureVar2.d.h;
                                        ureVar2.setChecked(z10);
                                        ce2 ce2Var4 = be2Var.e;
                                        jqb jqbVar4 = ce2Var4.Q;
                                        boolean z11 = !z10;
                                        jqbVar4.post_stories = z11;
                                        jqbVar4.edit_stories = z11;
                                        jqbVar4.delete_stories = z11;
                                        pm.a4(ce2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, vp1.o(i11, "/3"), !ce2Var.X0);
                } else if (i == ce2Var.a0) {
                    ureVar.c(rf6.L0(2131748302), ce2Var.O, true);
                    ureVar.setIcon((jqbVar.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == ce2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            ureVar.c(rf6.L0(2131751890), z5 && jqbVar2.change_info, true);
                        } else if (z4) {
                            ureVar.c(rf6.L0(2131751247), z5 && jqbVar2.change_info, true);
                        } else {
                            ureVar.c(rf6.L0(2131751246), (z5 && jqbVar2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            ureVar.setIcon((jqbVar.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == ce2Var.C0) {
                            ureVar.setEnabled((ce2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        ureVar.c(rf6.L0(z3 ? 2131751890 : 2131743129), (ce2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, ce2Var.q0 != -1);
                        ureVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == ce2Var.c0) {
                    ureVar.c(rf6.L0(2131751235), z5 && jqbVar2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.e0) {
                    if (iif.v(s8dVar)) {
                        ureVar.c(rf6.L0(z4 ? 2131751250 : 2131751249), z5 && jqbVar2.manage_welcome_messages, true);
                    } else {
                        ureVar.c(rf6.L0(2131751213), z5 && jqbVar2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.d0) {
                    ureVar.c(rf6.L0(2131751237), z5 && jqbVar2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.f0) {
                    ureVar.c(rf6.L0(2131751242), z5 && jqbVar2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.g0) {
                    if (z4) {
                        ureVar.c(rf6.L0(2131751244), z5 && jqbVar2.delete_messages, true);
                    } else {
                        ureVar.c(rf6.L0(2131751239), z5 && jqbVar2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.h0) {
                    ureVar.c(rf6.L0(2131751254), z5 && jqbVar2.add_admins, (ce2Var.j0 != -1 && z4) || ce2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.i0) {
                    ureVar.c(rf6.L0(2131751226), z5 && jqbVar2.anonymous, ce2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.o0) {
                    String L0 = rf6.L0(2131751233);
                    lqb lqbVar = ce2Var.y;
                    if (lqbVar != null && s8dVar != null) {
                        if ((ce2Var.r ? ce2Var.n : lqbVar.guard_bot_id) == s8dVar.id) {
                            z = true;
                            ureVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                ureVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    ureVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.j0) {
                    ureVar.c(rf6.L0(z3 ? 2131751891 : 2131751251), z5 && jqbVar2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.r0) {
                    ureVar.c(rf6.L0(2131751889), z5 && jqbVar2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.O0) {
                    ureVar.c(rf6.L0(2131744319), z5 && jqbVar2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        ureVar.setIcon((jqbVar.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ce2Var.q0) {
                    if (i3 == 0) {
                        ureVar.c(rf6.L0(2131748298), z5 && jqbVar2.manage_topics, z2);
                    } else if (i3 == 1) {
                        ureVar.c(rf6.L0(2131751623), (ce2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        ureVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            ureVar.c(rf6.L0(2131748298), z5 && jqbVar2.manage_topics, z2);
                            ureVar.setIcon((jqbVar.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == ce2Var.k0) {
                    if (i3 == 0) {
                        if (gd2.P(3, iqbVar)) {
                            ureVar.c(rf6.L0(2131751253), jqbVar2.invite_users, true);
                        } else {
                            ureVar.c(rf6.L0(2131751252), jqbVar2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        ureVar.c(rf6.L0(2131743124), (ce2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        ureVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            ureVar.c(rf6.L0(2131751252), z5 && jqbVar2.invite_users, true);
                            ureVar.setIcon((jqbVar.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == ce2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        ureVar.c(rf6.L0(2131751236), (z5 && jqbVar2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            ureVar.setIcon((jqbVar.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        ureVar.c(rf6.L0(2131743105), (ce2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        ureVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == ce2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        ureVar.c(rf6.L0(2131751240), z5 && jqbVar2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            ureVar.setIcon((jqbVar.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        ureVar.c(rf6.L0(2131743126), (ce2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        ureVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == ce2Var.C0) {
                    ureVar.c(rf6.L0(2131743104), (ce2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    ureVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                iga igaVar = (iga) view;
                if (i3 != 2 || (i != ce2Var.s0 && i != ce2Var.A0)) {
                    igaVar.setAlpha(1.0f);
                    break;
                } else {
                    igaVar.setAlpha(ce2Var.N);
                    break;
                }
                break;
            case 6:
                bse bseVar = (bse) view;
                if (i == ce2Var.Q0) {
                    int i12 = ce2Var.S.until_date;
                    bseVar.c(rf6.M0(2131743127, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? rf6.M0(2131743097, null) : rf6.v(ce2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                in8 in8Var = (in8) view;
                String M0 = (iif.D(s8dVar) && ce2Var.x.creator) ? rf6.M0(2131752356, null) : rf6.M0(2131752457, null);
                this.d = true;
                in8Var.getTextView().setEnabled(ce2Var.M || ce2Var.x.creator);
                in8Var.getTextView().setSingleLine(true);
                in8Var.getTextView().setImeOptions(6);
                in8Var.o(ce2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                bh2 bh2Var = (bh2) view;
                boolean z7 = bh2Var.getTag() != null && ((Integer) bh2Var.getTag()).intValue() == i;
                bh2Var.setTag(Integer.valueOf(i));
                if (i != ce2Var.L0) {
                    if (i != ce2Var.N0) {
                        if (i != ce2Var.M0) {
                            if (i != ce2Var.F0) {
                                if (i != ce2Var.G0) {
                                    if (i != ce2Var.n0) {
                                        if (i != ce2Var.H0) {
                                            if (i != ce2Var.I0) {
                                                if (i != ce2Var.J0) {
                                                    if (i != ce2Var.K0) {
                                                        if (i != ce2Var.T0) {
                                                            if (i != ce2Var.U0) {
                                                                if (i != ce2Var.V0) {
                                                                    if (i != ce2Var.Y0) {
                                                                        if (i != ce2Var.Z0) {
                                                                            if (i == ce2Var.a1) {
                                                                                bh2Var.e(rf6.M0(2131751243, null), "", jqbVar2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            bh2Var.e(rf6.M0(2131751241, null), "", jqbVar2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        bh2Var.e(rf6.M0(2131751234, null), "", jqbVar2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    bh2Var.e(rf6.M0(2131751244, null), "", jqbVar2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                bh2Var.e(rf6.M0(2131751242, null), "", jqbVar2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            bh2Var.e(rf6.M0(2131751235, null), "", jqbVar2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        bh2Var.e(rf6.M0(2131745129, null), "", (ce2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        bh2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    bh2Var.e(rf6.M0(2131745126, null), "", (ce2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    bh2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                bh2Var.e(rf6.M0(2131745132, null), "", (ce2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                bh2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            bh2Var.e(rf6.M0(2131745131, null), "", (ce2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            bh2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        bh2Var.e(rf6.M0(2131743100, null), "", (ce2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        bh2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    bh2Var.e(rf6.M0(2131745127, null), "", (ce2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    bh2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                bh2Var.e(rf6.M0(2131745130, null), "", (ce2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                bh2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            bh2Var.e(rf6.M0(2131745125, null), "", (ce2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            bh2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = rf6.M0(2131743125, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ce2Var.S;
                        bh2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        bh2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    bh2Var.e(rf6.M0(2131745128, null), "", (ce2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    bh2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((sqe) view).a(ce2Var.w, ce2Var.W, i3 == 0, false, new af2(this, (byte) 22));
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View vhfVar;
        View xi5Var;
        int i2;
        wue wueVar;
        Context context = this.c;
        ce2 ce2Var = this.e;
        switch (i) {
            case 0:
                vhfVar = new vhf(context, null);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 1:
                vhfVar = new hse(context);
                break;
            case 2:
            default:
                vhfVar = new pte(context);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 3:
                xi5Var = new xi5(this.c, ave.F6, 21, 15, true, null);
                bwe.h(ave.X5, null, xi5Var);
                vhfVar = xi5Var;
                break;
            case 4:
            case 9:
                vhfVar = new ure(context);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 5:
                vhfVar = new iga(context, (dd8) null);
                break;
            case 6:
                vhfVar = new bse(null, context, false);
                bwe.h(ave.X5, null, vhfVar);
                break;
            case 7:
                in8 in8Var = new in8(context, 0, null, null);
                bwe.h(ave.X5, null, in8Var);
                in8Var.d(new u(this, (byte) 16));
                vhfVar = in8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                ce2Var.d = frameLayout;
                int i3 = ave.U6;
                bwe.h(i3, null, frameLayout);
                ce2Var.e = new FrameLayout(context);
                xo xoVar = new xo(context, true, false, false);
                ce2Var.f = xoVar;
                xoVar.setTypeface(pm.o());
                ce2Var.f.setTextColor(-1);
                ce2Var.f.setTextSize(pm.M(14.0f));
                ce2Var.f.setGravity(17);
                xo xoVar2 = ce2Var.f;
                StringBuilder sb = new StringBuilder(rf6.M0(2131754452, null));
                sb.append(" ");
                sb.append(rf6.M0(ce2Var.O ? 2131754451 : 2131754450, null));
                xoVar2.setText(sb.toString());
                ce2Var.e.addView(ce2Var.f, g2i.e(-2, -2, 17));
                ce2Var.e.setBackground(sue.f(ave.xi, 4.0f));
                ce2Var.e.setOnClickListener(new d81(this, (byte) 16));
                ce2Var.d.addView(ce2Var.e, g2i.d(-1, 48.0f, ws7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                ce2Var.d.setLayoutParams(new dc9(-1, -2));
                View view = new View(context);
                bwe.h(i3, null, view);
                ce2Var.d.setClipChildren(false);
                ce2Var.d.setClipToPadding(false);
                ce2Var.d.addView(view, g2i.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                vhfVar = ce2Var.d;
                break;
            case 10:
                bh2 bh2Var = new bh2(4, 21, ce2Var.getResourceProvider(), this.c, false);
                bh2Var.setPad(1);
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                bh2Var.setEnabled(true);
                bwe.h(ave.X5, null, bh2Var);
                vhfVar = bh2Var;
                break;
            case 11:
                i2 = ((e) ce2Var).currentAccount;
                long j = -ce2Var.s;
                wueVar = ((e) ce2Var).resourceProvider;
                xi5Var = new sqe(i2, j, wueVar, this.c);
                vhfVar = xi5Var;
                break;
        }
        return new bb9(vhfVar);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        int b = rc9Var.b();
        ce2 ce2Var = this.e;
        if (b == ce2Var.y0) {
            ce2Var.y0(rc9Var.a);
        }
    }

    @Override // vb9
    public final void z(rc9 rc9Var) {
        int b = rc9Var.b();
        ce2 ce2Var = this.e;
        if (b != ce2Var.z0 || ce2Var.getParentActivity() == null) {
            return;
        }
        pm.x1(ce2Var.getParentActivity().getCurrentFocus());
    }
}
