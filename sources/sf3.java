// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.function.Predicate$-CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sf3 extends zy0 {
    public qec O1;
    public final TLRPC.Chat P1;
    public final TLRPC.Chat Q1;
    public final boolean R1;
    public final ArrayList S1;
    public final long T1;
    public final int U1;
    public final int V1;
    public final Runnable W1;
    public boolean X1;
    public final boolean Y1;
    public final rf3 Z1;
    public final rf3 a2;
    public final rf3 b2;
    public final rf3 c2;
    public final boolean[] d2;
    public final boolean[] e2;
    public final boolean f2;
    public boolean g2;
    public final long h2;
    public TL_communities.ParticipantJoinedChats i2;
    public int[] j2;
    public boolean k2;
    public boolean l2;
    public final TLRPC.TL_chatBannedRights m2;
    public final TLRPC.TL_chatBannedRights n2;
    public final ArrayList o2;
    public boolean p2;
    public final boolean q2;
    public final boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public float w2;
    public int x2;

    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c3, code lost:
    
        if (r7.send_stickers == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02cb, code lost:
    
        if (r7.send_gifs == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02d3, code lost:
    
        if (r7.send_games == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02db, code lost:
    
        if (r7.send_inline == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02eb, code lost:
    
        if (r7.send_plain == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f3, code lost:
    
        if (r7.send_polls == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02fb, code lost:
    
        if (r7.send_reactions == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0303, code lost:
    
        if (r7.change_info == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x030b, code lost:
    
        if (r7.invite_users == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0313, code lost:
    
        if (r7.pin_messages == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x031f, code lost:
    
        if (r19.R1 != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0327, code lost:
    
        if (r7.send_photos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x032f, code lost:
    
        if (r7.send_videos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0337, code lost:
    
        if (r7.send_roundvideos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x033f, code lost:
    
        if (r7.send_audios == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0347, code lost:
    
        if (r7.send_voices == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x034f, code lost:
    
        if (r7.send_docs == false) goto L234;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sf3(e eVar, TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        this.X1 = false;
        this.k2 = false;
        this.l2 = false;
        byte b = 1;
        this.p2 = true;
        this.s2 = true;
        this.t2 = false;
        this.u2 = false;
        this.w2 = 10.0f;
        o0(etb.v0(etb.a7, this.H0));
        this.t1 = true;
        G();
        this.E1 = true;
        this.r2 = z;
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, this.w1, i3, gl.M(63.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new nf3(this, (byte) 4));
        this.E1 = true;
        qf3 qf3Var = new qf3(this);
        qf3Var.m = false;
        qf3Var.C = false;
        qf3Var.o(q53.h);
        qf3Var.n(350L);
        this.j1.setItemAnimator(qf3Var);
        this.j1.x1();
        o51 o51Var = new o51(this.H0, getContext(), true);
        o51Var.f();
        o51Var.setText(ue6.M0(2131751470, null));
        o51Var.setOnClickListener(new f91(this, (byte) 28));
        this.b.addView(o51Var, vxe.f(48.0f, -1, 87, gl.M(10.0f) + this.s0, 0, gl.M(10.0f) + this.s0, gl.M(10.0f)));
        this.P1 = chat;
        this.R1 = ae2.c0(chat);
        this.S1 = arrayList;
        this.T1 = j;
        this.U1 = i;
        this.V1 = i2;
        this.W1 = runnable;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat.default_banned_rights;
        this.m2 = tL_chatBannedRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
        this.n2 = tL_chatBannedRights4;
        if (tL_chatBannedRights3.view_messages) {
            tL_chatBannedRights4.view_messages = true;
        }
        if (tL_chatBannedRights3.send_messages) {
            tL_chatBannedRights4.send_messages = true;
        }
        if (tL_chatBannedRights3.send_media) {
            tL_chatBannedRights4.send_media = true;
        }
        if (tL_chatBannedRights3.send_stickers) {
            tL_chatBannedRights4.send_stickers = true;
        }
        if (tL_chatBannedRights3.send_gifs) {
            tL_chatBannedRights4.send_gifs = true;
        }
        if (tL_chatBannedRights3.send_games) {
            tL_chatBannedRights4.send_games = true;
        }
        if (tL_chatBannedRights3.send_inline) {
            tL_chatBannedRights4.send_inline = true;
        }
        if (tL_chatBannedRights3.embed_links) {
            tL_chatBannedRights4.embed_links = true;
        }
        if (tL_chatBannedRights3.send_polls) {
            tL_chatBannedRights4.send_polls = true;
        }
        if (tL_chatBannedRights3.invite_users) {
            tL_chatBannedRights4.invite_users = true;
        }
        if (tL_chatBannedRights3.change_info) {
            tL_chatBannedRights4.change_info = true;
        }
        if (tL_chatBannedRights3.pin_messages) {
            tL_chatBannedRights4.pin_messages = true;
        }
        if (tL_chatBannedRights3.manage_topics) {
            tL_chatBannedRights4.manage_topics = true;
        }
        if (tL_chatBannedRights3.send_photos) {
            tL_chatBannedRights4.send_photos = true;
        }
        if (tL_chatBannedRights3.send_videos) {
            tL_chatBannedRights4.send_videos = true;
        }
        if (tL_chatBannedRights3.send_audios) {
            tL_chatBannedRights4.send_audios = true;
        }
        if (tL_chatBannedRights3.send_docs) {
            tL_chatBannedRights4.send_docs = true;
        }
        if (tL_chatBannedRights3.send_voices) {
            tL_chatBannedRights4.send_voices = true;
        }
        if (tL_chatBannedRights3.send_roundvideos) {
            tL_chatBannedRights4.send_roundvideos = true;
        }
        if (tL_chatBannedRights3.send_plain) {
            tL_chatBannedRights4.send_plain = true;
        }
        if (tL_chatBannedRights3.send_reactions) {
            tL_chatBannedRights4.send_reactions = true;
        }
        fg7.s1(this.a);
        this.Z1 = new rf3(this, 0, arrayList2);
        this.a2 = new rf3(this, 1, arrayList2);
        this.b2 = new rf3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.q2 = z2;
        this.Y1 = ae2.p0(chat);
        if (chat.linked_community_id != 0) {
            this.Q1 = fg7.s1(this.a).M0(Long.valueOf(chat.linked_community_id));
        }
        byte b2 = 2;
        if (ae2.y(2, this.Q1) && ae2.y(27, this.Q1) && z2) {
            long d = bh3.d((TLObject) arrayList2.get(0));
            this.h2 = d;
            fg7 s1 = fg7.s1(this.a);
            long j2 = this.Q1.id;
            lf3 lf3Var = new lf3(this, b);
            TL_communities.TL_communities_getParticipantJoinedChats tL_communities_getParticipantJoinedChats = new TL_communities.TL_communities_getParticipantJoinedChats();
            tL_communities_getParticipantJoinedChats.community = s1.h1(j2);
            tL_communities_getParticipantJoinedChats.participant = s1.j1(d);
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getParticipantJoinedChats, new hc((byte) 0), new td7(s1, lf3Var, b2));
        }
        if (ae2.w(2, chat)) {
            this.d2 = new boolean[arrayList2.size()];
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                TLRPC.ChannelParticipant channelParticipant = i4 < channelParticipantArr.length ? channelParticipantArr[i4] : null;
                if ((chat.creator || (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(channelParticipant instanceof TLRPC.TL_channelParticipantCreator))) && (!(channelParticipant instanceof TLRPC.TL_channelParticipantBanned) || (tL_chatBannedRights2 = channelParticipant.banned_rights) == null || !tL_chatBannedRights2.view_messages)) {
                    this.d2[i4] = true;
                }
                i4++;
            }
            this.e2 = new boolean[arrayList2.size()];
            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.m2;
            if (!tL_chatBannedRights5.send_messages || !tL_chatBannedRights5.send_media || !tL_chatBannedRights5.send_stickers || !tL_chatBannedRights5.send_gifs || !tL_chatBannedRights5.send_games || !tL_chatBannedRights5.send_inline || !tL_chatBannedRights5.embed_links || !tL_chatBannedRights5.send_polls || !tL_chatBannedRights5.send_reactions || !tL_chatBannedRights5.change_info || !tL_chatBannedRights5.invite_users || !tL_chatBannedRights5.pin_messages || ((!tL_chatBannedRights5.manage_topics && this.R1) || !tL_chatBannedRights5.send_photos || !tL_chatBannedRights5.send_videos || !tL_chatBannedRights5.send_roundvideos || !tL_chatBannedRights5.send_audios || !tL_chatBannedRights5.send_voices || !tL_chatBannedRights5.send_docs || !tL_chatBannedRights5.send_plain)) {
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    TLRPC.ChannelParticipant channelParticipant2 = i5 < channelParticipantArr.length ? channelParticipantArr[i5] : null;
                    if (!(arrayList2.get(i5) instanceof TLRPC.Chat)) {
                        if ((channelParticipant2 instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant2.banned_rights) != null) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = this.m2;
                            if (!tL_chatBannedRights.send_stickers) {
                            }
                            if (!tL_chatBannedRights.send_gifs) {
                            }
                            if (!tL_chatBannedRights.send_games) {
                            }
                            if (!tL_chatBannedRights.send_inline) {
                            }
                            if (!tL_chatBannedRights.embed_links) {
                                if (!tL_chatBannedRights.send_plain) {
                                    if (!tL_chatBannedRights6.embed_links) {
                                    }
                                }
                            }
                            if (!tL_chatBannedRights.send_polls) {
                            }
                            if (!tL_chatBannedRights.send_reactions) {
                            }
                            if (!tL_chatBannedRights.change_info) {
                            }
                            if (!tL_chatBannedRights.invite_users) {
                            }
                            if (!tL_chatBannedRights.pin_messages) {
                            }
                            if (!tL_chatBannedRights.manage_topics) {
                                if (!tL_chatBannedRights6.manage_topics) {
                                }
                            }
                            if (!tL_chatBannedRights.send_photos) {
                            }
                            if (!tL_chatBannedRights.send_videos) {
                            }
                            if (!tL_chatBannedRights.send_roundvideos) {
                            }
                            if (!tL_chatBannedRights.send_audios) {
                            }
                            if (!tL_chatBannedRights.send_voices) {
                            }
                            if (!tL_chatBannedRights.send_docs) {
                            }
                            if (!tL_chatBannedRights.send_plain) {
                                if (tL_chatBannedRights6.send_plain) {
                                }
                            }
                        }
                        if (this.d2[i5]) {
                            this.e2[i5] = true;
                            this.f2 = true;
                        }
                    }
                    i5++;
                }
            }
            this.o2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new j00((byte) 7)).collect(Collectors.toCollection(new nm1((byte) 0)));
            rf3 rf3Var = new rf3(this, 2, arrayList2);
            this.c2 = rf3Var;
            boolean[] zArr = this.d2;
            if (rf3Var.g != 0) {
                rf3Var.e = zArr;
                rf3Var.h();
                rf3Var.i();
            }
        } else {
            this.c2 = new rf3(this, 2, new ArrayList(0));
        }
        this.O1.O(false);
        this.k1.setTitle(E0());
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, this.n1.getClassGuid(), true, new lf3(this, (byte) 0), this.H0);
        this.O1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        boolean[] zArr;
        if (this.r2) {
            return this.t2 ? ue6.M0(2131751480, null) : this.u2 ? ue6.M0(2131751462, null) : ue6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.S1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.j2;
        if (iArr2 != null && this.l2) {
            if (!this.q2) {
                int i = 0;
                while (true) {
                    rf3 rf3Var = this.a2;
                    if (i >= rf3Var.g) {
                        break;
                    }
                    if (rf3Var.d[i] && ((zArr = rf3Var.e) == null || zArr[i])) {
                        iArr[0] = iArr[0] + this.j2[i];
                    }
                    i++;
                }
            } else if (this.t2) {
                for (int i2 : iArr2) {
                    iArr[0] = iArr[0] + i2;
                }
            }
        }
        return ue6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.m2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void U0(ArrayList arrayList, rf3 rf3Var) {
        boolean e = rf3Var.e();
        int i = rf3Var.g;
        byte b = rf3Var.a;
        if (e) {
            boolean d = rf3Var.d();
            String str = rf3Var.b;
            if (!d) {
                hdc A = hdc.A(b, str);
                A.M(rf3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = rf3Var.i;
            if (i2 <= 0) {
                i2 = rf3Var.e != null ? rf3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            hdc hdcVar = new hdc(36);
            hdcVar.d = b;
            hdcVar.m = str;
            hdcVar.p = valueOf;
            hdcVar.M(rf3Var.i > 0);
            hdcVar.f = rf3Var.f;
            hdcVar.E = new fc1((Object) this, (Object) rf3Var, (byte) 29);
            arrayList.add(hdcVar);
            if (rf3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = rf3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) rf3Var.c.get(i3);
                    hdc hdcVar2 = new hdc(37);
                    hdcVar2.d = (b << 24) | i3;
                    hdcVar2.H = tLObject;
                    hdcVar2.M(rf3Var.d[i3]);
                    hdcVar2.i = 1;
                    arrayList.add(hdcVar2);
                }
            }
        }
    }

    public final /* synthetic */ void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        byte b = 1;
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.j2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.-EL.stream(this.S1).filter(new mm1(inputPeer, b)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.k2 = false;
            this.l2 = true;
            S0();
        }
    }

    public final void W0() {
        if (this.l2) {
            S0();
            return;
        }
        if (this.k2) {
            return;
        }
        this.k2 = true;
        rf3 rf3Var = this.a2;
        int i = rf3Var.g;
        this.j2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < rf3Var.g; i2++) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            tL_messages_search.peer = fg7.l1(this.P1);
            tL_messages_search.q = "";
            TLRPC.InputPeer k1 = fg7.k1((TLObject) rf3Var.c.get(i2));
            tL_messages_search.from_id = k1;
            tL_messages_search.flags |= 1;
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_search.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new kh((Object) this, (Object) k1, i2, (Object) iArr, (byte) 3));
        }
    }

    public final void X0() {
        boolean z = this.X1;
        rf3 rf3Var = this.c2;
        if (z && rf3Var.e()) {
            this.v2 = rf3Var.i > 0;
        }
        if (this.X1 && rf3Var.e() && rf3Var.i == 0) {
            rf3Var.f();
        } else if (!this.X1 && rf3Var.e()) {
            if (this.v2 != (rf3Var.i > 0)) {
                rf3Var.f();
            }
        }
        if (this.X1 || !rf3Var.e()) {
            return;
        }
        this.v2 = rf3Var.i > 0;
    }

    @Override // yx0
    public final void Y() {
        Rect rect = gl.Q;
        ub9 ub9Var = this.j1;
        rect.set(0, 0, ub9Var.getMeasuredWidth(), ub9Var.getMeasuredHeight() - gl.M(34.0f));
        ub9Var.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(boolean z) {
        final byte b;
        rf3 rf3Var;
        final byte b2;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.h2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.g2 && (participantJoinedChats = this.i2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            atb atbVar = this.H0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.i2.creator_chat_ids;
            nf3 nf3Var = new nf3(this, b3);
            mf3 mf3Var = new mf3(this, b4);
            Pattern pattern = ij.a;
            LinearLayout i3 = nm9.i(context, 1);
            hd[] hdVarArr = new hd[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
            String M0 = ue6.M0(2131751912, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ue6.G(arrayList.size(), "CommunityBanWarningMessage", bh3.r(i2, j)));
            alertDialog$Builder.j(ue6.M0(2131753714, null), new m0(mf3Var, (byte) 13));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            alertDialog$Builder.n(i3);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                hd hdVar2 = hdVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = fg7.s1(i2).M0(l2);
                TLRPC.ChatFull N0 = fg7.s1(i2).N0(longValue);
                if (M02 == null) {
                    hdVar = hdVar2;
                } else {
                    o81 o81Var = new o81(atbVar, context, z3);
                    ((TextView) o81Var.c).setText(bh3.l(M02));
                    TextView textView = (TextView) o81Var.d;
                    if (N0 != null) {
                        i = size;
                        z2 = 0;
                        str = ue6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((ne0) o81Var.b).g(M02, new bc0(M02));
                    o81Var.setBackground(etb.L0(z2));
                    o81Var.setOnClickListener(new cg(hdVarArr, nf3Var, longValue, (byte) 0));
                    i3.addView(o81Var, vxe.o(-1, -2));
                    hdVar = hdVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            hd hdVar3 = hdVar;
            hdVarArr[b4] = hdVar3;
            hdVar3.show();
            TextView textView2 = (TextView) hdVar3.c(-1);
            if (textView2 != null) {
                cub.X(textView2, etb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.W1;
        if (runnable != null) {
            runnable.run();
        }
        rf3 rf3Var2 = this.Z1;
        int i5 = rf3Var2.i;
        String G = i5 > 0 ? ue6.G(i5, "UsersReported", new Object[0]) : "";
        rf3 rf3Var3 = this.c2;
        if (rf3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.X1;
            int i6 = rf3Var3.i;
            G = z4 ? G.concat(ue6.G(i6, "UsersRestricted", new Object[0])) : G.concat(ue6.G(i6, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.r2;
        boolean z6 = z5 && !this.t2;
        int i7 = rf3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.n1;
        if (isEmpty) {
            et2.u(null, z6 ? 2131746095 : 2131748203, p31.b0(eVar), i7, 36);
        } else {
            p31.b0(eVar).I(i7, ue6.M0(z6 ? 2131746095 : 2131748203, null), G).j();
        }
        if (j == 0 || !this.g2) {
            b = 0;
        } else {
            fg7 s1 = fg7.s1(this.a);
            long j2 = this.Q1.id;
            b = 0;
            aq0 aq0Var = new aq0(b);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j2);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new hc((byte) 0), new vy(s1, j2, aq0Var));
        }
        ArrayList arrayList2 = this.S1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: of3
            public final /* synthetic */ sf3 b;

            {
                this.b = this;
            }

            public final /* synthetic */ Predicate and(Predicate predicate) {
                byte b5 = b;
                return Predicate$-CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                byte b5 = b;
                return Predicate$-CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                byte b5 = b;
                return Predicate$-CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                byte b5 = b;
                sf3 sf3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b5) {
                    case 0:
                        long j3 = sf3Var.T1;
                        TLRPC.Peer peer = z77Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = z77Var.k.peer_id;
                        if (peer2 != null) {
                            long j4 = peer2.chat_id;
                            long j5 = sf3Var.T1;
                            if (j4 == (-j5) && j5 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = z77Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-sf3Var.T1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new j00((byte) 6)).collect(Collectors.toCollection(new nm1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: of3
            public final /* synthetic */ sf3 b;

            {
                this.b = this;
            }

            public final /* synthetic */ Predicate and(Predicate predicate) {
                byte b52 = b5;
                return Predicate$-CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                byte b52 = b5;
                return Predicate$-CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                byte b52 = b5;
                return Predicate$-CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                byte b52 = b5;
                sf3 sf3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b52) {
                    case 0:
                        long j3 = sf3Var.T1;
                        TLRPC.Peer peer = z77Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = z77Var.k.peer_id;
                        if (peer2 != null) {
                            long j4 = peer2.chat_id;
                            long j5 = sf3Var.T1;
                            if (j4 == (-j5) && j5 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = z77Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-sf3Var.T1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new j00((byte) 6)).collect(Collectors.toCollection(new nm1((byte) 0)));
        TLRPC.Chat chat = this.P1;
        rf3 rf3Var4 = this.a2;
        if (z5) {
            if (!this.u2) {
                rf3Var4.b(new iv2(this, arrayList3, arrayList4, b3));
            }
            rf3Var = rf3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                rf3Var = rf3Var4;
            } else {
                rf3Var = rf3Var4;
                fg7.s1(this.a).X(arrayList3, null, null, -chat.id, this.U1, false, this.V1);
            }
            if (!arrayList4.isEmpty()) {
                fg7.s1(this.a).X(arrayList4, null, null, this.T1, this.U1, true, this.V1);
            }
        }
        rf3Var3.c(new nf3(this, (byte) 3));
        int i8 = 0;
        while (true) {
            b2 = 2;
            if (i8 >= rf3Var2.g) {
                break;
            }
            if (rf3Var2.d[i8] && ((zArr = rf3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) rf3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: of3
                    public final /* synthetic */ sf3 b;

                    {
                        this.b = this;
                    }

                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        byte b52 = b2;
                        return Predicate$-CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        byte b52 = b2;
                        return Predicate$-CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        byte b52 = b2;
                        return Predicate$-CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        byte b52 = b2;
                        sf3 sf3Var = this.b;
                        z77 z77Var = (z77) obj;
                        switch (b52) {
                            case 0:
                                long j3 = sf3Var.T1;
                                TLRPC.Peer peer = z77Var.k.peer_id;
                                if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                                    break;
                                }
                                break;
                            case 1:
                                TLRPC.Peer peer2 = z77Var.k.peer_id;
                                if (peer2 != null) {
                                    long j4 = peer2.chat_id;
                                    long j5 = sf3Var.T1;
                                    if (j4 == (-j5) && j5 != 0) {
                                        break;
                                    }
                                }
                                break;
                            default:
                                TLRPC.Peer peer3 = z77Var.k.peer_id;
                                if (peer3 != null && peer3.chat_id != (-sf3Var.T1)) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }).filter(new mm1(tLObject, b2)).map(new j00((byte) 6)).collect(Collectors.toCollection(new nm1((byte) 0)));
                if (z5 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = fg7.l1(chat);
                    tL_messages_reportReaction.user_id = fg7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = fg7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = fg7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = fg7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
            i8++;
        }
        if (this.q2) {
            rf3Var.b(new nf3(this, (byte) 0));
        } else {
            rf3Var.c(new nf3(this, (byte) 1));
            this.b2.c(new nf3(this, b2));
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        SharedPreferences.Editor edit = fg7.s1(this.a).Y3.edit();
        edit.putBoolean("delete_report", this.Z1.a());
        edit.putBoolean("delete_deleteAll", this.a2.a());
        edit.putBoolean("delete_ban", !this.X1 && this.c2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // yx0
    public final void l0() {
        super.l0();
        int v0 = etb.v0(etb.a7, this.H0);
        if (v0 != this.x2) {
            this.x2 = v0;
            o0(v0);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        h31.e();
    }

    @Override // zy0
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof om2);
    }
}
