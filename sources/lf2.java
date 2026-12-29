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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lf2 extends bh9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ mf2 e;

    public lf2(mf2 mf2Var, Context context) {
        this.e = mf2Var;
        if (mf2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        bxb bxbVar;
        int i = ci9Var.f;
        mf2 mf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = mf2Var.T;
        int i2 = mf2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = mf2Var.R;
        if (!mf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !mf2Var.O)) || i != 4 || ci9Var.b() != mf2Var.i0)) {
            if (!mf2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = ci9Var.b();
                if (b == mf2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((bxbVar = mf2Var.x) == null || !bxbVar.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !mf2Var.O) {
                        return false;
                    }
                    if (b == mf2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !mf2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == mf2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == mf2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == mf2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == mf2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == mf2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == mf2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == mf2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == mf2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == mf2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == mf2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == mf2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == mf2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == mf2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == mf2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == mf2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == mf2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == mf2Var.r0) {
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

    @Override // gh9
    public final int b() {
        return this.e.Z;
    }

    @Override // gh9
    public final long c(int i) {
        mf2 mf2Var = this.e;
        if (mf2Var.H != 2) {
            return -1L;
        }
        if (i == mf2Var.a0) {
            return 1L;
        }
        if (i == mf2Var.b0) {
            return 2L;
        }
        if (i == mf2Var.c0) {
            return 3L;
        }
        if (i == mf2Var.f0) {
            return 4L;
        }
        if (i == mf2Var.g0) {
            return 5L;
        }
        if (i == mf2Var.h0) {
            return 6L;
        }
        if (i == mf2Var.i0) {
            return 7L;
        }
        if (i == mf2Var.j0) {
            return 8L;
        }
        if (i == mf2Var.k0) {
            return 9L;
        }
        if (i == mf2Var.l0) {
            return 10L;
        }
        if (i == mf2Var.s0) {
            return 11L;
        }
        if (i == mf2Var.t0) {
            return 12L;
        }
        if (i == mf2Var.u0) {
            return 13L;
        }
        if (i == mf2Var.v0) {
            return 14L;
        }
        if (i == mf2Var.w0) {
            return 15L;
        }
        if (i == mf2Var.x0) {
            return 16L;
        }
        if (i == mf2Var.y0) {
            return 17L;
        }
        if (i == mf2Var.z0) {
            return 18L;
        }
        if (i == mf2Var.A0) {
            return 19L;
        }
        if (i == mf2Var.C0) {
            return 20L;
        }
        if (i == mf2Var.F0) {
            return 21L;
        }
        if (i == mf2Var.L0) {
            return 22L;
        }
        if (i == mf2Var.M0) {
            return 23L;
        }
        if (i == mf2Var.N0) {
            return 24L;
        }
        if (i == mf2Var.O0) {
            return 25L;
        }
        if (i == mf2Var.P0) {
            return 26L;
        }
        if (i == mf2Var.Q0) {
            return 27L;
        }
        if (i == mf2Var.B0) {
            return 28L;
        }
        if (i == mf2Var.q0) {
            return 29L;
        }
        if (i == mf2Var.G0) {
            return 30L;
        }
        if (i == mf2Var.I0) {
            return 31L;
        }
        if (i == mf2Var.H0) {
            return 32L;
        }
        if (i == mf2Var.J0) {
            return 33L;
        }
        if (i == mf2Var.K0) {
            return 34L;
        }
        if (i == mf2Var.D0) {
            return 35L;
        }
        if (i == mf2Var.R0) {
            return 36L;
        }
        if (i == mf2Var.T0) {
            return 37L;
        }
        if (i == mf2Var.U0) {
            return 38L;
        }
        if (i == mf2Var.V0) {
            return 39L;
        }
        if (i == mf2Var.W0) {
            return 40L;
        }
        if (i == mf2Var.Y0) {
            return 41L;
        }
        if (i == mf2Var.Z0) {
            return 42L;
        }
        if (i == mf2Var.a1) {
            return 43L;
        }
        if (i == mf2Var.d0) {
            return 44L;
        }
        if (i == mf2Var.m0) {
            return 45L;
        }
        if (i == mf2Var.n0) {
            return 46L;
        }
        if (i == mf2Var.o0) {
            return 47L;
        }
        if (i == mf2Var.p0) {
            return 48L;
        }
        if (i == mf2Var.r0) {
            return 49L;
        }
        return i == mf2Var.e0 ? 50L : 0L;
    }

    @Override // gh9
    public final int d(int i) {
        mf2 mf2Var = this.e;
        if (i == mf2Var.L0 || i == mf2Var.N0 || i == mf2Var.M0 || i == mf2Var.F0 || i == mf2Var.G0 || i == mf2Var.I0 || i == mf2Var.H0 || i == mf2Var.K0 || i == mf2Var.J0 || i == mf2Var.n0 || i == mf2Var.T0 || i == mf2Var.U0 || i == mf2Var.V0 || i == mf2Var.Y0 || i == mf2Var.Z0 || i == mf2Var.a1) {
            return 10;
        }
        if (i == mf2Var.D0 || i == mf2Var.R0 || i == mf2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == mf2Var.s0 || i == mf2Var.u0 || i == mf2Var.P0 || i == mf2Var.w0) {
            return 5;
        }
        if (i == 2 || i == mf2Var.y0) {
            return 3;
        }
        if (i == mf2Var.b0 || i == mf2Var.c0 || i == mf2Var.d0 || i == mf2Var.f0 || i == mf2Var.g0 || i == mf2Var.h0 || i == mf2Var.j0 || i == mf2Var.k0 || i == mf2Var.l0 || i == mf2Var.m0 || i == mf2Var.C0 || i == mf2Var.i0 || i == mf2Var.O0 || i == mf2Var.a0 || i == mf2Var.q0 || i == mf2Var.o0 || i == mf2Var.r0 || i == mf2Var.e0) {
            return 4;
        }
        if (i == mf2Var.v0 || i == mf2Var.A0 || i == mf2Var.p0) {
            return 1;
        }
        if (i == mf2Var.Q0) {
            return 6;
        }
        if (i == mf2Var.z0) {
            return 11;
        }
        return i == mf2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        int i2;
        boolean z;
        mf2 mf2Var = this.e;
        boolean z2 = mf2Var.Y;
        boolean z3 = mf2Var.J;
        boolean z4 = mf2Var.I;
        k2d k2dVar = mf2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = mf2Var.R;
        int i3 = mf2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = mf2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = mf2Var.T;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        switch (i4) {
            case 0:
                ((p9f) view).a(i3 == 2 ? fj6.L0(2131753111) : null, k2dVar);
                break;
            case 1:
                fje fjeVar = (fje) view;
                if (i != mf2Var.p0) {
                    if (i != mf2Var.v0) {
                        if (i == mf2Var.A0) {
                            fjeVar.setText(i3 == 0 ? fj6.Z(2131751229, (faf.D(k2dVar) && mf2Var.x.creator) ? fj6.L0(2131752356) : fj6.L0(2131752457)) : fj6.Z(2131751199, faf.r(k2dVar)));
                            break;
                        }
                    } else {
                        fjeVar.setText(fj6.L0(2131751248));
                        break;
                    }
                } else {
                    fjeVar.setText(fj6.L0(2131751232));
                    break;
                }
                break;
            case 2:
                nke nkeVar = (nke) view;
                if (i != mf2Var.t0) {
                    if (i == mf2Var.x0) {
                        TextView textView = nkeVar.getTextView();
                        int i5 = yle.A6;
                        ane.X(textView, i5, null);
                        nkeVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            nkeVar.b(fj6.L0(2131751238), false);
                            break;
                        } else {
                            nkeVar.b(fj6.L0(2131751245), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = nkeVar.getTextView();
                    int i6 = yle.j7;
                    ane.X(textView2, i6, null);
                    nkeVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            nkeVar.b(fj6.L0(2131743139), false);
                            break;
                        }
                    } else {
                        nkeVar.b(fj6.L0(2131751228), false);
                        break;
                    }
                }
                break;
            case 3:
                bm5 bm5Var = (bm5) view;
                if (i != 2) {
                    if (i == mf2Var.y0) {
                        bm5Var.setText(fj6.L0(2131751230));
                        break;
                    }
                } else if (i3 != 2 && (k2dVar == null || !k2dVar.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            bm5Var.setText(fj6.L0(2131743138));
                            break;
                        }
                    } else {
                        bm5Var.setText(fj6.L0(2131751212));
                        break;
                    }
                } else {
                    bm5Var.setText(fj6.L0(2131752932));
                    break;
                }
                break;
            case 4:
            case 9:
                final sie sieVar = (sie) view;
                boolean z5 = i3 != 2 || mf2Var.O;
                bxb bxbVar = mf2Var.x;
                boolean z6 = bxbVar != null && bxbVar.creator;
                if (i == mf2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = mf2Var.S;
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
                    sieVar.d(fj6.M0(2131743105, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    sieVar.a(new Runnable(this) { // from class: kf2
                        public final /* synthetic */ lf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            sie sieVar2 = sieVar;
                            lf2 lf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    mf2 mf2Var2 = lf2Var.e;
                                    if (sieVar2.isEnabled()) {
                                        if (!mf2Var2.j0()) {
                                            boolean z7 = sieVar2.d.h;
                                            sieVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = mf2Var2.S;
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
                                            nm.a4(mf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mf2Var2.getParentActivity());
                                            String M0 = fj6.M0(2131743134, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = fj6.M0(2131743132, null);
                                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                            zeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (sieVar2.isEnabled()) {
                                        boolean z8 = sieVar2.d.h;
                                        sieVar2.setChecked(z8);
                                        mf2 mf2Var3 = lf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = mf2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        nm.a4(mf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (sieVar2.isEnabled()) {
                                        boolean z10 = sieVar2.d.h;
                                        sieVar2.setChecked(z10);
                                        mf2 mf2Var4 = lf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = mf2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        nm.a4(mf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, oq1.o(i7, "/10"), !mf2Var.E0);
                    sieVar.setIcon(mf2Var.j0() ? R.drawable.permission_locked : 0);
                } else if (i == mf2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    sieVar.d(fj6.M0(2131752313, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    sieVar.a(new Runnable(this) { // from class: kf2
                        public final /* synthetic */ lf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            sie sieVar2 = sieVar;
                            lf2 lf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    mf2 mf2Var2 = lf2Var.e;
                                    if (sieVar2.isEnabled()) {
                                        if (!mf2Var2.j0()) {
                                            boolean z7 = sieVar2.d.h;
                                            sieVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = mf2Var2.S;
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
                                            nm.a4(mf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mf2Var2.getParentActivity());
                                            String M0 = fj6.M0(2131743134, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = fj6.M0(2131743132, null);
                                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                            zeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (sieVar2.isEnabled()) {
                                        boolean z8 = sieVar2.d.h;
                                        sieVar2.setChecked(z8);
                                        mf2 mf2Var3 = lf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = mf2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        nm.a4(mf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (sieVar2.isEnabled()) {
                                        boolean z10 = sieVar2.d.h;
                                        sieVar2.setChecked(z10);
                                        mf2 mf2Var4 = lf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = mf2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        nm.a4(mf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, oq1.o(i9, "/3"), !mf2Var.S0);
                } else if (i == mf2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    sieVar.d(fj6.L0(2131752312), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    sieVar.a(new Runnable(this) { // from class: kf2
                        public final /* synthetic */ lf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            sie sieVar2 = sieVar;
                            lf2 lf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    mf2 mf2Var2 = lf2Var.e;
                                    if (sieVar2.isEnabled()) {
                                        if (!mf2Var2.j0()) {
                                            boolean z7 = sieVar2.d.h;
                                            sieVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = mf2Var2.S;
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
                                            nm.a4(mf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mf2Var2.getParentActivity());
                                            String M0 = fj6.M0(2131743134, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = fj6.M0(2131743132, null);
                                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                            zeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (sieVar2.isEnabled()) {
                                        boolean z8 = sieVar2.d.h;
                                        sieVar2.setChecked(z8);
                                        mf2 mf2Var3 = lf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = mf2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        nm.a4(mf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (sieVar2.isEnabled()) {
                                        boolean z10 = sieVar2.d.h;
                                        sieVar2.setChecked(z10);
                                        mf2 mf2Var4 = lf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = mf2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        nm.a4(mf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, oq1.o(i11, "/3"), !mf2Var.X0);
                } else if (i == mf2Var.a0) {
                    sieVar.c(fj6.L0(2131748302), mf2Var.O, true);
                    sieVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == mf2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            sieVar.c(fj6.L0(2131751890), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            sieVar.c(fj6.L0(2131751247), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            sieVar.c(fj6.L0(2131751246), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            sieVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == mf2Var.C0) {
                            sieVar.setEnabled((mf2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        sieVar.c(fj6.L0(z3 ? 2131751890 : 2131743131), (mf2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, mf2Var.q0 != -1);
                        sieVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == mf2Var.c0) {
                    sieVar.c(fj6.L0(2131751235), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.e0) {
                    if (faf.v(k2dVar)) {
                        sieVar.c(fj6.L0(z4 ? 2131751250 : 2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        sieVar.c(fj6.L0(2131751213), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.d0) {
                    sieVar.c(fj6.L0(2131751237), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.f0) {
                    sieVar.c(fj6.L0(2131751242), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.g0) {
                    if (z4) {
                        sieVar.c(fj6.L0(2131751244), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        sieVar.c(fj6.L0(2131751239), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.h0) {
                    sieVar.c(fj6.L0(2131751254), z5 && tL_chatAdminRights2.add_admins, (mf2Var.j0 != -1 && z4) || mf2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.i0) {
                    sieVar.c(fj6.L0(2131751226), z5 && tL_chatAdminRights2.anonymous, mf2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.o0) {
                    String L0 = fj6.L0(2131751233);
                    dxb dxbVar = mf2Var.y;
                    if (dxbVar != null && k2dVar != null) {
                        if ((mf2Var.r ? mf2Var.n : dxbVar.guard_bot_id) == k2dVar.id) {
                            z = true;
                            sieVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                sieVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    sieVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.j0) {
                    sieVar.c(fj6.L0(z3 ? 2131751891 : 2131751251), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.r0) {
                    sieVar.c(fj6.L0(2131751889), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.O0) {
                    sieVar.c(fj6.L0(2131744321), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sieVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == mf2Var.q0) {
                    if (i3 == 0) {
                        sieVar.c(fj6.L0(2131748298), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        sieVar.c(fj6.L0(2131751623), (mf2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        sieVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            sieVar.c(fj6.L0(2131748298), z5 && tL_chatAdminRights2.manage_topics, z2);
                            sieVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == mf2Var.k0) {
                    if (i3 == 0) {
                        if (qe2.P(3, bxbVar)) {
                            sieVar.c(fj6.L0(2131751253), tL_chatAdminRights2.invite_users, true);
                        } else {
                            sieVar.c(fj6.L0(2131751252), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        sieVar.c(fj6.L0(2131743126), (mf2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        sieVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            sieVar.c(fj6.L0(2131751252), z5 && tL_chatAdminRights2.invite_users, true);
                            sieVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == mf2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        sieVar.c(fj6.L0(2131751236), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            sieVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        sieVar.c(fj6.L0(2131743107), (mf2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        sieVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == mf2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        sieVar.c(fj6.L0(2131751240), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            sieVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        sieVar.c(fj6.L0(2131743128), (mf2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        sieVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == mf2Var.C0) {
                    sieVar.c(fj6.L0(2131743106), (mf2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    sieVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                tma tmaVar = (tma) view;
                if (i3 != 2 || (i != mf2Var.s0 && i != mf2Var.A0)) {
                    tmaVar.setAlpha(1.0f);
                    break;
                } else {
                    tmaVar.setAlpha(mf2Var.N);
                    break;
                }
                break;
            case 6:
                zie zieVar = (zie) view;
                if (i == mf2Var.Q0) {
                    int i12 = mf2Var.S.until_date;
                    zieVar.c(fj6.M0(2131743129, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? fj6.M0(2131743099, null) : fj6.v(mf2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                ds8 ds8Var = (ds8) view;
                String M0 = (faf.D(k2dVar) && mf2Var.x.creator) ? fj6.M0(2131752356, null) : fj6.M0(2131752457, null);
                this.d = true;
                ds8Var.getTextView().setEnabled(mf2Var.M || mf2Var.x.creator);
                ds8Var.getTextView().setSingleLine(true);
                ds8Var.getTextView().setImeOptions(6);
                ds8Var.o(mf2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                oi2 oi2Var = (oi2) view;
                boolean z7 = oi2Var.getTag() != null && ((Integer) oi2Var.getTag()).intValue() == i;
                oi2Var.setTag(Integer.valueOf(i));
                if (i != mf2Var.L0) {
                    if (i != mf2Var.N0) {
                        if (i != mf2Var.M0) {
                            if (i != mf2Var.F0) {
                                if (i != mf2Var.G0) {
                                    if (i != mf2Var.n0) {
                                        if (i != mf2Var.H0) {
                                            if (i != mf2Var.I0) {
                                                if (i != mf2Var.J0) {
                                                    if (i != mf2Var.K0) {
                                                        if (i != mf2Var.T0) {
                                                            if (i != mf2Var.U0) {
                                                                if (i != mf2Var.V0) {
                                                                    if (i != mf2Var.Y0) {
                                                                        if (i != mf2Var.Z0) {
                                                                            if (i == mf2Var.a1) {
                                                                                oi2Var.e(fj6.M0(2131751243, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            oi2Var.e(fj6.M0(2131751241, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        oi2Var.e(fj6.M0(2131751234, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    oi2Var.e(fj6.M0(2131751244, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                oi2Var.e(fj6.M0(2131751242, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            oi2Var.e(fj6.M0(2131751235, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        oi2Var.e(fj6.M0(2131745129, null), "", (mf2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        oi2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    oi2Var.e(fj6.M0(2131745126, null), "", (mf2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    oi2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                oi2Var.e(fj6.M0(2131745132, null), "", (mf2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                oi2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            oi2Var.e(fj6.M0(2131745131, null), "", (mf2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            oi2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        oi2Var.e(fj6.M0(2131743102, null), "", (mf2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        oi2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    oi2Var.e(fj6.M0(2131745127, null), "", (mf2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    oi2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                oi2Var.e(fj6.M0(2131745130, null), "", (mf2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                oi2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            oi2Var.e(fj6.M0(2131745125, null), "", (mf2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            oi2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = fj6.M0(2131743127, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = mf2Var.S;
                        oi2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        oi2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    oi2Var.e(fj6.M0(2131745128, null), "", (mf2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    oi2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((phe) view).a(mf2Var.w, mf2Var.W, i3 == 0, false, new ng2(this, (byte) 22));
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View p9fVar;
        View bm5Var;
        int i2;
        ule uleVar;
        Context context = this.c;
        mf2 mf2Var = this.e;
        switch (i) {
            case 0:
                p9fVar = new p9f(context, null);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 1:
                p9fVar = new fje(context);
                break;
            case 2:
            default:
                p9fVar = new nke(context);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 3:
                bm5Var = new bm5(this.c, yle.F6, 21, 15, true, null);
                ane.h(yle.X5, null, bm5Var);
                p9fVar = bm5Var;
                break;
            case 4:
            case 9:
                p9fVar = new sie(context);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 5:
                p9fVar = new tma(context, (y69) null);
                break;
            case 6:
                p9fVar = new zie(null, context, false);
                ane.h(yle.X5, null, p9fVar);
                break;
            case 7:
                ds8 ds8Var = new ds8(context, 0, null, null);
                ane.h(yle.X5, null, ds8Var);
                ds8Var.d(new u(this, (byte) 15));
                p9fVar = ds8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                mf2Var.d = frameLayout;
                int i3 = yle.U6;
                ane.h(i3, null, frameLayout);
                mf2Var.e = new FrameLayout(context);
                vo voVar = new vo(context, true, false, false);
                mf2Var.f = voVar;
                voVar.setTypeface(nm.o());
                mf2Var.f.setTextColor(-1);
                mf2Var.f.setTextSize(nm.M(14.0f));
                mf2Var.f.setGravity(17);
                vo voVar2 = mf2Var.f;
                StringBuilder sb = new StringBuilder(fj6.M0(2131754452, null));
                sb.append(" ");
                sb.append(fj6.M0(mf2Var.O ? 2131754451 : 2131754450, null));
                voVar2.setText(sb.toString());
                mf2Var.e.addView(mf2Var.f, euh.e(-2, -2, 17));
                mf2Var.e.setBackground(qle.f(yle.xi, 4.0f));
                mf2Var.e.setOnClickListener(new p81(this, (byte) 16));
                mf2Var.d.addView(mf2Var.e, euh.d(-1, 48.0f, ex7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                mf2Var.d.setLayoutParams(new oh9(-1, -2));
                View view = new View(context);
                ane.h(i3, null, view);
                mf2Var.d.setClipChildren(false);
                mf2Var.d.setClipToPadding(false);
                mf2Var.d.addView(view, euh.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                p9fVar = mf2Var.d;
                break;
            case 10:
                oi2 oi2Var = new oi2(4, 21, mf2Var.getResourceProvider(), this.c, false);
                oi2Var.setPad(1);
                oi2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                oi2Var.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                oi2Var.setEnabled(true);
                ane.h(yle.X5, null, oi2Var);
                p9fVar = oi2Var;
                break;
            case 11:
                i2 = ((e) mf2Var).currentAccount;
                long j = -mf2Var.s;
                uleVar = ((e) mf2Var).resourceProvider;
                bm5Var = new phe(i2, j, uleVar, this.c);
                p9fVar = bm5Var;
                break;
        }
        return new mg9(p9fVar);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int b = ci9Var.b();
        mf2 mf2Var = this.e;
        if (b == mf2Var.y0) {
            mf2Var.z0(ci9Var.a);
        }
    }

    @Override // gh9
    public final void z(ci9 ci9Var) {
        int b = ci9Var.b();
        mf2 mf2Var = this.e;
        if (b != mf2Var.z0 || mf2Var.getParentActivity() == null) {
            return;
        }
        nm.x1(mf2Var.getParentActivity().getCurrentFocus());
    }
}
