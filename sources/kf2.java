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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kf2 extends jf9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ lf2 e;

    public kf2(lf2 lf2Var, Context context) {
        this.e = lf2Var;
        if (lf2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        tub tubVar;
        int i = kg9Var.f;
        lf2 lf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = lf2Var.T;
        int i2 = lf2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.R;
        if (!lf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !lf2Var.O)) || i != 4 || kg9Var.b() != lf2Var.i0)) {
            if (!lf2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = kg9Var.b();
                if (b == lf2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((tubVar = lf2Var.x) == null || !tubVar.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !lf2Var.O) {
                        return false;
                    }
                    if (b == lf2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !lf2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == lf2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == lf2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == lf2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == lf2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == lf2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == lf2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == lf2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == lf2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == lf2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == lf2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == lf2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == lf2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == lf2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == lf2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == lf2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == lf2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == lf2Var.r0) {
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

    @Override // of9
    public final int b() {
        return this.e.Z;
    }

    @Override // of9
    public final long c(int i) {
        lf2 lf2Var = this.e;
        if (lf2Var.H != 2) {
            return -1L;
        }
        if (i == lf2Var.a0) {
            return 1L;
        }
        if (i == lf2Var.b0) {
            return 2L;
        }
        if (i == lf2Var.c0) {
            return 3L;
        }
        if (i == lf2Var.f0) {
            return 4L;
        }
        if (i == lf2Var.g0) {
            return 5L;
        }
        if (i == lf2Var.h0) {
            return 6L;
        }
        if (i == lf2Var.i0) {
            return 7L;
        }
        if (i == lf2Var.j0) {
            return 8L;
        }
        if (i == lf2Var.k0) {
            return 9L;
        }
        if (i == lf2Var.l0) {
            return 10L;
        }
        if (i == lf2Var.s0) {
            return 11L;
        }
        if (i == lf2Var.t0) {
            return 12L;
        }
        if (i == lf2Var.u0) {
            return 13L;
        }
        if (i == lf2Var.v0) {
            return 14L;
        }
        if (i == lf2Var.w0) {
            return 15L;
        }
        if (i == lf2Var.x0) {
            return 16L;
        }
        if (i == lf2Var.y0) {
            return 17L;
        }
        if (i == lf2Var.z0) {
            return 18L;
        }
        if (i == lf2Var.A0) {
            return 19L;
        }
        if (i == lf2Var.C0) {
            return 20L;
        }
        if (i == lf2Var.F0) {
            return 21L;
        }
        if (i == lf2Var.L0) {
            return 22L;
        }
        if (i == lf2Var.M0) {
            return 23L;
        }
        if (i == lf2Var.N0) {
            return 24L;
        }
        if (i == lf2Var.O0) {
            return 25L;
        }
        if (i == lf2Var.P0) {
            return 26L;
        }
        if (i == lf2Var.Q0) {
            return 27L;
        }
        if (i == lf2Var.B0) {
            return 28L;
        }
        if (i == lf2Var.q0) {
            return 29L;
        }
        if (i == lf2Var.G0) {
            return 30L;
        }
        if (i == lf2Var.I0) {
            return 31L;
        }
        if (i == lf2Var.H0) {
            return 32L;
        }
        if (i == lf2Var.J0) {
            return 33L;
        }
        if (i == lf2Var.K0) {
            return 34L;
        }
        if (i == lf2Var.D0) {
            return 35L;
        }
        if (i == lf2Var.R0) {
            return 36L;
        }
        if (i == lf2Var.T0) {
            return 37L;
        }
        if (i == lf2Var.U0) {
            return 38L;
        }
        if (i == lf2Var.V0) {
            return 39L;
        }
        if (i == lf2Var.W0) {
            return 40L;
        }
        if (i == lf2Var.Y0) {
            return 41L;
        }
        if (i == lf2Var.Z0) {
            return 42L;
        }
        if (i == lf2Var.a1) {
            return 43L;
        }
        if (i == lf2Var.d0) {
            return 44L;
        }
        if (i == lf2Var.m0) {
            return 45L;
        }
        if (i == lf2Var.n0) {
            return 46L;
        }
        if (i == lf2Var.o0) {
            return 47L;
        }
        if (i == lf2Var.p0) {
            return 48L;
        }
        if (i == lf2Var.r0) {
            return 49L;
        }
        return i == lf2Var.e0 ? 50L : 0L;
    }

    @Override // of9
    public final int d(int i) {
        lf2 lf2Var = this.e;
        if (i == lf2Var.L0 || i == lf2Var.N0 || i == lf2Var.M0 || i == lf2Var.F0 || i == lf2Var.G0 || i == lf2Var.I0 || i == lf2Var.H0 || i == lf2Var.K0 || i == lf2Var.J0 || i == lf2Var.n0 || i == lf2Var.T0 || i == lf2Var.U0 || i == lf2Var.V0 || i == lf2Var.Y0 || i == lf2Var.Z0 || i == lf2Var.a1) {
            return 10;
        }
        if (i == lf2Var.D0 || i == lf2Var.R0 || i == lf2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == lf2Var.s0 || i == lf2Var.u0 || i == lf2Var.P0 || i == lf2Var.w0) {
            return 5;
        }
        if (i == 2 || i == lf2Var.y0) {
            return 3;
        }
        if (i == lf2Var.b0 || i == lf2Var.c0 || i == lf2Var.d0 || i == lf2Var.f0 || i == lf2Var.g0 || i == lf2Var.h0 || i == lf2Var.j0 || i == lf2Var.k0 || i == lf2Var.l0 || i == lf2Var.m0 || i == lf2Var.C0 || i == lf2Var.i0 || i == lf2Var.O0 || i == lf2Var.a0 || i == lf2Var.q0 || i == lf2Var.o0 || i == lf2Var.r0 || i == lf2Var.e0) {
            return 4;
        }
        if (i == lf2Var.v0 || i == lf2Var.A0 || i == lf2Var.p0) {
            return 1;
        }
        if (i == lf2Var.Q0) {
            return 6;
        }
        if (i == lf2Var.z0) {
            return 11;
        }
        return i == lf2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        int i2;
        boolean z;
        lf2 lf2Var = this.e;
        boolean z2 = lf2Var.Y;
        boolean z3 = lf2Var.J;
        boolean z4 = lf2Var.I;
        qzc qzcVar = lf2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = lf2Var.R;
        int i3 = lf2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = lf2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = lf2Var.T;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        switch (i4) {
            case 0:
                ((x5f) view).a(i3 == 2 ? ki6.L0(2131753111) : null, qzcVar);
                break;
            case 1:
                jge jgeVar = (jge) view;
                if (i != lf2Var.p0) {
                    if (i != lf2Var.v0) {
                        if (i == lf2Var.A0) {
                            jgeVar.setText(i3 == 0 ? ki6.Z(2131751229, (n6f.D(qzcVar) && lf2Var.x.creator) ? ki6.L0(2131752356) : ki6.L0(2131752457)) : ki6.Z(2131751199, n6f.r(qzcVar)));
                            break;
                        }
                    } else {
                        jgeVar.setText(ki6.L0(2131751248));
                        break;
                    }
                } else {
                    jgeVar.setText(ki6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                rhe rheVar = (rhe) view;
                if (i != lf2Var.t0) {
                    if (i == lf2Var.x0) {
                        TextView textView = rheVar.getTextView();
                        int i5 = aje.A6;
                        cke.X(textView, i5, null);
                        rheVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            rheVar.b(ki6.L0(2131751238), false);
                            break;
                        } else {
                            rheVar.b(ki6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = rheVar.getTextView();
                    int i6 = aje.j7;
                    cke.X(textView2, i6, null);
                    rheVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            rheVar.b(ki6.L0(2131743173), false);
                            break;
                        }
                    } else {
                        rheVar.b(ki6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                zl5 zl5Var = (zl5) view;
                if (i != 2) {
                    if (i == lf2Var.y0) {
                        zl5Var.setText(ki6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (qzcVar == null || !qzcVar.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            zl5Var.setText(ki6.L0(2131743172));
                            break;
                        }
                    } else {
                        zl5Var.setText(ki6.L0(2131751212));
                        break;
                    }
                } else {
                    zl5Var.setText(ki6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final wfe wfeVar = (wfe) view;
                boolean z5 = i3 != 2 || lf2Var.O;
                tub tubVar = lf2Var.x;
                boolean z6 = tubVar != null && tubVar.creator;
                if (i == lf2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = lf2Var.S;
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
                    wfeVar.d(ki6.M0(2131743139, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    wfeVar.a(new Runnable(this) { // from class: jf2
                        public final /* synthetic */ kf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            wfe wfeVar2 = wfeVar;
                            kf2 kf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    lf2 lf2Var2 = kf2Var.e;
                                    if (wfeVar2.isEnabled()) {
                                        if (!lf2Var2.j0()) {
                                            boolean z7 = wfeVar2.d.h;
                                            wfeVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var2.S;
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
                                            nm.a4(lf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf2Var2.getParentActivity());
                                            String M0 = ki6.M0(2131743168, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = ki6.M0(2131743166, null);
                                            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                            zeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (wfeVar2.isEnabled()) {
                                        boolean z8 = wfeVar2.d.h;
                                        wfeVar2.setChecked(z8);
                                        lf2 lf2Var3 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = lf2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        nm.a4(lf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (wfeVar2.isEnabled()) {
                                        boolean z10 = wfeVar2.d.h;
                                        wfeVar2.setChecked(z10);
                                        lf2 lf2Var4 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = lf2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        nm.a4(lf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, mq1.o(i7, "/10"), !lf2Var.E0);
                    wfeVar.setIcon(lf2Var.j0() ? R.drawable.permission_locked : 0);
                } else if (i == lf2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    wfeVar.d(ki6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    wfeVar.a(new Runnable(this) { // from class: jf2
                        public final /* synthetic */ kf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            wfe wfeVar2 = wfeVar;
                            kf2 kf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    lf2 lf2Var2 = kf2Var.e;
                                    if (wfeVar2.isEnabled()) {
                                        if (!lf2Var2.j0()) {
                                            boolean z7 = wfeVar2.d.h;
                                            wfeVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var2.S;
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
                                            nm.a4(lf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf2Var2.getParentActivity());
                                            String M0 = ki6.M0(2131743168, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = ki6.M0(2131743166, null);
                                            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                            zeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (wfeVar2.isEnabled()) {
                                        boolean z8 = wfeVar2.d.h;
                                        wfeVar2.setChecked(z8);
                                        lf2 lf2Var3 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = lf2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        nm.a4(lf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (wfeVar2.isEnabled()) {
                                        boolean z10 = wfeVar2.d.h;
                                        wfeVar2.setChecked(z10);
                                        lf2 lf2Var4 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = lf2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        nm.a4(lf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, mq1.o(i9, "/3"), !lf2Var.S0);
                } else if (i == lf2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    wfeVar.d(ki6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    wfeVar.a(new Runnable(this) { // from class: jf2
                        public final /* synthetic */ kf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            wfe wfeVar2 = wfeVar;
                            kf2 kf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    lf2 lf2Var2 = kf2Var.e;
                                    if (wfeVar2.isEnabled()) {
                                        if (!lf2Var2.j0()) {
                                            boolean z7 = wfeVar2.d.h;
                                            wfeVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var2.S;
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
                                            nm.a4(lf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf2Var2.getParentActivity());
                                            String M0 = ki6.M0(2131743168, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = ki6.M0(2131743166, null);
                                            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                                            zeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (wfeVar2.isEnabled()) {
                                        boolean z8 = wfeVar2.d.h;
                                        wfeVar2.setChecked(z8);
                                        lf2 lf2Var3 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = lf2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        nm.a4(lf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (wfeVar2.isEnabled()) {
                                        boolean z10 = wfeVar2.d.h;
                                        wfeVar2.setChecked(z10);
                                        lf2 lf2Var4 = kf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = lf2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        nm.a4(lf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, mq1.o(i11, "/3"), !lf2Var.X0);
                } else if (i == lf2Var.a0) {
                    wfeVar.c(ki6.L0(2131748335), lf2Var.O, true);
                    wfeVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == lf2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            wfeVar.c(ki6.L0(2131751890), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            wfeVar.c(ki6.L0(2131751247), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            wfeVar.c(ki6.L0(2131751246), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            wfeVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == lf2Var.C0) {
                            wfeVar.setEnabled((lf2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        wfeVar.c(ki6.L0(z3 ? 2131751890 : 2131743165), (lf2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, lf2Var.q0 != -1);
                        wfeVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == lf2Var.c0) {
                    wfeVar.c(ki6.L0(2131751235), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.e0) {
                    if (n6f.v(qzcVar)) {
                        wfeVar.c(ki6.L0(z4 ? 2131751250 : 2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        wfeVar.c(ki6.L0(2131751213), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.d0) {
                    wfeVar.c(ki6.L0(2131751237), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.f0) {
                    wfeVar.c(ki6.L0(2131751242), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.g0) {
                    if (z4) {
                        wfeVar.c(ki6.L0(2131751244), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        wfeVar.c(ki6.L0(2131751239), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.h0) {
                    wfeVar.c(ki6.L0(2131751254), z5 && tL_chatAdminRights2.add_admins, (lf2Var.j0 != -1 && z4) || lf2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.i0) {
                    wfeVar.c(ki6.L0(2131751226), z5 && tL_chatAdminRights2.anonymous, lf2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.o0) {
                    String L0 = ki6.L0(2131751233);
                    vub vubVar = lf2Var.y;
                    if (vubVar != null && qzcVar != null) {
                        if ((lf2Var.r ? lf2Var.n : vubVar.guard_bot_id) == qzcVar.id) {
                            z = true;
                            wfeVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                wfeVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    wfeVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.j0) {
                    wfeVar.c(ki6.L0(z3 ? 2131751891 : 2131751251), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.r0) {
                    wfeVar.c(ki6.L0(2131751889), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.O0) {
                    wfeVar.c(ki6.L0(2131744354), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wfeVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == lf2Var.q0) {
                    if (i3 == 0) {
                        wfeVar.c(ki6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        wfeVar.c(ki6.L0(2131751623), (lf2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        wfeVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            wfeVar.c(ki6.L0(2131748331), z5 && tL_chatAdminRights2.manage_topics, z2);
                            wfeVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == lf2Var.k0) {
                    if (i3 == 0) {
                        if (pe2.P(3, tubVar)) {
                            wfeVar.c(ki6.L0(2131751253), tL_chatAdminRights2.invite_users, true);
                        } else {
                            wfeVar.c(ki6.L0(2131751252), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        wfeVar.c(ki6.L0(2131743160), (lf2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        wfeVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            wfeVar.c(ki6.L0(2131751252), z5 && tL_chatAdminRights2.invite_users, true);
                            wfeVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == lf2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        wfeVar.c(ki6.L0(2131751236), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            wfeVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        wfeVar.c(ki6.L0(2131743141), (lf2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        wfeVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == lf2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        wfeVar.c(ki6.L0(2131751240), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            wfeVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        wfeVar.c(ki6.L0(2131743162), (lf2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        wfeVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == lf2Var.C0) {
                    wfeVar.c(ki6.L0(2131743140), (lf2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    wfeVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                yka ykaVar = (yka) view;
                if (i3 != 2 || (i != lf2Var.s0 && i != lf2Var.A0)) {
                    ykaVar.setAlpha(1.0f);
                    break;
                } else {
                    ykaVar.setAlpha(lf2Var.N);
                    break;
                }
                break;
            case 6:
                dge dgeVar = (dge) view;
                if (i == lf2Var.Q0) {
                    int i12 = lf2Var.S.until_date;
                    dgeVar.c(ki6.M0(2131743163, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? ki6.M0(2131743133, null) : ki6.v(lf2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                lq8 lq8Var = (lq8) view;
                String M0 = (n6f.D(qzcVar) && lf2Var.x.creator) ? ki6.M0(2131752356, null) : ki6.M0(2131752457, null);
                this.d = true;
                lq8Var.getTextView().setEnabled(lf2Var.M || lf2Var.x.creator);
                lq8Var.getTextView().setSingleLine(true);
                lq8Var.getTextView().setImeOptions(6);
                lq8Var.o(lf2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                ni2 ni2Var = (ni2) view;
                boolean z7 = ni2Var.getTag() != null && ((Integer) ni2Var.getTag()).intValue() == i;
                ni2Var.setTag(Integer.valueOf(i));
                if (i != lf2Var.L0) {
                    if (i != lf2Var.N0) {
                        if (i != lf2Var.M0) {
                            if (i != lf2Var.F0) {
                                if (i != lf2Var.G0) {
                                    if (i != lf2Var.n0) {
                                        if (i != lf2Var.H0) {
                                            if (i != lf2Var.I0) {
                                                if (i != lf2Var.J0) {
                                                    if (i != lf2Var.K0) {
                                                        if (i != lf2Var.T0) {
                                                            if (i != lf2Var.U0) {
                                                                if (i != lf2Var.V0) {
                                                                    if (i != lf2Var.Y0) {
                                                                        if (i != lf2Var.Z0) {
                                                                            if (i == lf2Var.a1) {
                                                                                ni2Var.e(ki6.M0(2131751243, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ni2Var.e(ki6.M0(2131751241, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ni2Var.e(ki6.M0(2131751234, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ni2Var.e(ki6.M0(2131751244, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ni2Var.e(ki6.M0(2131751242, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ni2Var.e(ki6.M0(2131751235, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ni2Var.e(ki6.M0(2131745162, null), "", (lf2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ni2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ni2Var.e(ki6.M0(2131745159, null), "", (lf2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ni2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ni2Var.e(ki6.M0(2131745165, null), "", (lf2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ni2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ni2Var.e(ki6.M0(2131745164, null), "", (lf2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ni2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ni2Var.e(ki6.M0(2131743136, null), "", (lf2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ni2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ni2Var.e(ki6.M0(2131745160, null), "", (lf2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ni2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ni2Var.e(ki6.M0(2131745163, null), "", (lf2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ni2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ni2Var.e(ki6.M0(2131745158, null), "", (lf2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ni2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = ki6.M0(2131743161, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = lf2Var.S;
                        ni2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ni2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ni2Var.e(ki6.M0(2131745161, null), "", (lf2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ni2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((tee) view).a(lf2Var.w, lf2Var.W, i3 == 0, false, new mg2(this, (byte) 22));
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View x5fVar;
        View zl5Var;
        int i2;
        wie wieVar;
        Context context = this.c;
        lf2 lf2Var = this.e;
        switch (i) {
            case 0:
                x5fVar = new x5f(context, null);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 1:
                x5fVar = new jge(context);
                break;
            case 2:
            default:
                x5fVar = new rhe(context);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 3:
                zl5Var = new zl5(this.c, aje.F6, 21, 15, true, null);
                cke.h(aje.X5, null, zl5Var);
                x5fVar = zl5Var;
                break;
            case 4:
            case 9:
                x5fVar = new wfe(context);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 5:
                x5fVar = new yka(context, (g59) null);
                break;
            case 6:
                x5fVar = new dge(null, context, false);
                cke.h(aje.X5, null, x5fVar);
                break;
            case 7:
                lq8 lq8Var = new lq8(context, 0, null, null);
                cke.h(aje.X5, null, lq8Var);
                lq8Var.d(new u(this, (byte) 15));
                x5fVar = lq8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                lf2Var.d = frameLayout;
                int i3 = aje.U6;
                cke.h(i3, null, frameLayout);
                lf2Var.e = new FrameLayout(context);
                vo voVar = new vo(context, true, false, false);
                lf2Var.f = voVar;
                voVar.setTypeface(nm.o());
                lf2Var.f.setTextColor(-1);
                lf2Var.f.setTextSize(nm.M(14.0f));
                lf2Var.f.setGravity(17);
                vo voVar2 = lf2Var.f;
                StringBuilder sb = new StringBuilder(ki6.M0(2131754452, null));
                sb.append(" ");
                sb.append(ki6.M0(lf2Var.O ? 2131754451 : 2131754450, null));
                voVar2.setText(sb.toString());
                lf2Var.e.addView(lf2Var.f, nqh.e(-2, -2, 17));
                lf2Var.e.setBackground(sie.f(aje.xi, 4.0f));
                lf2Var.e.setOnClickListener(new o81(this, (byte) 16));
                lf2Var.d.addView(lf2Var.e, nqh.d(-1, 48.0f, yv7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                lf2Var.d.setLayoutParams(new wf9(-1, -2));
                View view = new View(context);
                cke.h(i3, null, view);
                lf2Var.d.setClipChildren(false);
                lf2Var.d.setClipToPadding(false);
                lf2Var.d.addView(view, nqh.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                x5fVar = lf2Var.d;
                break;
            case 10:
                ni2 ni2Var = new ni2(4, 21, lf2Var.getResourceProvider(), this.c, false);
                ni2Var.setPad(1);
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                ni2Var.setEnabled(true);
                cke.h(aje.X5, null, ni2Var);
                x5fVar = ni2Var;
                break;
            case 11:
                i2 = ((e) lf2Var).currentAccount;
                long j = -lf2Var.s;
                wieVar = ((e) lf2Var).resourceProvider;
                zl5Var = new tee(i2, j, wieVar, this.c);
                x5fVar = zl5Var;
                break;
        }
        return new ue9(x5fVar);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        int b = kg9Var.b();
        lf2 lf2Var = this.e;
        if (b == lf2Var.y0) {
            lf2Var.z0(kg9Var.a);
        }
    }

    @Override // of9
    public final void z(kg9 kg9Var) {
        int b = kg9Var.b();
        lf2 lf2Var = this.e;
        if (b != lf2Var.z0 || lf2Var.getParentActivity() == null) {
            return;
        }
        nm.x1(lf2Var.getParentActivity().getCurrentFocus());
    }
}
