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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mg3 extends mz0 {
    public lfc O1;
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
    public final lg3 Z1;
    public final lg3 a2;
    public final lg3 b2;
    public final lg3 c2;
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
    public mg3(e eVar, TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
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
        o0(wtb.v0(wtb.a7, this.H0));
        this.t1 = true;
        F();
        this.E1 = true;
        this.r2 = z;
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, this.w1, i3, pl.M(63.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new hg3(this, (byte) 4));
        this.E1 = true;
        kg3 kg3Var = new kg3(this);
        kg3Var.m = false;
        kg3Var.C = false;
        kg3Var.o(k63.h);
        kg3Var.n(350L);
        this.j1.setItemAnimator(kg3Var);
        this.j1.y1();
        b61 b61Var = new b61(this.H0, getContext(), true);
        b61Var.f();
        b61Var.setText(qf6.M0(2131751470, null));
        b61Var.setOnClickListener(new s91(this, (byte) 28));
        this.b.addView(b61Var, sye.f(48.0f, -1, 87, pl.M(10.0f) + this.s0, 0, pl.M(10.0f) + this.s0, pl.M(10.0f)));
        this.P1 = chat;
        this.R1 = oe2.c0(chat);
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
        ah7.s1(this.a);
        this.Z1 = new lg3(this, 0, arrayList2);
        this.a2 = new lg3(this, 1, arrayList2);
        this.b2 = new lg3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.q2 = z2;
        this.Y1 = oe2.p0(chat);
        if (chat.linked_community_id != 0) {
            this.Q1 = ah7.s1(this.a).M0(Long.valueOf(chat.linked_community_id));
        }
        byte b2 = 2;
        if (oe2.y(2, this.Q1) && oe2.y(27, this.Q1) && z2) {
            long d = vh3.d((TLObject) arrayList2.get(0));
            this.h2 = d;
            ah7 s1 = ah7.s1(this.a);
            long j2 = this.Q1.id;
            fg3 fg3Var = new fg3(this, b);
            TL_communities.TL_communities_getParticipantJoinedChats tL_communities_getParticipantJoinedChats = new TL_communities.TL_communities_getParticipantJoinedChats();
            tL_communities_getParticipantJoinedChats.community = s1.h1(j2);
            tL_communities_getParticipantJoinedChats.participant = s1.j1(d);
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getParticipantJoinedChats, new qc((byte) 0), new ne7(s1, fg3Var, b2));
        }
        if (oe2.w(2, chat)) {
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
            this.o2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new x00((byte) 7)).collect(Collectors.toCollection(new bn1((byte) 0)));
            lg3 lg3Var = new lg3(this, 2, arrayList2);
            this.c2 = lg3Var;
            boolean[] zArr = this.d2;
            if (lg3Var.g != 0) {
                lg3Var.e = zArr;
                lg3Var.h();
                lg3Var.i();
            }
        } else {
            this.c2 = new lg3(this, 2, new ArrayList(0));
        }
        this.O1.O(false);
        this.k1.setTitle(E0());
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, this.n1.getClassGuid(), true, new fg3(this, (byte) 0), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        boolean[] zArr;
        if (this.r2) {
            return this.t2 ? qf6.M0(2131751480, null) : this.u2 ? qf6.M0(2131751462, null) : qf6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.S1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.j2;
        if (iArr2 != null && this.l2) {
            if (!this.q2) {
                int i = 0;
                while (true) {
                    lg3 lg3Var = this.a2;
                    if (i >= lg3Var.g) {
                        break;
                    }
                    if (lg3Var.d[i] && ((zArr = lg3Var.e) == null || zArr[i])) {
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
        return qf6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.m2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void U0(ArrayList arrayList, lg3 lg3Var) {
        boolean e = lg3Var.e();
        int i = lg3Var.g;
        byte b = lg3Var.a;
        if (e) {
            boolean d = lg3Var.d();
            String str = lg3Var.b;
            if (!d) {
                cec A = cec.A(b, str);
                A.M(lg3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = lg3Var.i;
            if (i2 <= 0) {
                i2 = lg3Var.e != null ? lg3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            cec cecVar = new cec(36);
            cecVar.d = b;
            cecVar.m = str;
            cecVar.p = valueOf;
            cecVar.M(lg3Var.i > 0);
            cecVar.f = lg3Var.f;
            cecVar.E = new sc1((Object) this, (Object) lg3Var, (byte) 29);
            arrayList.add(cecVar);
            if (lg3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = lg3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) lg3Var.c.get(i3);
                    cec cecVar2 = new cec(37);
                    cecVar2.d = (b << 24) | i3;
                    cecVar2.H = tLObject;
                    cecVar2.M(lg3Var.d[i3]);
                    cecVar2.i = 1;
                    arrayList.add(cecVar2);
                }
            }
        }
    }

    public final /* synthetic */ void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        byte b = 1;
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.j2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.-EL.stream(this.S1).filter(new an1(inputPeer, b)).count());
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
        lg3 lg3Var = this.a2;
        int i = lg3Var.g;
        this.j2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < lg3Var.g; i2++) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            tL_messages_search.peer = ah7.l1(this.P1);
            tL_messages_search.q = "";
            TLRPC.InputPeer k1 = ah7.k1((TLObject) lg3Var.c.get(i2));
            tL_messages_search.from_id = k1;
            tL_messages_search.flags |= 1;
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_search.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new th((Object) this, (Object) k1, i2, (Object) iArr, (byte) 3));
        }
    }

    public final void X0() {
        boolean z = this.X1;
        lg3 lg3Var = this.c2;
        if (z && lg3Var.e()) {
            this.v2 = lg3Var.i > 0;
        }
        if (this.X1 && lg3Var.e() && lg3Var.i == 0) {
            lg3Var.f();
        } else if (!this.X1 && lg3Var.e()) {
            if (this.v2 != (lg3Var.i > 0)) {
                lg3Var.f();
            }
        }
        if (this.X1 || !lg3Var.e()) {
            return;
        }
        this.v2 = lg3Var.i > 0;
    }

    @Override // ly0
    public final void Y() {
        Rect rect = pl.Q;
        mc9 mc9Var = this.j1;
        rect.set(0, 0, mc9Var.getMeasuredWidth(), mc9Var.getMeasuredHeight() - pl.M(34.0f));
        mc9Var.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(boolean z) {
        final byte b;
        lg3 lg3Var;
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
            stb stbVar = this.H0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.i2.creator_chat_ids;
            hg3 hg3Var = new hg3(this, b3);
            gg3 gg3Var = new gg3(this, b4);
            Pattern pattern = rj.a;
            LinearLayout i3 = ep9.i(context, 1);
            qd[] qdVarArr = new qd[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = qf6.M0(2131751912, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = pl.U2(qf6.G(arrayList.size(), "CommunityBanWarningMessage", vh3.r(i2, j)));
            alertDialog$Builder.j(qf6.M0(2131753714, null), new m0(gg3Var, (byte) 13));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            alertDialog$Builder.n(i3);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                qd qdVar2 = qdVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = ah7.s1(i2).M0(l2);
                TLRPC.ChatFull N0 = ah7.s1(i2).N0(longValue);
                if (M02 == null) {
                    qdVar = qdVar2;
                } else {
                    b91 b91Var = new b91(stbVar, context, z3);
                    ((TextView) b91Var.c).setText(vh3.l(M02));
                    TextView textView = (TextView) b91Var.d;
                    if (N0 != null) {
                        i = size;
                        z2 = 0;
                        str = qf6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((bf0) b91Var.b).g(M02, new pc0(M02));
                    b91Var.setBackground(wtb.L0(z2));
                    b91Var.setOnClickListener(new lg(qdVarArr, hg3Var, longValue, (byte) 0));
                    i3.addView(b91Var, sye.o(-1, -2));
                    qdVar = qdVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            qd qdVar3 = qdVar;
            qdVarArr[b4] = qdVar3;
            qdVar3.show();
            TextView textView2 = (TextView) qdVar3.c(-1);
            if (textView2 != null) {
                uub.X(textView2, wtb.q7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.W1;
        if (runnable != null) {
            runnable.run();
        }
        lg3 lg3Var2 = this.Z1;
        int i5 = lg3Var2.i;
        String G = i5 > 0 ? qf6.G(i5, "UsersReported", new Object[0]) : "";
        lg3 lg3Var3 = this.c2;
        if (lg3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.X1;
            int i6 = lg3Var3.i;
            G = z4 ? G.concat(qf6.G(i6, "UsersRestricted", new Object[0])) : G.concat(qf6.G(i6, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.r2;
        boolean z6 = z5 && !this.t2;
        int i7 = lg3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.n1;
        if (isEmpty) {
            zt2.v(null, z6 ? 2131746095 : 2131748203, c41.b0(eVar), i7, 36);
        } else {
            c41.b0(eVar).I(i7, qf6.M0(z6 ? 2131746095 : 2131748203, null), G).j();
        }
        if (j == 0 || !this.g2) {
            b = 0;
        } else {
            ah7 s1 = ah7.s1(this.a);
            long j2 = this.Q1.id;
            b = 0;
            nq0 nq0Var = new nq0(b);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j2);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new qc((byte) 0), new jz(s1, j2, nq0Var));
        }
        ArrayList arrayList2 = this.S1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ig3
            public final /* synthetic */ mg3 b;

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
                mg3 mg3Var = this.b;
                u87 u87Var = (u87) obj;
                switch (b5) {
                    case 0:
                        long j3 = mg3Var.T1;
                        TLRPC.Peer peer = u87Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = u87Var.k.peer_id;
                        if (peer2 != null) {
                            long j4 = peer2.chat_id;
                            long j5 = mg3Var.T1;
                            if (j4 == (-j5) && j5 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = u87Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-mg3Var.T1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new x00((byte) 6)).collect(Collectors.toCollection(new bn1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ig3
            public final /* synthetic */ mg3 b;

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
                mg3 mg3Var = this.b;
                u87 u87Var = (u87) obj;
                switch (b52) {
                    case 0:
                        long j3 = mg3Var.T1;
                        TLRPC.Peer peer = u87Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = u87Var.k.peer_id;
                        if (peer2 != null) {
                            long j4 = peer2.chat_id;
                            long j5 = mg3Var.T1;
                            if (j4 == (-j5) && j5 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = u87Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-mg3Var.T1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new x00((byte) 6)).collect(Collectors.toCollection(new bn1((byte) 0)));
        TLRPC.Chat chat = this.P1;
        lg3 lg3Var4 = this.a2;
        if (z5) {
            if (!this.u2) {
                lg3Var4.b(new cw2(this, arrayList3, arrayList4, b3));
            }
            lg3Var = lg3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                lg3Var = lg3Var4;
            } else {
                lg3Var = lg3Var4;
                ah7.s1(this.a).X(arrayList3, null, null, -chat.id, this.U1, false, this.V1);
            }
            if (!arrayList4.isEmpty()) {
                ah7.s1(this.a).X(arrayList4, null, null, this.T1, this.U1, true, this.V1);
            }
        }
        lg3Var3.c(new hg3(this, (byte) 3));
        int i8 = 0;
        while (true) {
            b2 = 2;
            if (i8 >= lg3Var2.g) {
                break;
            }
            if (lg3Var2.d[i8] && ((zArr = lg3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) lg3Var2.c.get(i8);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ig3
                    public final /* synthetic */ mg3 b;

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
                        mg3 mg3Var = this.b;
                        u87 u87Var = (u87) obj;
                        switch (b52) {
                            case 0:
                                long j3 = mg3Var.T1;
                                TLRPC.Peer peer = u87Var.k.peer_id;
                                if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                                    break;
                                }
                                break;
                            case 1:
                                TLRPC.Peer peer2 = u87Var.k.peer_id;
                                if (peer2 != null) {
                                    long j4 = peer2.chat_id;
                                    long j5 = mg3Var.T1;
                                    if (j4 == (-j5) && j5 != 0) {
                                        break;
                                    }
                                }
                                break;
                            default:
                                TLRPC.Peer peer3 = u87Var.k.peer_id;
                                if (peer3 != null && peer3.chat_id != (-mg3Var.T1)) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }).filter(new an1(tLObject, b2)).map(new x00((byte) 6)).collect(Collectors.toCollection(new bn1((byte) 0)));
                if (z5 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = ah7.l1(chat);
                    tL_messages_reportReaction.user_id = ah7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = ah7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = ah7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = ah7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
            i8++;
        }
        if (this.q2) {
            lg3Var.b(new hg3(this, (byte) 0));
        } else {
            lg3Var.c(new hg3(this, (byte) 1));
            this.b2.c(new hg3(this, b2));
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        SharedPreferences.Editor edit = ah7.s1(this.a).a4.edit();
        edit.putBoolean("delete_report", this.Z1.a());
        edit.putBoolean("delete_deleteAll", this.a2.a());
        edit.putBoolean("delete_ban", !this.X1 && this.c2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        int v0 = wtb.v0(wtb.a7, this.H0);
        if (v0 != this.x2) {
            this.x2 = v0;
            o0(v0);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        u31.e();
    }

    @Override // mz0
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof dn2);
    }
}
