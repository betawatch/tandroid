// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nf2 extends e implements fq7 {
    public int A0;
    public boolean A1;
    public int B0;
    public boolean B1;
    public int C0;
    public long C1;
    public int D0;
    public long D1;
    public int E0;
    public boolean E1;
    public int F0;
    public fl4 F1;
    public int G0;
    public RadialProgressView G1;
    public mlb H;
    public int H0;
    public int H1;
    public final ArrayList I;
    public int I0;
    public int I1;
    public final ArrayList J;
    public int J0;
    public final ArrayList K;
    public int K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public int M0;
    public final xj6 N;
    public int N0;
    public final xj6 O;
    public int O0;
    public final xj6 P;
    public int P0;
    public long Q;
    public int Q0;
    public final int R;
    public int R0;
    public final boolean S;
    public int S0;
    public boolean T;
    public int T0;
    public boolean U;
    public int U0;
    public int V;
    public int V0;
    public int W;
    public int W0;
    public int X;
    public int X0;
    public int Y;
    public int Y0;
    public int Z;
    public int Z0;
    public jf2 a;
    public int a0;
    public int a1;
    public r0b b;
    public int b0;
    public int b1;
    public pv c;
    public int c0;
    public int c1;
    public bf2 d;
    public int d0;
    public int d1;
    public mf2 e;
    public int e0;
    public int e1;
    public zja f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public UndoView h;
    public int h0;
    public final int h1;
    public int i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public int l0;
    public int l1;
    public int m0;
    public int m1;
    public jlb n;
    public int n0;
    public int n1;
    public int o0;
    public boolean o1;
    public int p0;
    public gf2 p1;
    public int q0;
    public final boolean q1;
    public nlb r;
    public int r0;
    public boolean r1;
    public final boolean s;
    public int s0;
    public int s1;
    public int t0;
    public int t1;
    public int u0;
    public boolean u1;
    public int v0;
    public int v1;
    public final boolean w;
    public int w0;
    public final boolean w1;
    public final boolean x;
    public int x0;
    public final boolean x1;
    public final String y;
    public int y0;
    public boolean y1;
    public boolean z0;
    public boolean z1;

    public nf2(Bundle bundle) {
        super(bundle);
        mlb mlbVar;
        this.H = new mlb();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new xj6();
        this.O = new xj6();
        this.P = new xj6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt(TeXSymbolParser.TYPE_ATTR);
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        jlb O0 = getMessagesController().O0(Long.valueOf(this.Q));
        this.n = O0;
        boolean z = false;
        if (O0 != null && (mlbVar = O0.default_banned_rights) != null) {
            mlb mlbVar2 = this.H;
            mlbVar2.view_messages = mlbVar.view_messages;
            mlbVar2.send_stickers = mlbVar.send_stickers;
            boolean z2 = mlbVar.send_media;
            mlbVar2.send_media = z2;
            mlbVar2.embed_links = mlbVar.embed_links;
            mlbVar2.send_messages = mlbVar.send_messages;
            mlbVar2.send_games = mlbVar.send_games;
            mlbVar2.send_inline = mlbVar.send_inline;
            mlbVar2.send_gifs = mlbVar.send_gifs;
            mlbVar2.pin_messages = mlbVar.pin_messages;
            mlbVar2.edit_rank = mlbVar.edit_rank;
            mlbVar2.send_reactions = mlbVar.send_reactions;
            mlbVar2.send_polls = mlbVar.send_polls;
            mlbVar2.invite_users = mlbVar.invite_users;
            mlbVar2.manage_topics = mlbVar.manage_topics;
            mlbVar2.change_info = mlbVar.change_info;
            mlbVar2.manage_linked_peers = mlbVar.manage_linked_peers;
            boolean z3 = mlbVar.send_photos;
            mlbVar2.send_photos = z3;
            boolean z4 = mlbVar.send_videos;
            mlbVar2.send_videos = z4;
            boolean z5 = mlbVar.send_roundvideos;
            mlbVar2.send_roundvideos = z5;
            boolean z6 = mlbVar.send_audios;
            mlbVar2.send_audios = z6;
            boolean z7 = mlbVar.send_voices;
            mlbVar2.send_voices = z7;
            boolean z8 = mlbVar.send_docs;
            mlbVar2.send_docs = z8;
            mlbVar2.send_plain = mlbVar.send_plain;
            if (!z2 && z8 && z7 && z6 && z5 && z4 && z3) {
                mlbVar2.send_photos = false;
                mlbVar2.send_videos = false;
                mlbVar2.send_roundvideos = false;
                mlbVar2.send_audios = false;
                mlbVar2.send_voices = false;
                mlbVar2.send_docs = false;
            }
        }
        this.y = lc2.D(this.H);
        boolean Y = lc2.Y(this.n);
        this.w = Y;
        if (lc2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = lc2.c0(this.n);
        jlb jlbVar = this.n;
        if (jlbVar != null) {
            boolean z9 = jlbVar.signatures;
            this.y1 = z9;
            this.w1 = z9;
            boolean z10 = jlbVar.signature_profiles;
            this.z1 = z10;
            this.x1 = z10;
        }
    }

    public static int s0(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.TL_channelParticipantCreator) || (tLObject instanceof TLRPC.TL_channelParticipantSelf)) {
            return 0;
        }
        return ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_channelParticipant)) ? 1 : 2;
    }

    public static int v0(int i) {
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 10;
        }
        if (i == 3) {
            return 30;
        }
        if (i == 4) {
            return 60;
        }
        if (i == 5) {
            return jq7.W4;
        }
        if (i == 6) {
            return 900;
        }
        return i == 7 ? 3600 : 0;
    }

    public static int w0(mlb mlbVar) {
        int i = !mlbVar.send_photos ? 1 : 0;
        if (!mlbVar.send_videos) {
            i++;
        }
        if (!mlbVar.send_stickers) {
            i++;
        }
        if (!mlbVar.send_audios) {
            i++;
        }
        if (!mlbVar.send_docs) {
            i++;
        }
        if (!mlbVar.send_voices) {
            i++;
        }
        if (!mlbVar.send_roundvideos) {
            i++;
        }
        if (!mlbVar.embed_links && !mlbVar.send_plain) {
            i++;
        }
        if (!mlbVar.send_polls) {
            i++;
        }
        return !mlbVar.send_reactions ? i + 1 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(int i, View view) {
        nlb nlbVar;
        nlb nlbVar2;
        View m;
        TLObject tLObject;
        long j;
        long j2;
        mlb mlbVar;
        klb klbVar;
        String str;
        boolean z;
        TLObject tLObject2;
        int i2;
        boolean w;
        klb klbVar2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z2 = this.c.getAdapter() == this.a;
        int i3 = this.k1;
        xj6 xj6Var = this.N;
        xj6 xj6Var2 = this.P;
        boolean z3 = this.s;
        int i4 = this.R;
        if (i == i3) {
            boolean z4 = !this.y1;
            this.y1 = z4;
            ((ase) view).setChecked(z4);
            pm.a4(this.c);
            hf2 I0 = I0();
            N0();
            L0(I0);
            this.a.g(this.m1);
        } else if (i == this.l1) {
            boolean z5 = !this.z1;
            this.z1 = z5;
            ((ase) view).setChecked(z5);
            pm.a4(this.c);
            hf2 I02 = I0();
            N0();
            L0(I02);
            this.a.g(this.m1);
        } else if (i == this.q0) {
            boolean z6 = !this.B1;
            this.B1 = z6;
            ((ase) view).setChecked(z6);
            pm.a4(this.c);
            hf2 I03 = I0();
            N0();
            L0(I03);
            this.a.g(this.q0);
        } else if (z2) {
            if (y0(i)) {
                gg2 gg2Var = (gg2) view;
                if (i == this.Y) {
                    this.H.send_photos = !r14.send_photos;
                } else if (i == this.Z) {
                    this.H.send_videos = !r14.send_videos;
                } else if (i == this.a0) {
                    mlb mlbVar2 = this.H;
                    boolean z7 = !mlbVar2.send_stickers;
                    mlbVar2.send_inline = z7;
                    mlbVar2.send_gifs = z7;
                    mlbVar2.send_games = z7;
                    mlbVar2.send_stickers = z7;
                } else if (i == this.b0) {
                    this.H.send_audios = !r14.send_audios;
                } else if (i == this.c0) {
                    this.H.send_docs = !r14.send_docs;
                } else if (i == this.d0) {
                    this.H.send_voices = !r14.send_voices;
                } else if (i == this.e0) {
                    this.H.send_roundvideos = !r14.send_roundvideos;
                } else if (i == this.f0) {
                    if (this.H.send_plain && (m = this.d.m(this.W)) != null) {
                        pm.G3(m);
                        yx0.H.a();
                        return;
                    } else {
                        this.H.embed_links = !r14.embed_links;
                    }
                } else if (i == this.g0) {
                    this.H.send_polls = !r14.send_polls;
                } else if (i == this.n0) {
                    this.H.send_reactions = !r14.send_reactions;
                }
                gg2Var.c(!gg2Var.b(), true);
                pm.a4(this.c);
                hf2 I04 = I0();
                N0();
                L0(I04);
            } else if (i == this.T0) {
                zre zreVar = (zre) view;
                boolean z8 = !zreVar.d.h;
                this.u1 = z8;
                zreVar.setChecked(z8);
                pm.a4(this.c);
                hf2 I05 = I0();
                N0();
                L0(I05);
            } else {
                if (i == this.C0) {
                    if (i4 == 0 || i4 == 3) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.Q);
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle.putInt("selectType", i4 == 0 ? 2 : 3);
                        nf2 nf2Var = new nf2(bundle);
                        nf2Var.J0(this.r);
                        mlb mlbVar3 = this.H;
                        if (mlbVar3 != null) {
                            nf2Var.H = mlbVar3;
                        }
                        nf2Var.p1 = new df2(this);
                        presentFragment(nf2Var);
                        return;
                    }
                    if (i4 == 1) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.Q);
                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle2.putInt("selectType", 1);
                        nf2 nf2Var2 = new nf2(bundle2);
                        nf2Var2.p1 = new ef2(this);
                        nf2Var2.J0(this.r);
                        presentFragment(nf2Var2);
                        return;
                    }
                    if (i4 == 2) {
                        Bundle m2 = sr2.m("addToGroup", true);
                        m2.putLong(z3 ? "channelId" : "chatId", this.n.id);
                        qe5 qe5Var = new qe5(m2);
                        qe5Var.M = this.r;
                        if (xj6Var2 != null && xj6Var2.m() != 0) {
                            xj6Var = xj6Var2;
                        }
                        qe5Var.N = xj6Var;
                        qe5Var.y = new ff2(this, qe5Var);
                        presentFragment(qe5Var);
                        return;
                    }
                    return;
                }
                if (i == this.y0) {
                    presentFragment(new pg1(this.n));
                    return;
                }
                if (i == this.A0) {
                    final wre wreVar = (wre) view;
                    nlb nlbVar3 = this.r;
                    if (nlbVar3 != null && !nlbVar3.antispam && u0() < getMessagesController().r4.I1.f()) {
                        b50.w(md6.G(getMessagesController().r4.I1.f(), "ChannelAntiSpamForbidden", new Object[0]), d41.b0(this), R.raw.msg_antispam, 36);
                        return;
                    }
                    if (this.r == null || !lc2.y(13, this.n) || this.z0) {
                        return;
                    }
                    this.z0 = true;
                    final boolean z9 = this.r.antispam;
                    s3e s3eVar = new s3e();
                    s3eVar.channel = getMessagesController().j1(this.Q);
                    nlb nlbVar4 = this.r;
                    boolean z10 = !nlbVar4.antispam;
                    nlbVar4.antispam = z10;
                    s3eVar.enabled = z10;
                    wreVar.setChecked(z10);
                    wreVar.getCheckBox().setIcon((lc2.y(13, this.n) && ((nlbVar2 = this.r) == null || nlbVar2.antispam || u0() >= getMessagesController().r4.I1.f())) ? 0 : R.drawable.permission_locked);
                    getConnectionsManager().sendRequest(s3eVar, new RequestDelegate(this) { // from class: re2
                        public final /* synthetic */ nf2 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject3, bvb bvbVar) {
                            byte b3 = b;
                            final boolean z11 = z9;
                            final wre wreVar2 = wreVar;
                            final nf2 nf2Var3 = this.b;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    if (tLObject3 != null) {
                                        nf2Var3.getMessagesController().d4((k8d) tLObject3, false);
                                        nf2Var3.getMessagesController().g4(nf2Var3.r);
                                    }
                                    if (bvbVar != null) {
                                        nf2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(bvbVar.text)) {
                                            final byte b5 = 1;
                                            pm.h3(new Runnable() { // from class: se2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    nlb nlbVar5;
                                                    nlb nlbVar6;
                                                    byte b6 = b5;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z12 = z11;
                                                    wre wreVar3 = wreVar2;
                                                    nf2 nf2Var4 = nf2Var3;
                                                    switch (b6) {
                                                        case 0:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.participants_hidden = z12;
                                                                wreVar3.setChecked(z12);
                                                                Switch checkBox = wreVar3.getCheckBox();
                                                                if (lc2.y(2, nf2Var4.n) && ((nlbVar5 = nf2Var4.r) == null || !nlbVar5.participants_hidden || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.antispam = z12;
                                                                wreVar3.setChecked(z12);
                                                                Switch checkBox2 = wreVar3.getCheckBox();
                                                                if (lc2.y(13, nf2Var4.n) && ((nlbVar6 = nf2Var4.r) == null || !nlbVar6.antispam || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    nf2Var3.z0 = false;
                                    break;
                                default:
                                    if (tLObject3 != null) {
                                        nf2Var3.getMessagesController().d4((k8d) tLObject3, false);
                                        nf2Var3.getMessagesController().g4(nf2Var3.r);
                                    }
                                    if (bvbVar != null) {
                                        nf2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(bvbVar.text)) {
                                            pm.h3(new Runnable() { // from class: se2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    nlb nlbVar5;
                                                    nlb nlbVar6;
                                                    byte b6 = b4;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z12 = z11;
                                                    wre wreVar3 = wreVar2;
                                                    nf2 nf2Var4 = nf2Var3;
                                                    switch (b6) {
                                                        case 0:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.participants_hidden = z12;
                                                                wreVar3.setChecked(z12);
                                                                Switch checkBox = wreVar3.getCheckBox();
                                                                if (lc2.y(2, nf2Var4.n) && ((nlbVar5 = nf2Var4.r) == null || !nlbVar5.participants_hidden || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.antispam = z12;
                                                                wreVar3.setChecked(z12);
                                                                Switch checkBox2 = wreVar3.getCheckBox();
                                                                if (lc2.y(13, nf2Var4.n) && ((nlbVar6 = nf2Var4.r) == null || !nlbVar6.antispam || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    nf2Var3.L0 = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (i == this.M0) {
                    final wre wreVar2 = (wre) view;
                    if (u0() < getMessagesController().r4.J1.f()) {
                        b50.w(md6.G(getMessagesController().r4.J1.f(), "ChannelHiddenMembersForbidden", new Object[0]), d41.b0(this), R.raw.contacts_sync_off, 36);
                        return;
                    }
                    if (this.r == null || !lc2.y(2, this.n) || this.L0) {
                        return;
                    }
                    this.L0 = true;
                    final boolean z11 = this.r.participants_hidden;
                    x3e x3eVar = new x3e();
                    x3eVar.channel = getMessagesController().j1(this.Q);
                    nlb nlbVar5 = this.r;
                    boolean z12 = !nlbVar5.participants_hidden;
                    nlbVar5.participants_hidden = z12;
                    x3eVar.enabled = z12;
                    wreVar2.setChecked(z12);
                    Switch checkBox = wreVar2.getCheckBox();
                    if (!lc2.y(2, this.n) || ((nlbVar = this.r) != null && !nlbVar.participants_hidden && u0() < getMessagesController().r4.J1.f())) {
                        b = 2131232546;
                    }
                    checkBox.setIcon(b);
                    getConnectionsManager().sendRequest(x3eVar, new RequestDelegate(this) { // from class: re2
                        public final /* synthetic */ nf2 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject3, bvb bvbVar) {
                            byte b3 = b2;
                            final boolean z112 = z11;
                            final wre wreVar22 = wreVar2;
                            final nf2 nf2Var3 = this.b;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    if (tLObject3 != null) {
                                        nf2Var3.getMessagesController().d4((k8d) tLObject3, false);
                                        nf2Var3.getMessagesController().g4(nf2Var3.r);
                                    }
                                    if (bvbVar != null) {
                                        nf2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(bvbVar.text)) {
                                            final byte b5 = 1;
                                            pm.h3(new Runnable() { // from class: se2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    nlb nlbVar52;
                                                    nlb nlbVar6;
                                                    byte b6 = b5;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z122 = z112;
                                                    wre wreVar3 = wreVar22;
                                                    nf2 nf2Var4 = nf2Var3;
                                                    switch (b6) {
                                                        case 0:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.participants_hidden = z122;
                                                                wreVar3.setChecked(z122);
                                                                Switch checkBox2 = wreVar3.getCheckBox();
                                                                if (lc2.y(2, nf2Var4.n) && ((nlbVar52 = nf2Var4.r) == null || !nlbVar52.participants_hidden || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.antispam = z122;
                                                                wreVar3.setChecked(z122);
                                                                Switch checkBox22 = wreVar3.getCheckBox();
                                                                if (lc2.y(13, nf2Var4.n) && ((nlbVar6 = nf2Var4.r) == null || !nlbVar6.antispam || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox22.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    nf2Var3.z0 = false;
                                    break;
                                default:
                                    if (tLObject3 != null) {
                                        nf2Var3.getMessagesController().d4((k8d) tLObject3, false);
                                        nf2Var3.getMessagesController().g4(nf2Var3.r);
                                    }
                                    if (bvbVar != null) {
                                        nf2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(bvbVar.text)) {
                                            pm.h3(new Runnable() { // from class: se2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    nlb nlbVar52;
                                                    nlb nlbVar6;
                                                    byte b6 = b4;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z122 = z112;
                                                    wre wreVar3 = wreVar22;
                                                    nf2 nf2Var4 = nf2Var3;
                                                    switch (b6) {
                                                        case 0:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.participants_hidden = z122;
                                                                wreVar3.setChecked(z122);
                                                                Switch checkBox2 = wreVar3.getCheckBox();
                                                                if (lc2.y(2, nf2Var4.n) && ((nlbVar52 = nf2Var4.r) == null || !nlbVar52.participants_hidden || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (nf2Var4.getParentActivity() != null) {
                                                                nf2Var4.r.antispam = z122;
                                                                wreVar3.setChecked(z122);
                                                                Switch checkBox22 = wreVar3.getCheckBox();
                                                                if (lc2.y(13, nf2Var4.n) && ((nlbVar6 = nf2Var4.r) == null || !nlbVar6.antispam || nf2Var4.u0() >= nf2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox22.setIcon(i5);
                                                                sr2.u("UnknownError", 2131743230, d41.b0(nf2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    nf2Var3.L0 = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (i == this.O0) {
                    if (this.n == null) {
                        return;
                    }
                    wre wreVar3 = (wre) view;
                    boolean d = wreVar3.d();
                    wreVar3.setChecked(!wreVar3.d());
                    w8e w8eVar = new w8e();
                    w8eVar.peer = rd7.o1(this.n);
                    jlb jlbVar = this.n;
                    if (jlbVar.default_banned_rights == null) {
                        jlbVar.default_banned_rights = new mlb();
                    }
                    mlb mlbVar4 = this.n.default_banned_rights;
                    w8eVar.banned_rights = mlbVar4;
                    mlbVar4.edit_rank = !wreVar3.d();
                    getConnectionsManager().sendRequestTyped(w8eVar, new mc(b), new ee2(this, wreVar3, d, b2));
                } else {
                    if (i == this.E0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", this.Q);
                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                        nf2 nf2Var3 = new nf2(bundle3);
                        nf2Var3.J0(this.r);
                        presentFragment(nf2Var3);
                        return;
                    }
                    if (i == this.w0) {
                        showDialog(new ts1(this, getParentActivity(), this, (byte) 1));
                    } else {
                        if (i == this.D0) {
                            if (this.r != null) {
                                ul6 ul6Var = new ul6(this.Q, 0, 0L);
                                nlb nlbVar6 = this.r;
                                ul6Var.u0(nlbVar6, nlbVar6.exported_invite);
                                presentFragment(ul6Var);
                                return;
                            }
                            return;
                        }
                        if ((i > this.V && i <= Math.max(this.o0, this.j0)) || i == this.p0) {
                            zre zreVar2 = (zre) view;
                            boolean isEnabled = zreVar2.isEnabled();
                            Switch r4 = zreVar2.d;
                            if (isEnabled) {
                                if (r4.J != null) {
                                    if (lc2.t0(this.n) && (i == this.l0 || i == this.j0)) {
                                        dja.u(null, 2131751208, d41.b0(this), null);
                                        return;
                                    } else if (lc2.Z(this.currentAccount, this.Q) && (i == this.l0 || i == this.j0)) {
                                        dja.u(null, 2131751209, d41.b0(this), null);
                                        return;
                                    } else {
                                        dja.u("EditCantEditPermissions", 2131751210, d41.b0(this), null);
                                        return;
                                    }
                                }
                                if (i == this.X) {
                                    hf2 I06 = I0();
                                    this.o1 = !this.o1;
                                    pm.a4(this.c);
                                    L0(I06);
                                    return;
                                }
                                zreVar2.setChecked(!r4.h);
                                if (i == this.j0) {
                                    this.H.change_info = !r0.change_info;
                                    return;
                                }
                                if (i == this.p0) {
                                    this.H.manage_linked_peers = !r0.manage_linked_peers;
                                    return;
                                }
                                if (i == this.k0) {
                                    this.H.invite_users = !r0.invite_users;
                                    return;
                                }
                                if (i == this.o0) {
                                    this.H.manage_topics = !r0.manage_topics;
                                    return;
                                }
                                if (i == this.l0) {
                                    this.H.pin_messages = !r0.pin_messages;
                                    return;
                                }
                                if (i == this.m0) {
                                    this.H.edit_rank = !r0.edit_rank;
                                    return;
                                }
                                if (i == this.W) {
                                    this.H.send_plain = !r1.send_plain;
                                    int i5 = this.f0;
                                    if (i5 >= 0) {
                                        this.a.g(i5);
                                    }
                                    int i6 = this.X;
                                    if (i6 >= 0) {
                                        this.a.g(i6);
                                    }
                                    hf2 I07 = I0();
                                    N0();
                                    L0(I07);
                                    return;
                                }
                                if (i == this.X) {
                                    hf2 I08 = I0();
                                    this.o1 = !this.o1;
                                    pm.a4(this.c);
                                    L0(I08);
                                    return;
                                }
                                if (i == this.h0) {
                                    mlb mlbVar5 = this.H;
                                    boolean z13 = !mlbVar5.send_stickers;
                                    mlbVar5.send_inline = z13;
                                    mlbVar5.send_gifs = z13;
                                    mlbVar5.send_games = z13;
                                    mlbVar5.send_stickers = z13;
                                    return;
                                }
                                if (i == this.i0) {
                                    this.H.embed_links = !r0.embed_links;
                                    return;
                                } else {
                                    if (i == this.g0) {
                                        this.H.send_polls = !r0.send_polls;
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
        }
        if (z2) {
            TLObject E = this.a.E(i);
            if (E instanceof w8d) {
                tLObject2 = E;
                j2 = ((w8d) E).id;
                str = "";
                z = true;
                mlbVar = null;
                klbVar = null;
                if (j2 == 0) {
                    return;
                }
                int i7 = this.h1;
                if (i7 != 0) {
                    if (i7 != 3 && i7 != 1) {
                        if (lc2.T(this.n)) {
                            getMessagesController().e0(this.Q, getMessagesController().b2(Long.valueOf(j2)));
                            gf2 gf2Var = this.p1;
                            if (gf2Var != null) {
                                gf2Var.c(j2);
                            }
                            finishFragment();
                            return;
                        }
                        return;
                    }
                    if (i7 == 1 || !z || (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof snb))) {
                        F0(j2, tLObject2, klbVar, mlbVar, str, z, i7 == 1 ? 0 : 1, i7 == 1 || i7 == 3);
                        return;
                    }
                    w8d b22 = getMessagesController().b2(Long.valueOf(j2));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = md6.M0(R.string.AppName, "AppName");
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.a0("AdminWillBeRemoved", null, 2131754343, hif.r(b22));
                    alertDialog$Builder.j(md6.M0(2131747363, "OK"), new by1(this, b22, tLObject2, klbVar, mlbVar, str, z));
                    alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                    showDialog(bfVar);
                    return;
                }
                if (i4 == 1) {
                    w = j2 != getUserConfig().e() && (this.n.creator || z);
                } else {
                    if (i4 == 0 || i4 == 3) {
                        i2 = 2;
                        w = lc2.w(2, this.n);
                        if (i4 != 0 || ((i4 != 1 && z3) || (i4 == i2 && i7 == 0))) {
                            if (j2 == getUserConfig().e()) {
                                Bundle bundle4 = new Bundle();
                                if (j2 > 0) {
                                    bundle4.putLong("user_id", j2);
                                } else {
                                    bundle4.putLong("chat_id", -j2);
                                }
                                presentFragment(new ProfileActivity(bundle4, null));
                                return;
                            }
                            return;
                        }
                        if (mlbVar == null) {
                            mlbVar = new mlb();
                            mlbVar.view_messages = true;
                            mlbVar.send_stickers = true;
                            mlbVar.send_media = true;
                            mlbVar.send_photos = true;
                            mlbVar.send_videos = true;
                            mlbVar.send_roundvideos = true;
                            mlbVar.send_audios = true;
                            mlbVar.send_voices = true;
                            mlbVar.send_docs = true;
                            mlbVar.embed_links = true;
                            mlbVar.send_plain = true;
                            mlbVar.send_messages = true;
                            mlbVar.send_games = true;
                            mlbVar.send_inline = true;
                            mlbVar.send_gifs = true;
                            mlbVar.pin_messages = true;
                            mlbVar.edit_rank = true;
                            mlbVar.send_reactions = true;
                            mlbVar.send_polls = true;
                            mlbVar.invite_users = true;
                            mlbVar.manage_topics = true;
                            mlbVar.change_info = true;
                        }
                        hd2 hd2Var = new hd2(j2, this.Q, klbVar, this.H, mlbVar, str, i4 == 1 ? 0 : 1, w, tLObject2 == null, null);
                        hd2Var.b1 = new ue2(this, tLObject2);
                        presentFragment(hd2Var);
                        return;
                    }
                    w = false;
                }
                i2 = 2;
                if (i4 != 0) {
                }
                if (j2 == getUserConfig().e()) {
                }
            } else {
                if (E instanceof TLRPC.ChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                    long G1 = n57.G1(channelParticipant.peer);
                    mlb mlbVar6 = channelParticipant.banned_rights;
                    klb klbVar3 = channelParticipant.admin_rights;
                    String str2 = channelParticipant.rank;
                    boolean z14 = !((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) || channelParticipant.can_edit;
                    if ((E instanceof TLRPC.TL_channelParticipantCreator) && (klbVar3 = ((TLRPC.TL_channelParticipantCreator) E).admin_rights) == null) {
                        klbVar3 = new klb();
                        klbVar3.manage_ranks = true;
                        klbVar3.add_admins = true;
                        klbVar3.pin_messages = true;
                        klbVar3.manage_topics = true;
                        klbVar3.invite_users = true;
                        klbVar3.ban_users = true;
                        klbVar3.delete_messages = true;
                        klbVar3.edit_messages = true;
                        klbVar3.post_messages = true;
                        klbVar3.change_info = true;
                        if (!z3) {
                            klbVar3.manage_call = true;
                        }
                    }
                    klbVar = klbVar3;
                    mlbVar = mlbVar6;
                    tLObject2 = E;
                    z = z14;
                    j2 = G1;
                    str = str2;
                } else if (E instanceof qnb) {
                    long j3 = ((qnb) E).user_id;
                    boolean z15 = this.n.creator;
                    if (E instanceof unb) {
                        klbVar2 = new klb();
                        klbVar2.manage_ranks = true;
                        klbVar2.add_admins = true;
                        klbVar2.pin_messages = true;
                        klbVar2.manage_topics = true;
                        klbVar2.invite_users = true;
                        klbVar2.ban_users = true;
                        klbVar2.delete_messages = true;
                        klbVar2.edit_messages = true;
                        klbVar2.post_messages = true;
                        klbVar2.change_info = true;
                        if (!z3) {
                            klbVar2.manage_call = true;
                        }
                    } else {
                        klbVar2 = null;
                    }
                    klbVar = klbVar2;
                    mlbVar = null;
                    tLObject2 = E;
                    z = z15;
                    str = "";
                    j2 = j3;
                } else {
                    str = "";
                    z = false;
                    mlbVar = null;
                    klbVar = null;
                    tLObject2 = E;
                    j2 = 0;
                }
                if (j2 == 0) {
                }
            }
        } else {
            TLObject E2 = this.e.E(i);
            if (E2 instanceof w8d) {
                w8d w8dVar = (w8d) E2;
                getMessagesController().n4(w8dVar, false, false);
                long j4 = w8dVar.id;
                int i8 = 0;
                while (true) {
                    if (i8 >= 3) {
                        tLObject = null;
                        break;
                    }
                    tLObject = (TLObject) (i8 == 0 ? xj6Var2 : i8 == 1 ? this.O : xj6Var).f(j4);
                    if (tLObject != null) {
                        break;
                    } else {
                        i8++;
                    }
                }
                j = j4;
            } else if ((E2 instanceof TLRPC.ChannelParticipant) || (E2 instanceof qnb)) {
                tLObject = E2;
                j = 0;
            } else {
                j = 0;
                tLObject = null;
            }
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                long G12 = n57.G1(channelParticipant2.peer);
                boolean z16 = !((channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) || channelParticipant2.can_edit;
                mlb mlbVar7 = channelParticipant2.banned_rights;
                klbVar = channelParticipant2.admin_rights;
                mlbVar = mlbVar7;
                tLObject2 = tLObject;
                str = channelParticipant2.rank;
                z = z16;
                j2 = G12;
            } else if (tLObject instanceof qnb) {
                long j5 = ((qnb) tLObject).user_id;
                z = this.n.creator;
                j2 = j5;
                str = "";
                tLObject2 = tLObject;
                mlbVar = null;
                klbVar = null;
            } else {
                j2 = j;
                mlbVar = null;
                klbVar = null;
                str = "";
                z = tLObject == null;
                tLObject2 = tLObject;
            }
            if (j2 == 0) {
            }
        }
    }

    public final /* synthetic */ void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = rd7.w1(this.currentAccount).O0(Long.valueOf(j));
            G0();
        }
    }

    public final void C0() {
        nlb nlbVar;
        xnb xnbVar;
        if (this.T) {
            return;
        }
        int i = 0;
        this.M = false;
        this.L = false;
        boolean z = this.w;
        int i2 = this.R;
        xj6 xj6Var = this.O;
        ArrayList arrayList = this.J;
        xj6 xj6Var2 = this.P;
        ArrayList arrayList2 = this.K;
        xj6 xj6Var3 = this.N;
        ArrayList arrayList3 = this.I;
        if (z && i2 == 2) {
            this.T = false;
            arrayList3.clear();
            arrayList.clear();
            arrayList2.clear();
            xj6Var3.b();
            xj6Var2.b();
            xj6Var.b();
            HashMap hashMap = wu2.r(this.currentAccount).k0;
            ArrayList arrayList4 = wu2.r(this.currentAccount).l0;
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList4.get(i3);
                i3++;
                ArrayList arrayList5 = (ArrayList) hashMap.get((String) obj);
                int size2 = arrayList5.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList5.get(i4);
                    i4++;
                    arrayList3.add(getMessagesController().b2(Long.valueOf(((ppb) obj2).user_id)));
                }
            }
            N0();
            jf2 jf2Var = this.a;
            if (jf2Var != null) {
                jf2Var.f();
                return;
            }
            return;
        }
        if (lc2.T(this.n)) {
            this.T = true;
            r0b r0bVar = this.b;
            if (r0bVar != null) {
                r0bVar.e(true, false);
            }
            jf2 jf2Var2 = this.a;
            if (jf2Var2 != null) {
                jf2Var2.f();
            }
            ArrayList D0 = D0();
            ArrayList arrayList6 = new ArrayList();
            jo1 jo1Var = new jo1((Object) this, (Object) D0, (Object) arrayList6, (byte) 21);
            AtomicInteger atomicInteger = new AtomicInteger(0);
            for (int i5 = 0; i5 < D0.size(); i5++) {
                arrayList6.add(null);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) D0.get(i5), new gv0((Object) arrayList6, i5, (Object) atomicInteger, (Object) D0, (Object) jo1Var, (byte) 3)), this.classGuid);
            }
            return;
        }
        this.T = false;
        arrayList3.clear();
        arrayList.clear();
        arrayList2.clear();
        xj6Var3.b();
        xj6Var2.b();
        xj6Var.b();
        if (i2 == 1) {
            nlb nlbVar2 = this.r;
            if (nlbVar2 != null && (xnbVar = nlbVar2.participants) != null) {
                int size3 = xnbVar.participants.size();
                while (i < size3) {
                    qnb qnbVar = this.r.participants.participants.get(i);
                    if ((qnbVar instanceof unb) || (qnbVar instanceof snb)) {
                        arrayList3.add(qnbVar);
                    }
                    xj6Var3.k(qnbVar.user_id, qnbVar);
                    i++;
                }
            }
        } else if (i2 == 2 && (nlbVar = this.r) != null && nlbVar.participants != null) {
            long j = getUserConfig().n;
            int size4 = this.r.participants.participants.size();
            while (i < size4) {
                qnb qnbVar2 = this.r.participants.participants.get(i);
                int i6 = this.h1;
                if (i6 == 0 || qnbVar2.user_id != j) {
                    if (i6 == 1) {
                        if (getContactsController().x(qnbVar2.user_id)) {
                            arrayList2.add(qnbVar2);
                            xj6Var2.k(qnbVar2.user_id, qnbVar2);
                        } else if (!hif.z(getMessagesController().b2(Long.valueOf(qnbVar2.user_id)))) {
                            arrayList3.add(qnbVar2);
                            xj6Var3.k(qnbVar2.user_id, qnbVar2);
                        }
                    } else if (getContactsController().x(qnbVar2.user_id)) {
                        arrayList2.add(qnbVar2);
                        xj6Var2.k(qnbVar2.user_id, qnbVar2);
                    } else {
                        w8d b2 = getMessagesController().b2(Long.valueOf(qnbVar2.user_id));
                        if (b2 == null || !b2.bot) {
                            arrayList3.add(qnbVar2);
                            xj6Var3.k(qnbVar2.user_id, qnbVar2);
                        } else {
                            arrayList.add(qnbVar2);
                            xj6Var.k(qnbVar2.user_id, qnbVar2);
                        }
                    }
                }
                i++;
            }
        }
        jf2 jf2Var3 = this.a;
        if (jf2Var3 != null) {
            jf2Var3.f();
        }
        N0();
        jf2 jf2Var4 = this.a;
        if (jf2Var4 != null) {
            jf2Var4.f();
        }
    }

    public final ArrayList D0() {
        jlb jlbVar;
        b3e b3eVar = new b3e();
        ArrayList arrayList = new ArrayList();
        arrayList.add(b3eVar);
        b3eVar.channel = getMessagesController().j1(this.Q);
        int i = this.R;
        if (i == 0) {
            b3eVar.filter = new elb((byte) 2);
        } else if (i == 1) {
            b3eVar.filter = new elb((byte) 0);
        } else if (i == 2) {
            nlb nlbVar = this.r;
            if (nlbVar == null || nlbVar.participants_count > 200 || (jlbVar = this.n) == null || !jlbVar.megagroup) {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (z) {
                        b3eVar.filter = new elb((byte) 3);
                    } else {
                        this.n1 = 2;
                        b3eVar.filter = new glb();
                        this.M = true;
                        arrayList.addAll(D0());
                    }
                } else if (!z) {
                    this.n1 = 3;
                    b3eVar.filter = new glb();
                    this.M = true;
                    arrayList.addAll(D0());
                } else if (this.L) {
                    b3eVar.filter = new elb((byte) 3);
                } else {
                    b3eVar.filter = new flb();
                    this.L = true;
                    arrayList.addAll(D0());
                }
            } else {
                b3eVar.filter = new elb((byte) 3);
            }
        } else if (i == 3) {
            b3eVar.filter = new elb((byte) 1);
        }
        b3eVar.filter.q = "";
        b3eVar.offset = 0;
        b3eVar.limit = jq7.d3;
        return arrayList;
    }

    public final void E0(w8d w8dVar) {
        xj6 xj6Var;
        ArrayList arrayList;
        boolean z;
        UndoView undoView = this.h;
        long j = -this.Q;
        boolean z2 = this.s;
        undoView.m(j, w8dVar, z2 ? 9 : 10);
        this.n.creator = false;
        int i = 0;
        boolean z3 = false;
        while (true) {
            xj6Var = this.N;
            arrayList = this.I;
            if (i >= 3) {
                break;
            }
            boolean z4 = true;
            if (i == 0) {
                xj6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                xj6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) xj6Var.f(w8dVar.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                umc umcVar = new umc();
                tL_channelParticipantCreator.peer = umcVar;
                long j2 = w8dVar.id;
                umcVar.user_id = j2;
                xj6Var.k(j2, tL_channelParticipantCreator);
                int indexOf = arrayList.indexOf(tLObject);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_channelParticipantCreator);
                }
                z3 = true;
                z = true;
            } else {
                z = false;
            }
            long e = getUserConfig().e();
            TLObject tLObject2 = (TLObject) xj6Var.f(e);
            if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                umc umcVar2 = new umc();
                tL_channelParticipantAdmin.peer = umcVar2;
                umcVar2.user_id = e;
                tL_channelParticipantAdmin.self = true;
                tL_channelParticipantAdmin.inviter_id = e;
                tL_channelParticipantAdmin.promoted_by = e;
                tL_channelParticipantAdmin.date = (int) (System.currentTimeMillis() / 1000);
                klb klbVar = new klb();
                tL_channelParticipantAdmin.admin_rights = klbVar;
                klbVar.add_admins = true;
                klbVar.manage_ranks = true;
                klbVar.pin_messages = true;
                klbVar.manage_topics = true;
                klbVar.invite_users = true;
                klbVar.ban_users = true;
                klbVar.delete_messages = true;
                klbVar.edit_messages = true;
                klbVar.post_messages = true;
                klbVar.change_info = true;
                if (!z2) {
                    klbVar.manage_call = true;
                }
                xj6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject2);
                if (indexOf2 >= 0) {
                    arrayList.set(indexOf2, tL_channelParticipantAdmin);
                }
            } else {
                z4 = z;
            }
            if (z4) {
                Collections.sort(arrayList, new wa((byte) 27));
            }
            i++;
        }
        if (!z3) {
            TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator2 = new TLRPC.TL_channelParticipantCreator();
            umc umcVar3 = new umc();
            tL_channelParticipantCreator2.peer = umcVar3;
            long j3 = w8dVar.id;
            umcVar3.user_id = j3;
            xj6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new wa((byte) 26));
            N0();
        }
        this.a.f();
        gf2 gf2Var = this.p1;
        if (gf2Var != null) {
            gf2Var.n(w8dVar);
        }
    }

    public final void F0(long j, TLObject tLObject, klb klbVar, mlb mlbVar, String str, boolean z, int i, boolean z2) {
        hd2 hd2Var = new hd2(j, this.Q, klbVar, this.H, mlbVar, str, i, z, tLObject == null, null);
        hd2Var.b1 = new ye2(this, tLObject, j, z2);
        presentFragment(hd2Var, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if ((r15 && r6.z1) != r6.x1) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0() {
        nf2 nf2Var;
        nlb nlbVar;
        byte b = 0;
        int i = this.R;
        byte b2 = 3;
        if (i == 3) {
            jlb jlbVar = this.n;
            if (jlbVar.creator && !lc2.T(jlbVar) && ((this.s1 != this.t1 || this.B1) && this.r != null)) {
                rd7.w1(this.currentAccount).R(getParentActivity(), this.Q, this, new qe2(this, b), null);
                return;
            }
            nf2Var = this;
            if (!lc2.D(nf2Var.H).equals(nf2Var.y)) {
                nf2Var.getMessagesController().Z4(nf2Var.Q, nf2Var.H, lc2.T(nf2Var.n), nf2Var);
                jlb O0 = nf2Var.getMessagesController().O0(Long.valueOf(nf2Var.Q));
                if (O0 != null) {
                    O0.default_banned_rights = nf2Var.H;
                }
            }
            int i2 = nf2Var.s1;
            if (i2 != nf2Var.t1 && (nlbVar = nf2Var.r) != null) {
                nlbVar.slowmode_seconds = v0(i2);
                nf2Var.r.flags |= 131072;
                rd7 messagesController = nf2Var.getMessagesController();
                long j = nf2Var.Q;
                int i3 = nf2Var.r.slowmode_seconds;
                messagesController.getClass();
                a4e a4eVar = new a4e();
                a4eVar.seconds = i3;
                a4eVar.channel = messagesController.j1(j);
                messagesController.getConnectionsManager().sendRequest(a4eVar, new z77(messagesController, j, (byte) 11));
            }
            boolean z = nf2Var.B1;
            if (z != nf2Var.A1 || (z && nf2Var.C1 != nf2Var.D1)) {
                f4e f4eVar = new f4e();
                f4eVar.channel = nf2Var.getMessagesController().j1(nf2Var.Q);
                f4eVar.send_paid_messages_stars = nf2Var.B1 ? nf2Var.D1 : 0L;
                nf2Var.getConnectionsManager().sendRequest(f4eVar, new gf1(b2));
                jlb O02 = nf2Var.getMessagesController().O0(Long.valueOf(nf2Var.Q));
                if (O02 != null) {
                    boolean z2 = nf2Var.B1;
                    int i4 = O02.flags2;
                    if (z2) {
                        O02.flags2 = i4 | TLObject.FLAG_14;
                        O02.send_paid_messages_stars = nf2Var.D1;
                    } else {
                        O02.flags2 = i4 & (-16385);
                        O02.send_paid_messages_stars = 0L;
                    }
                    nf2Var.getMessagesController().f4(true, O02);
                }
            }
            if (nf2Var.x0()) {
                boolean z3 = nf2Var.u1 && nf2Var.z0();
                int i5 = nf2Var.v1;
                if (z3) {
                    if (i5 == 0) {
                        nf2Var.getMessagesController().V4(1, nf2Var.Q);
                    }
                    nf2Var.getMessagesController().V4(nf2Var.v1, nf2Var.Q);
                } else {
                    if (i5 != 0) {
                        nf2Var.getMessagesController().V4(0, nf2Var.Q);
                    }
                    nf2Var.getMessagesController().V4(nf2Var.v1, nf2Var.Q);
                }
            }
        } else {
            nf2Var = this;
            if (i == 1) {
                boolean z4 = nf2Var.y1;
                if (z4 == nf2Var.w1) {
                }
                rd7 messagesController2 = nf2Var.getMessagesController();
                long j2 = nf2Var.Q;
                boolean z5 = nf2Var.y1;
                boolean z6 = z5 && nf2Var.z1;
                jlb O03 = messagesController2.O0(Long.valueOf(j2));
                if (O03 != null) {
                    O03.signatures = z5;
                    O03.signature_profiles = z6;
                    messagesController2.f4(true, O03);
                }
                z3e z3eVar = new z3e();
                z3eVar.channel = messagesController2.j1(j2);
                z3eVar.signatures_enabled = z5;
                z3eVar.profiles_enabled = z6;
                messagesController2.getConnectionsManager().sendRequest(z3eVar, new w77(messagesController2, (byte) 15), 64);
                messagesController2.getNotificationCenter().k(jq7.K3, Long.valueOf(-j2));
            }
        }
        nf2Var.finishFragment();
    }

    public final void H0(long j) {
        xj6 xj6Var;
        ArrayList arrayList;
        nlb nlbVar;
        hf2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                xj6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                xj6Var = this.O;
                arrayList = this.J;
            } else {
                xj6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) xj6Var.f(j);
            if (tLObject != null) {
                xj6Var.l(j);
                arrayList.remove(tLObject);
                if (this.R == 0 && (nlbVar = this.r) != null) {
                    nlbVar.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            L0(I0);
        }
        d89 adapter = this.c.getAdapter();
        mf2 mf2Var = this.e;
        if (adapter == mf2Var) {
            jv9 jv9Var = mf2Var.h;
            Object f = jv9Var.f.f(j);
            if (f != null) {
                jv9Var.e.remove(f);
            }
            Object f2 = jv9Var.h.f(j);
            if (f2 != null) {
                jv9Var.g.remove(f2);
            }
            Object f3 = mf2Var.e.f(j);
            if (f3 != null) {
                mf2Var.d.remove(f3);
            }
            mf2Var.f();
        }
    }

    public final hf2 I0() {
        hf2 hf2Var = new hf2(this);
        hf2Var.a = this.g1;
        hf2Var.h = this.a1;
        hf2Var.i = this.b1;
        hf2Var.k.clear();
        hf2Var.k.addAll(this.J);
        hf2Var.g = this.Y0;
        hf2Var.f = this.X0;
        hf2Var.l.clear();
        hf2Var.l.addAll(this.K);
        hf2Var.d = this.H0;
        hf2Var.e = this.I0;
        hf2Var.j.clear();
        hf2Var.j.addAll(this.I);
        hf2Var.e(hf2Var.b);
        return hf2Var;
    }

    public final void J0(nlb nlbVar) {
        this.r = nlbVar;
        if (nlbVar != null) {
            int t0 = t0();
            this.t1 = t0;
            this.s1 = t0;
            int i = this.r.boosts_unrestrict;
            this.u1 = i > 0;
            this.v1 = i;
            jlb O0 = getMessagesController().O0(Long.valueOf(this.Q));
            long j = O0 == null ? 0L : O0.send_paid_messages_stars;
            boolean z = j > 0;
            this.B1 = z;
            this.A1 = z;
            if (j <= 0) {
                j = 10;
            }
            long k = Utilities.k(j, getMessagesController().r4.Z1.f(), 1L);
            this.D1 = k;
            this.C1 = k;
        }
    }

    public final void K0(int i) {
        if (this.isPaused || !this.E1) {
            return;
        }
        if (this.c.getAdapter() == this.a && this.U) {
            return;
        }
        View view = null;
        for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
            View childAt = this.c.getChildAt(i2);
            if (childAt instanceof fl4) {
                view = childAt;
            }
        }
        if (view != null) {
            this.c.removeView(view);
            i--;
        }
        this.c.getViewTreeObserver().addOnPreDrawListener(new i32(this, (fl4) view, i, (byte) 1));
    }

    public final void L0(hf2 hf2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        hf2Var.e(hf2Var.c);
        vp7.a(hf2Var, true).c(this.a);
        pv pvVar = this.c;
        if (pvVar == null || this.d == null || pvVar.getChildCount() <= 0) {
            return;
        }
        int i = 0;
        int i2 = -1;
        while (true) {
            if (i >= this.c.getChildCount()) {
                view = null;
                break;
            }
            i2 = RecyclerView.U(this.c.getChildAt(i));
            if (i2 != -1) {
                view = this.c.getChildAt(i);
                break;
            }
            i++;
        }
        if (view != null) {
            this.d.g1(i2, view.getTop() - this.c.getPaddingTop());
        }
    }

    public final void M0(TLRPC.ChannelParticipant channelParticipant, klb klbVar, mlb mlbVar) {
        int i = 0;
        while (i < 3) {
            TLObject tLObject = (TLObject) (i == 0 ? this.P : i == 1 ? this.O : this.N).f(n57.G1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = klbVar;
                channelParticipant2.banned_rights = mlbVar;
                channelParticipant = channelParticipant2;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b7, code lost:
    
        if (lc2.w(2, r1) != false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0() {
        boolean z;
        boolean z2;
        nlb nlbVar;
        boolean z3;
        nlb nlbVar2;
        boolean z4;
        nlb nlbVar3;
        jlb jlbVar;
        jlb O0 = getMessagesController().O0(Long.valueOf(this.Q));
        this.n = O0;
        if (O0 != null) {
            this.y0 = -1;
            this.A0 = -1;
            this.B0 = -1;
            this.C0 = -1;
            this.D0 = -1;
            this.M0 = -1;
            this.N0 = -1;
            this.O0 = -1;
            this.P0 = -1;
            this.F0 = -1;
            this.G0 = -1;
            this.H0 = -1;
            this.J0 = -1;
            this.K0 = -1;
            this.x0 = -1;
            this.w0 = -1;
            this.v0 = -1;
            this.I0 = -1;
            this.e1 = -1;
            this.k1 = -1;
            this.l1 = -1;
            this.m1 = -1;
            this.f1 = -1;
            this.V = -1;
            this.W = -1;
            this.X = -1;
            this.h0 = -1;
            this.g0 = -1;
            this.i0 = -1;
            this.k0 = -1;
            this.p0 = -1;
            this.o0 = -1;
            this.l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.j0 = -1;
            this.E0 = -1;
            this.W0 = -1;
            this.X0 = -1;
            this.Y0 = -1;
            this.Z0 = -1;
            this.a1 = -1;
            this.b1 = -1;
            this.c1 = -1;
            this.Q0 = -1;
            this.R0 = -1;
            this.S0 = -1;
            this.T0 = -1;
            this.U0 = -1;
            this.V0 = -1;
            this.d1 = -1;
            this.i1 = -1;
            this.j1 = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = -1;
            this.b0 = -1;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.q0 = -1;
            this.r0 = -1;
            this.s0 = -1;
            this.t0 = -1;
            this.u0 = -1;
            this.g1 = 0;
            ArrayList arrayList = this.I;
            boolean z5 = this.w;
            int i = 1;
            int i2 = this.R;
            if (i2 == 3) {
                int i3 = this.g1;
                int i4 = i3 + 1;
                this.g1 = i4;
                this.V = i3;
                if (!z5) {
                    this.W = i4;
                    int i5 = i3 + 3;
                    this.g1 = i5;
                    this.X = i3 + 2;
                    if (this.o1) {
                        this.Y = i5;
                        this.Z = i3 + 4;
                        this.a0 = i3 + 5;
                        this.b0 = i3 + 6;
                        this.c0 = i3 + 7;
                        this.d0 = i3 + 8;
                        this.e0 = i3 + 9;
                        this.f0 = i3 + 10;
                        this.g0 = i3 + 11;
                        i5 = i3 + 13;
                        this.g1 = i5;
                        this.n0 = i3 + 12;
                    }
                    this.k0 = i5;
                    int i6 = i5 + 2;
                    this.l0 = i5 + 1;
                    i4 = i5 + 3;
                    this.g1 = i4;
                    this.m0 = i6;
                }
                int i7 = i4 + 1;
                this.g1 = i7;
                this.j0 = i4;
                if (z5) {
                    this.g1 = i4 + 2;
                    this.p0 = i7;
                } else if (this.x) {
                    this.g1 = i4 + 2;
                    this.o0 = i7;
                }
                if (lc2.T(this.n)) {
                    jlb jlbVar2 = this.n;
                    if (jlbVar2.creator && jlbVar2.megagroup && !jlbVar2.gigagroup && !z5) {
                        int i8 = jlbVar2.participants_count;
                        nlb nlbVar4 = this.r;
                        if (Math.max(i8, nlbVar4 != null ? nlbVar4.participants_count : 0) >= getMessagesController().V2 - 1000) {
                            int i9 = this.g1;
                            this.K0 = i9;
                            this.v0 = i9 + 1;
                            this.w0 = i9 + 2;
                            this.g1 = i9 + 4;
                            this.x0 = i9 + 3;
                        }
                    }
                }
                nlb nlbVar5 = this.r;
                if (nlbVar5 != null && nlbVar5.paid_messages_available && !z5 && lc2.w(2, this.n) && (lc2.T(this.n) || ((jlbVar = this.n) != null && jlbVar.creator))) {
                    if (this.K0 == -1) {
                        int i10 = this.g1;
                        this.g1 = i10 + 1;
                        this.K0 = i10;
                    }
                    int i11 = this.g1;
                    this.q0 = i11;
                    int i12 = i11 + 2;
                    this.g1 = i12;
                    this.r0 = i11 + 1;
                    if (this.B1) {
                        this.s0 = i12;
                        this.t0 = i11 + 3;
                        this.g1 = i11 + 5;
                        this.u0 = i11 + 4;
                    }
                }
                if (!z5) {
                    if (lc2.T(this.n) || !this.n.creator) {
                        jlb jlbVar3 = this.n;
                        if (jlbVar3.megagroup) {
                            if (!jlbVar3.gigagroup) {
                            }
                        }
                    }
                    if (this.K0 == -1) {
                        int i13 = this.g1;
                        this.g1 = i13 + 1;
                        this.K0 = i13;
                    }
                    int i14 = this.g1;
                    this.Q0 = i14;
                    this.R0 = i14 + 1;
                    this.g1 = i14 + 3;
                    this.S0 = i14 + 2;
                }
                if (z0() && !z5) {
                    if (this.K0 == -1) {
                        int i15 = this.g1;
                        this.g1 = i15 + 1;
                        this.K0 = i15;
                    }
                    int i16 = this.g1;
                    int i17 = i16 + 1;
                    this.g1 = i17;
                    this.T0 = i16;
                    if (this.u1) {
                        int i18 = i16 + 2;
                        this.g1 = i18;
                        this.V0 = i17;
                        i17 = i18;
                    }
                    this.g1 = i17 + 1;
                    this.U0 = i17;
                }
                if (lc2.T(this.n) && !z5) {
                    if (this.K0 == -1) {
                        int i19 = this.g1;
                        this.g1 = i19 + 1;
                        this.K0 = i19;
                    }
                    int i20 = this.g1;
                    this.g1 = i20 + 1;
                    this.E0 = i20;
                }
                if ((this.S0 == -1 && this.v0 == -1) || this.E0 != -1) {
                    int i21 = this.g1;
                    this.g1 = i21 + 1;
                    this.J0 = i21;
                }
                if (lc2.w(2, this.n) && !z5 && u0() > 1 && (lc2.T(this.n) || this.n.creator)) {
                    int i22 = this.g1;
                    this.g1 = i22 + 1;
                    this.C0 = i22;
                }
                if (this.T && !(z4 = this.U)) {
                    if (z4 || (nlbVar3 = this.r) == null || nlbVar3.banned_count <= 0) {
                        return;
                    }
                    int i23 = this.g1;
                    this.g1 = i23 + 1;
                    this.i1 = i23;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    int i24 = this.g1;
                    this.H0 = i24;
                    int size = arrayList.size() + i24;
                    this.g1 = size;
                    this.I0 = size;
                }
                if (this.C0 == -1 && this.H0 == -1) {
                    return;
                }
                int i25 = this.g1;
                this.g1 = i25 + 1;
                this.F0 = i25;
                return;
            }
            if (i2 == 0) {
                if (lc2.w(2, this.n)) {
                    int i26 = this.g1;
                    this.g1 = i26 + 1;
                    this.C0 = i26;
                    if (!arrayList.isEmpty() || (this.T && !this.U && (nlbVar2 = this.r) != null && nlbVar2.kicked_count > 0)) {
                        int i27 = this.g1;
                        this.g1 = i27 + 1;
                        this.e1 = i27;
                    }
                }
                if (this.T && !(z3 = this.U)) {
                    if (z3) {
                        return;
                    }
                    int i28 = this.g1;
                    this.G0 = i28;
                    this.g1 = i28 + 2;
                    this.i1 = i28 + 1;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    int i29 = this.g1;
                    int i30 = i29 + 1;
                    this.g1 = i30;
                    this.G0 = i29;
                    this.H0 = i30;
                    int size2 = arrayList.size() + i30;
                    this.g1 = size2;
                    this.I0 = size2;
                }
                if (this.H0 == -1) {
                    int i31 = this.g1;
                    this.g1 = i31 + 1;
                    this.f1 = i31;
                    return;
                }
                int i32 = this.e1;
                int i33 = this.g1;
                if (i32 == -1) {
                    this.g1 = i33 + 1;
                    this.e1 = i33;
                    return;
                } else {
                    this.g1 = i33 + 1;
                    this.F0 = i33;
                    return;
                }
            }
            if (i2 == 1) {
                boolean z6 = this.S;
                if (!z6 && lc2.T(this.n)) {
                    jlb jlbVar4 = this.n;
                    if (jlbVar4.megagroup && !jlbVar4.gigagroup && ((nlbVar = this.r) == null || nlbVar.participants_count <= 200 || (!this.s && nlbVar.can_set_stickers))) {
                        boolean N = lc2.N(jlbVar4);
                        int i34 = this.g1;
                        if (N) {
                            this.A0 = i34;
                            this.g1 = i34 + 2;
                            this.B0 = i34 + 1;
                        } else {
                            this.g1 = i34 + 1;
                            this.F0 = i34;
                        }
                    }
                }
                if (lc2.w(4, this.n)) {
                    int i35 = this.g1;
                    this.g1 = i35 + 1;
                    this.C0 = i35;
                }
                if (!this.T || (z2 = this.U)) {
                    if (!arrayList.isEmpty()) {
                        int i36 = this.g1;
                        this.H0 = i36;
                        int size3 = arrayList.size() + i36;
                        this.g1 = size3;
                        this.I0 = size3;
                    }
                    if (!z5) {
                        int i37 = this.g1;
                        this.g1 = i37 + 1;
                        this.e1 = i37;
                    }
                } else if (!z2) {
                    int i38 = this.g1;
                    this.g1 = i38 + 1;
                    this.i1 = i38;
                }
                if (z6 || !lc2.V(this.n) || !lc2.N(this.n) || z5) {
                    return;
                }
                int i39 = this.g1;
                int i40 = i39 + 1;
                this.g1 = i40;
                this.k1 = i39;
                if (!this.y1) {
                    this.g1 = i39 + 2;
                    this.m1 = i40;
                    return;
                } else {
                    this.l1 = i40;
                    this.g1 = i39 + 3;
                    this.m1 = i39 + 2;
                    return;
                }
            }
            if (i2 == 2) {
                if (lc2.T(this.n) && !lc2.V(this.n) && !this.q1) {
                    int i41 = this.g1;
                    this.M0 = i41;
                    this.g1 = i41 + 2;
                    this.N0 = i41 + 1;
                }
                int i42 = this.h1;
                if (i42 == 0 && lc2.w(3, this.n)) {
                    int i43 = this.g1;
                    this.g1 = i43 + 1;
                    this.C0 = i43;
                }
                if (i42 == 0 && lc2.y(3, this.n)) {
                    int i44 = this.g1;
                    this.g1 = i44 + 1;
                    this.D0 = i44;
                }
                if (this.T && !(z = this.U)) {
                    if (z) {
                        return;
                    }
                    if (i42 == 0) {
                        int i45 = this.g1;
                        this.g1 = i45 + 1;
                        this.j1 = i45;
                    }
                    int i46 = this.g1;
                    this.g1 = i46 + 1;
                    this.i1 = i46;
                    return;
                }
                ArrayList arrayList2 = this.K;
                if (!arrayList2.isEmpty()) {
                    int i47 = this.g1;
                    int i48 = i47 + 1;
                    this.g1 = i48;
                    this.W0 = i47;
                    this.X0 = i48;
                    int size4 = arrayList2.size() + i48;
                    this.g1 = size4;
                    this.Y0 = size4;
                    r1 = 1;
                }
                ArrayList arrayList3 = this.J;
                if (arrayList3.isEmpty()) {
                    i = r1;
                } else {
                    int i49 = this.g1;
                    int i50 = i49 + 1;
                    this.g1 = i50;
                    this.Z0 = i49;
                    this.a1 = i50;
                    int size5 = arrayList3.size() + i50;
                    this.g1 = size5;
                    this.b1 = size5;
                }
                if (!arrayList.isEmpty()) {
                    if (i != 0) {
                        int i51 = this.g1;
                        this.g1 = i51 + 1;
                        this.c1 = i51;
                    }
                    int i52 = this.g1;
                    this.H0 = i52;
                    int size6 = arrayList.size() + i52;
                    this.g1 = size6;
                    this.I0 = size6;
                }
                int i53 = this.g1;
                if (i53 != 0) {
                    this.g1 = i53 + 1;
                    this.e1 = i53;
                }
            }
        }
    }

    public final void O0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.c != null) {
                int v0 = eve.v0(null, eve.s6, false);
                int v02 = eve.v0(null, eve.h6, false);
                if (v0 == this.H1 && v02 == this.I1) {
                    return;
                }
                this.H1 = v0;
                this.I1 = v02;
                int i = 1;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.c.getChildCount();
                    } else {
                        pv pvVar = this.c;
                        hiddenChildCount = i == 1 ? pvVar.getHiddenChildCount() : i == 2 ? pvVar.getCachedChildCount() : pvVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.c.getChildAt(i2);
                        } else {
                            pv pvVar2 = this.c;
                            Z = i == 1 ? pvVar2.Z(i2) : i == 2 ? pvVar2.S(i2) : pvVar2.R(i2);
                        }
                        if (Z instanceof il6) {
                            ((il6) Z).updateColors();
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.p6));
        hashSet.add(Integer.valueOf(eve.o6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.pj));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return n0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        byte b = 0;
        this.r1 = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.h1;
        int i2 = this.R;
        byte b2 = 3;
        if (i2 == 3) {
            this.simpleActionBar.setTitle(md6.M0(2131752262, "ChannelPermissions"));
        } else if (i2 == 0) {
            this.simpleActionBar.setTitle(md6.M0(2131752389, "ChannelBlacklist"));
        } else if (i2 == 1) {
            this.simpleActionBar.setTitle(md6.M0(2131752454, null));
        } else if (i2 == 2) {
            if (i == 0) {
                sja sjaVar = this.simpleActionBar;
                if (this.s) {
                    sjaVar.setTitle(md6.M0(2131752214, null));
                } else {
                    sjaVar.setTitle(md6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i == 1) {
                this.simpleActionBar.setTitle(md6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(md6.M0(2131752388, "ChannelBlockUser"));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(md6.M0(2131752470, "ChannelAddException"));
            }
        }
        byte b3 = 29;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b3));
        if (i != 0 || i2 == 2 || i2 == 0 || i2 == 3) {
            this.e = new mf2(this, context);
            zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new m30(this, (byte) 5);
            this.f = a;
            if (i2 == 0 && !this.U) {
                a.setVisibility(8);
            }
            zja zjaVar = this.f;
            if (i2 == 3) {
                zjaVar.setSearchFieldHint(md6.M0(2131752232, "ChannelSearchException"));
            } else {
                zjaVar.setSearchFieldHint(md6.M0(2131745365, "Search"));
            }
            if (!lc2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i2 == 3) {
                this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
            }
        } else if (i2 == 1 && lc2.V(this.n) && lc2.N(this.n)) {
            this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        fl4 fl4Var = new fl4(context, null);
        this.F1 = fl4Var;
        fl4Var.setViewType(6);
        fl4 fl4Var2 = this.F1;
        fl4Var2.x = false;
        fl4Var2.setUseHeaderOffset(false);
        fl4 fl4Var3 = this.F1;
        int i3 = eve.A8;
        int i4 = eve.c6;
        fl4Var3.e(i3, i4, i4);
        frameLayout2.addView(this.F1, f2i.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, f2i.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        r0b r0bVar = new r0b(context, frameLayout2, 1, null);
        this.b = r0bVar;
        r0bVar.d.setText(md6.M0(2131747703, null));
        this.b.e.setText(md6.M0(2131745336, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        pv pvVar = new pv((byte) 13, context, (Object) this);
        this.c = pvVar;
        pvVar.z1();
        this.c.setSectionsDrawBackground(true);
        pv pvVar2 = this.c;
        bf2 bf2Var = new bf2(this, b);
        this.d = bf2Var;
        pvVar2.setLayoutManager(bf2Var);
        cf2 cf2Var = new cf2(this);
        cf2Var.n(420L);
        cf2Var.o(q33.h);
        cf2Var.C = false;
        cf2Var.m = false;
        this.c.setItemAnimator(cf2Var);
        pv pvVar3 = this.c;
        pvVar3.a2 = true;
        pvVar3.b2 = false;
        jf2 jf2Var = new jf2(this, context);
        this.a = jf2Var;
        pvVar3.setAdapter(jf2Var);
        this.c.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        frameLayout.addView(this.c, f2i.c(-1.0f, -1));
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        this.c.setOnItemClickListener(new qe2(this, b2));
        this.c.setOnItemLongClickListener(new qe2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, b3));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        pv pvVar4 = this.c;
        pvVar4.a2 = false;
        pvVar4.b2 = false;
        if (this.q1) {
            this.f.H(false);
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = 0;
        if (i != jq7.V) {
            if (i == jq7.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
                hm5 hm5Var = this.parentLayout;
                if (hm5Var == null || hm5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        nlb nlbVar = (nlb) objArr[0];
        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
        if (nlbVar.id == this.Q) {
            if (booleanValue && lc2.T(this.n)) {
                return;
            }
            boolean z = this.r != null;
            this.r = nlbVar;
            if (!z) {
                int t0 = t0();
                this.t1 = t0;
                this.s1 = t0;
                int i3 = this.r.boosts_unrestrict;
                this.u1 = i3 > 0;
                this.v1 = i3;
                jlb O0 = getMessagesController().O0(Long.valueOf(this.Q));
                long j = O0 == null ? 0L : O0.send_paid_messages_stars;
                boolean z2 = j > 0;
                this.B1 = z2;
                this.A1 = z2;
                if (j <= 0) {
                    j = 10;
                }
                long k = Utilities.k(j, getMessagesController().r4.Z1.f(), 1L);
                this.D1 = k;
                this.C1 = k;
            }
            pm.h3(new oe2(this, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 2);
        arrayList.add(new hwe(this.c, 16, new Class[]{bh5.class, il6.class, fl6.class, zre.class, tte.class, jla.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.c, 0, new Class[]{zre.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.O6));
        arrayList.add(new hwe(this.c, 0, new Class[]{zre.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.P6));
        int i = eve.s6;
        arrayList.add(new hwe(this.c, 0, new Class[]{il6.class}, new String[]{"statusColor"}, (Drawable[]) null, w92Var, i));
        arrayList.add(new hwe(this.c, 0, new Class[]{il6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        arrayList.add(new hwe(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
        arrayList.add(new hwe(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if ((r0 && r5.z1) == r5.x1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n0(boolean z) {
        byte b = 1;
        if (!this.S) {
            if (lc2.D(this.H).equals(this.y) && this.t1 == this.s1 && !x0() && (r0 = this.y1) == this.w1) {
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = md6.M0(2131743077, "UserRestrictionsApplyChanges");
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                if (this.s) {
                    bfVar.X = md6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    bfVar.X = md6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder.j(md6.M0(2131754169, "ApplyTheme"), new qe2(this, b));
                alertDialog$Builder.g(md6.M0(2131747112, "PassportDiscard"), new qe2(this, (byte) 2));
                showDialog(bfVar);
            }
            return false;
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return n0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, jq7.V);
        getNotificationCenter().b(this, jq7.A1);
        C0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.V);
        getNotificationCenter().n(this, jq7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        jf2 jf2Var = this.a;
        if (jf2Var != null) {
            jf2Var.f();
        }
        r0b r0bVar = this.b;
        if (r0bVar != null) {
            r0bVar.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (z2 || !this.q1) {
                return;
            }
            this.f.getSearchField().requestFocus();
            pm.J3(this.f.getSearchField());
            this.f.setVisibility(8);
        }
    }

    public final boolean p0(TLObject tLObject, boolean z, View view) {
        int i;
        long j;
        String str;
        boolean z2;
        klb klbVar;
        int i2;
        final long j2;
        mlb mlbVar;
        long j3;
        String str2;
        final byte b;
        String str3;
        int i3;
        boolean z3;
        boolean z4;
        String str4;
        int i4;
        String str5;
        int i5;
        if (tLObject == null || (i = this.h1) != 0) {
            return false;
        }
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            j3 = n57.G1(channelParticipant.peer);
            z2 = channelParticipant.can_edit;
            mlb mlbVar2 = channelParticipant.banned_rights;
            klbVar = channelParticipant.admin_rights;
            i2 = channelParticipant.date;
            str2 = channelParticipant.rank;
            j = 0;
            mlbVar = mlbVar2;
        } else {
            if (!(tLObject instanceof qnb)) {
                j = 0;
                str = null;
                z2 = false;
                klbVar = null;
                i2 = 0;
                j2 = 0;
                mlbVar = null;
                if (j2 == j && j2 != getUserConfig().e()) {
                    boolean z5 = this.s;
                    int i6 = this.R;
                    if (i6 != 2) {
                        String str6 = str;
                        klb klbVar2 = klbVar;
                        final byte b2 = 1;
                        uv5 K = uv5.K(this, view);
                        if (i6 == 3 && lc2.w(2, this.n)) {
                            String M0 = md6.M0(2131752345, null);
                            sa7 sa7Var = new sa7((Object) this, j2, (Object) mlbVar, (Object) str6, (Object) tLObject, (byte) 2);
                            final byte b3 = 0;
                            K.b(R.drawable.msg_permissions, M0, sa7Var, false);
                            K.b(R.drawable.msg_delete, md6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) { // from class: pe2
                                public final /* synthetic */ nf2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    nf2 nf2Var = this.b;
                                    long j4 = j2;
                                    switch (b4) {
                                        case 0:
                                            nf2Var.r0(j4);
                                            break;
                                        case 1:
                                            nf2 nf2Var2 = this.b;
                                            nf2Var2.r0(j4);
                                            nf2Var2.getMessagesController().k(nf2Var2.Q, nf2Var2.getMessagesController().b2(Long.valueOf(j4)), null, nf2Var2, false, null, null);
                                            break;
                                        case 2:
                                            nf2Var.r0(j4);
                                            break;
                                        default:
                                            nf2 nf2Var3 = this.b;
                                            nf2Var3.getMessagesController().i5(nf2Var3.Q, nf2Var3.getMessagesController().b2(Long.valueOf(j4)), new klb(), "", !nf2Var3.s, nf2Var3, false, false, null, null, null);
                                            nf2Var3.H0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        } else if (i6 == 0 && lc2.w(2, this.n)) {
                            if (lc2.w(3, this.n) && j2 > j && !lc2.Y(this.n)) {
                                if (z5) {
                                    i3 = 2131752467;
                                    str3 = null;
                                } else {
                                    str3 = null;
                                    i3 = 2131752465;
                                }
                                K.b(R.drawable.msg_contact_add, md6.M0(i3, str3), new Runnable(this) { // from class: pe2
                                    public final /* synthetic */ nf2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        nf2 nf2Var = this.b;
                                        long j4 = j2;
                                        switch (b4) {
                                            case 0:
                                                nf2Var.r0(j4);
                                                break;
                                            case 1:
                                                nf2 nf2Var2 = this.b;
                                                nf2Var2.r0(j4);
                                                nf2Var2.getMessagesController().k(nf2Var2.Q, nf2Var2.getMessagesController().b2(Long.valueOf(j4)), null, nf2Var2, false, null, null);
                                                break;
                                            case 2:
                                                nf2Var.r0(j4);
                                                break;
                                            default:
                                                nf2 nf2Var3 = this.b;
                                                nf2Var3.getMessagesController().i5(nf2Var3.Q, nf2Var3.getMessagesController().b2(Long.valueOf(j4)), new klb(), "", !nf2Var3.s, nf2Var3, false, false, null, null, null);
                                                nf2Var3.H0(j4);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            final byte b4 = 2;
                            K.b(R.drawable.msg_delete, md6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) { // from class: pe2
                                public final /* synthetic */ nf2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    nf2 nf2Var = this.b;
                                    long j4 = j2;
                                    switch (b42) {
                                        case 0:
                                            nf2Var.r0(j4);
                                            break;
                                        case 1:
                                            nf2 nf2Var2 = this.b;
                                            nf2Var2.r0(j4);
                                            nf2Var2.getMessagesController().k(nf2Var2.Q, nf2Var2.getMessagesController().b2(Long.valueOf(j4)), null, nf2Var2, false, null, null);
                                            break;
                                        case 2:
                                            nf2Var.r0(j4);
                                            break;
                                        default:
                                            nf2 nf2Var3 = this.b;
                                            nf2Var3.getMessagesController().i5(nf2Var3.Q, nf2Var3.getMessagesController().b2(Long.valueOf(j4)), new klb(), "", !nf2Var3.s, nf2Var3, false, false, null, null, null);
                                            nf2Var3.H0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        } else if (i6 == 1 && lc2.w(4, this.n) && z2) {
                            if (this.n.creator || !(tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                                b = 3;
                                K.b(R.drawable.msg_admins, md6.M0(2131751227, "EditAdminRights"), new sa7((Object) this, j2, (Object) klbVar2, (Object) str6, (Object) tLObject, (byte) 3), false);
                            } else {
                                b = 3;
                            }
                            K.b(R.drawable.msg_remove, md6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) { // from class: pe2
                                public final /* synthetic */ nf2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b;
                                    nf2 nf2Var = this.b;
                                    long j4 = j2;
                                    switch (b42) {
                                        case 0:
                                            nf2Var.r0(j4);
                                            break;
                                        case 1:
                                            nf2 nf2Var2 = this.b;
                                            nf2Var2.r0(j4);
                                            nf2Var2.getMessagesController().k(nf2Var2.Q, nf2Var2.getMessagesController().b2(Long.valueOf(j4)), null, nf2Var2, false, null, null);
                                            break;
                                        case 2:
                                            nf2Var.r0(j4);
                                            break;
                                        default:
                                            nf2 nf2Var3 = this.b;
                                            nf2Var3.getMessagesController().i5(nf2Var3.Q, nf2Var3.getMessagesController().b2(Long.valueOf(j4)), new klb(), "", !nf2Var3.s, nf2Var3, false, false, null, null, null);
                                            nf2Var3.H0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        }
                        K.Z(this.c.c1(view, false));
                        K.j0 = jq7.T2;
                        boolean z6 = K.A() > 0;
                        if (z || !z6) {
                            return z6;
                        }
                        K.c0();
                        return true;
                    }
                    w8d b22 = getMessagesController().b2(Long.valueOf(j2));
                    boolean z7 = lc2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof rnb) || z2);
                    boolean z8 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                    boolean z9 = !(z8 || (tLObject instanceof TLRPC.TL_channelParticipantCreator) || (tLObject instanceof unb) || (tLObject instanceof snb)) || z2;
                    boolean z10 = z8 || (tLObject instanceof snb);
                    boolean z11 = lc2.w(2, this.n) && z9 && !z5 && lc2.T(this.n) && !this.n.gigagroup;
                    if (i == 0) {
                        z7 &= !hif.z(b22);
                    }
                    if (z7) {
                        z3 = z11;
                    } else {
                        z3 = z11;
                        if (!lc2.w(2, this.n) || !z9) {
                            z4 = false;
                            if (!z || !z4) {
                                return z4;
                            }
                            mlb mlbVar3 = mlbVar;
                            int i7 = i2;
                            boolean z12 = z7;
                            klb klbVar3 = klbVar;
                            boolean z13 = z3;
                            boolean z14 = z10;
                            wf wfVar = new wf(this, j2, i7, tLObject, klbVar3, mlbVar3, str, z9);
                            long j4 = j2;
                            uv5 K2 = uv5.K(this, view);
                            K2.Z(this.c.c1(view, false));
                            if (z14) {
                                i4 = 2131751227;
                                str4 = null;
                            } else {
                                str4 = null;
                                i4 = 2131745070;
                            }
                            K2.l(R.drawable.msg_admins, md6.M0(i4, str4), new w82(wfVar, (byte) 5), z12);
                            K2.l(R.drawable.msg_permissions, md6.M0(2131752483, "ChangePermissions"), new po1(this, tLObject, b22, wfVar, (byte) 10), z13);
                            boolean z15 = lc2.w(2, this.n) && z9;
                            if (z5) {
                                str5 = "ChannelRemoveUser";
                                i5 = 2131752241;
                            } else {
                                str5 = "KickFromGroup";
                                i5 = 2131748697;
                            }
                            K2.m(R.drawable.msg_remove, new ge2((Object) this, (Object) b22, j4, (byte) 19), md6.M0(i5, str5), z15, true);
                            K2.j0 = jq7.T2;
                            K2.c0();
                            return true;
                        }
                    }
                    z4 = true;
                    if (!z) {
                    }
                    return z4;
                }
            }
            qnb qnbVar = (qnb) tLObject;
            j3 = qnbVar.user_id;
            i2 = qnbVar.date;
            z2 = lc2.w(4, this.n);
            str2 = "";
            j = 0;
            mlbVar = null;
            klbVar = null;
        }
        str = str2;
        j2 = j3;
        return j2 == j ? false : false;
    }

    public final void r0(long j) {
        if (this.w) {
            x4e x4eVar = new x4e();
            x4eVar.participant = getMessagesController().n1(j);
            x4eVar.community = getMessagesController().j1(this.Q);
            x4eVar.unban = true;
            getConnectionsManager().sendRequestTyped(x4eVar, new mc((byte) 0), new i82(this, (byte) 3));
            return;
        }
        m2e m2eVar = new m2e();
        m2eVar.participant = getMessagesController().n1(j);
        m2eVar.channel = getMessagesController().j1(this.Q);
        m2eVar.banned_rights = new mlb();
        getConnectionsManager().sendRequest(m2eVar, new jg(this, (byte) 14));
    }

    public final int t0() {
        nlb nlbVar = this.r;
        if (nlbVar == null) {
            return 0;
        }
        int i = nlbVar.slowmode_seconds;
        if (i == 5) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 30) {
            return 3;
        }
        if (i == 60) {
            return 4;
        }
        if (i == 300) {
            return 5;
        }
        if (i == 900) {
            return 6;
        }
        return i == 3600 ? 7 : 0;
    }

    public final int u0() {
        ArrayList<qnb> arrayList;
        nlb nlbVar = this.r;
        if (nlbVar == null) {
            return 0;
        }
        int i = nlbVar.participants_count;
        xnb xnbVar = nlbVar.participants;
        return (xnbVar == null || (arrayList = xnbVar.participants) == null) ? i : Math.max(i, arrayList.size());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean x0() {
        boolean z = this.u1 && z0();
        nlb nlbVar = this.r;
        if (nlbVar != null) {
            int i = nlbVar.boosts_unrestrict;
            int i2 = this.v1;
            if (i != i2 || (!z ? i2 != 0 : i2 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean y0(int i) {
        return i == this.Y || i == this.Z || i == this.a0 || i == this.b0 || i == this.c0 || i == this.d0 || i == this.n0 || i == this.e0 || i == this.f0 || i == this.g0;
    }

    public final boolean z0() {
        jlb jlbVar = this.n;
        if (!jlbVar.megagroup || jlbVar.gigagroup || !lc2.y(13, jlbVar)) {
            return false;
        }
        if (this.s1 > 0) {
            return true;
        }
        mlb mlbVar = this.H;
        return mlbVar.send_plain || mlbVar.send_media || mlbVar.send_photos || mlbVar.send_videos || mlbVar.send_stickers || mlbVar.send_audios || mlbVar.send_docs || mlbVar.send_voices || mlbVar.send_roundvideos || mlbVar.embed_links || mlbVar.send_polls || mlbVar.send_reactions;
    }
}
