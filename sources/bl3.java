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
import org.telegram.tlgen.TLMethod_channels_reportSpam;
import org.telegram.tlgen.TLMethod_communities_getParticipantJoinedChats;
import org.telegram.tlgen.TLMethod_communities_toggleParticipantBanned;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bl3 extends k11 {
    public int A2;
    public suc R1;
    public final TLRPC.Chat S1;
    public final TLRPC.Chat T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final al3 c2;
    public final al3 d2;
    public final al3 e2;
    public final al3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public TL_communities.ParticipantJoinedChats l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final TLRPC.TL_chatBannedRights p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final ArrayList r2;
    public boolean s2;
    public final boolean t2;
    public final boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public float z2;

    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c1, code lost:
    
        if (r5.send_stickers == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02c9, code lost:
    
        if (r5.send_gifs == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02d1, code lost:
    
        if (r5.send_games == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02d9, code lost:
    
        if (r5.send_inline == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02e9, code lost:
    
        if (r5.send_plain == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f1, code lost:
    
        if (r5.send_polls == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02f9, code lost:
    
        if (r5.send_reactions == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0301, code lost:
    
        if (r5.change_info == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0309, code lost:
    
        if (r5.invite_users == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0311, code lost:
    
        if (r5.pin_messages == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x031d, code lost:
    
        if (r19.U1 != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0325, code lost:
    
        if (r5.send_photos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x032d, code lost:
    
        if (r5.send_videos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0335, code lost:
    
        if (r5.send_roundvideos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x033d, code lost:
    
        if (r5.send_audios == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0345, code lost:
    
        if (r5.send_voices == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x034d, code lost:
    
        if (r5.send_docs == false) goto L234;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bl3(e eVar, TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        this.a2 = false;
        this.n2 = false;
        this.o2 = false;
        byte b = 1;
        this.s2 = true;
        this.v2 = true;
        this.w2 = false;
        this.x2 = false;
        this.z2 = 10.0f;
        o0(l8c.u0(l8c.U6, this.K0));
        this.w1 = true;
        E();
        this.H1 = true;
        this.u2 = z;
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, this.z1, i3, cn.M(63.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new vk3(this, (byte) 4));
        this.H1 = true;
        zk3 zk3Var = new zk3(this);
        zk3Var.m = false;
        zk3Var.C = false;
        zk3Var.o(m93.h);
        zk3Var.n(350L);
        this.m1.setItemAnimator(zk3Var);
        this.m1.z1();
        f81 f81Var = new f81(this.K0, getContext(), true);
        f81Var.f();
        f81Var.setText(xo6.M0(2131751436, null));
        f81Var.setOnClickListener(new xk3(this, (byte) 0));
        this.b.addView(f81Var, mgf.f(48.0f, -1, 87, cn.M(10.0f) + this.v0, 0, cn.M(10.0f) + this.v0, cn.M(10.0f)));
        this.S1 = chat;
        this.U1 = hh2.c0(chat);
        this.V1 = arrayList;
        this.W1 = j;
        this.X1 = i;
        this.Y1 = i2;
        this.Z1 = runnable;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat.default_banned_rights;
        this.p2 = tL_chatBannedRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
        this.q2 = tL_chatBannedRights4;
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
        pq7.v1(this.a);
        this.c2 = new al3(this, 0, arrayList2);
        this.d2 = new al3(this, 1, arrayList2);
        byte b2 = 3;
        this.e2 = new al3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.t2 = z2;
        this.b2 = hh2.p0(chat);
        if (chat.linked_community_id != 0) {
            this.T1 = pq7.v1(this.a).N0(Long.valueOf(chat.linked_community_id));
        }
        if (hh2.y(2, this.T1) && hh2.y(27, this.T1) && z2) {
            long d = km3.d((TLObject) arrayList2.get(0));
            this.k2 = d;
            pq7 v1 = pq7.v1(this.a);
            long j2 = this.T1.id;
            tk3 tk3Var = new tk3(this, b);
            TLMethod_communities_getParticipantJoinedChats tLMethod_communities_getParticipantJoinedChats = new TLMethod_communities_getParticipantJoinedChats();
            tLMethod_communities_getParticipantJoinedChats.community = v1.i1(j2);
            tLMethod_communities_getParticipantJoinedChats.participant = v1.m1(d);
            v1.getConnectionsManager().sendRequestTyped(tLMethod_communities_getParticipantJoinedChats, new oc((byte) 0), new nn7(v1, tk3Var, b2));
        }
        if (hh2.w(2, chat)) {
            this.g2 = new boolean[arrayList2.size()];
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                TLRPC.ChannelParticipant channelParticipant = i4 < channelParticipantArr.length ? channelParticipantArr[i4] : null;
                if ((chat.creator || (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(channelParticipant instanceof TLRPC.TL_channelParticipantCreator))) && (!(channelParticipant instanceof TLRPC.TL_channelParticipantBanned) || (tL_chatBannedRights2 = channelParticipant.banned_rights) == null || !tL_chatBannedRights2.view_messages)) {
                    this.g2[i4] = true;
                }
                i4++;
            }
            this.h2 = new boolean[arrayList2.size()];
            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.p2;
            if (!tL_chatBannedRights5.send_messages || !tL_chatBannedRights5.send_media || !tL_chatBannedRights5.send_stickers || !tL_chatBannedRights5.send_gifs || !tL_chatBannedRights5.send_games || !tL_chatBannedRights5.send_inline || !tL_chatBannedRights5.embed_links || !tL_chatBannedRights5.send_polls || !tL_chatBannedRights5.send_reactions || !tL_chatBannedRights5.change_info || !tL_chatBannedRights5.invite_users || !tL_chatBannedRights5.pin_messages || ((!tL_chatBannedRights5.manage_topics && this.U1) || !tL_chatBannedRights5.send_photos || !tL_chatBannedRights5.send_videos || !tL_chatBannedRights5.send_roundvideos || !tL_chatBannedRights5.send_audios || !tL_chatBannedRights5.send_voices || !tL_chatBannedRights5.send_docs || !tL_chatBannedRights5.send_plain)) {
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    TLRPC.ChannelParticipant channelParticipant2 = i5 < channelParticipantArr.length ? channelParticipantArr[i5] : null;
                    if (!(arrayList2.get(i5) instanceof TLRPC.Chat)) {
                        if ((channelParticipant2 instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant2.banned_rights) != null) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = this.p2;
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
                        if (this.g2[i5]) {
                            this.h2[i5] = true;
                            this.i2 = true;
                        }
                    }
                    i5++;
                }
            }
            this.r2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new m20((byte) 7)).collect(Collectors.toCollection(new bp1((byte) 0)));
            al3 al3Var = new al3(this, 2, arrayList2);
            this.f2 = al3Var;
            boolean[] zArr = this.g2;
            if (al3Var.g != 0) {
                al3Var.e = zArr;
                al3Var.h();
                al3Var.i();
            }
        } else {
            this.f2 = new al3(this, 2, new ArrayList(0));
        }
        this.R1.O(false);
        this.n1.setTitle(F0());
    }

    @Override // k11
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof cq2);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, this.q1.getClassGuid(), true, new tk3(this, (byte) 0), this.K0);
        this.R1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        boolean[] zArr;
        if (this.u2) {
            return this.w2 ? xo6.M0(2131751446, null) : this.x2 ? xo6.M0(2131751428, null) : xo6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (!this.t2) {
                int i = 0;
                while (true) {
                    al3 al3Var = this.d2;
                    if (i >= al3Var.g) {
                        break;
                    }
                    if (al3Var.d[i] && ((zArr = al3Var.e) == null || zArr[i])) {
                        iArr[0] = iArr[0] + this.m2[i];
                    }
                    i++;
                }
            } else if (this.w2) {
                for (int i2 : iArr2) {
                    iArr[0] = iArr[0] + i2;
                }
            }
        }
        return xo6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void V0(ArrayList arrayList, al3 al3Var) {
        boolean e = al3Var.e();
        int i = al3Var.g;
        byte b = al3Var.a;
        if (e) {
            boolean d = al3Var.d();
            String str = al3Var.b;
            if (!d) {
                htc A = htc.A(b, str);
                A.N(al3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = al3Var.i;
            if (i2 <= 0) {
                i2 = al3Var.e != null ? al3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            htc htcVar = new htc(36);
            htcVar.d = b;
            htcVar.m = str;
            htcVar.p = valueOf;
            htcVar.N(al3Var.i > 0);
            htcVar.f = al3Var.f;
            htcVar.E = new ve1((Object) this, (Object) al3Var, (byte) 29);
            arrayList.add(htcVar);
            if (al3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = al3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) al3Var.c.get(i3);
                    htc htcVar2 = new htc(37);
                    htcVar2.d = (b << 24) | i3;
                    htcVar2.H = tLObject;
                    htcVar2.N(al3Var.d[i3]);
                    htcVar2.i = 1;
                    arrayList.add(htcVar2);
                }
            }
        }
    }

    public final /* synthetic */ void W0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        byte b = 1;
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.m2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.-EL.stream(this.V1).filter(new ap1(inputPeer, b)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            T0();
        }
    }

    public final void X0() {
        if (this.o2) {
            T0();
            return;
        }
        if (this.n2) {
            return;
        }
        this.n2 = true;
        al3 al3Var = this.d2;
        int i = al3Var.g;
        this.m2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < al3Var.g; i2++) {
            TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
            tLMethod_messages_search.peer = pq7.o1(this.S1);
            tLMethod_messages_search.q = "";
            TLRPC.InputPeer n1 = pq7.n1((TLObject) al3Var.c.get(i2));
            tLMethod_messages_search.from_id = n1;
            tLMethod_messages_search.flags |= 1;
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tLMethod_messages_search.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_search, new gj((Object) this, (Object) n1, i2, (Object) iArr, (byte) 3));
        }
    }

    @Override // i01
    public final void Y() {
        Rect rect = cn.Q;
        uo9 uo9Var = this.m1;
        rect.set(0, 0, uo9Var.getMeasuredWidth(), uo9Var.getMeasuredHeight() - cn.M(34.0f));
        uo9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z = this.a2;
        al3 al3Var = this.f2;
        if (z && al3Var.e()) {
            this.y2 = al3Var.i > 0;
        }
        if (this.a2 && al3Var.e() && al3Var.i == 0) {
            al3Var.f();
        } else if (!this.a2 && al3Var.e()) {
            if (this.y2 != (al3Var.i > 0)) {
                al3Var.f();
            }
        }
        if (this.a2 || !al3Var.e()) {
            return;
        }
        this.y2 = al3Var.i > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(boolean z) {
        final byte b;
        al3 al3Var;
        final byte b2;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.k2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.j2 && (participantJoinedChats = this.l2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            h8c h8cVar = this.K0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            vk3 vk3Var = new vk3(this, b3);
            uk3 uk3Var = new uk3(this, b4);
            Pattern pattern = el.a;
            LinearLayout j2 = dg9.j(context, 1);
            ef[] efVarArr = new ef[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            String M0 = xo6.M0(2131751878, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(xo6.G(arrayList.size(), "CommunityBanWarningMessage", km3.r(i2, j)));
            alertDialog$Builder.j(xo6.M0(2131753683, null), new l0(uk3Var, (byte) 15));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Long l = arrayList.get(i3);
                i3++;
                Long l2 = l;
                ef efVar2 = efVar;
                long longValue = l2.longValue();
                TLRPC.Chat N0 = pq7.v1(i2).N0(l2);
                TLRPC.ChatFull O0 = pq7.v1(i2).O0(longValue);
                if (N0 == null) {
                    efVar = efVar2;
                } else {
                    fb1 fb1Var = new fb1(h8cVar, context, z3);
                    ((TextView) fb1Var.c).setText(km3.l(N0));
                    TextView textView = (TextView) fb1Var.d;
                    if (O0 != null) {
                        i = size;
                        z2 = 0;
                        str = xo6.G(O0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((yg0) fb1Var.b).g(N0, new le0(N0));
                    fb1Var.setBackground(l8c.L0(z2));
                    fb1Var.setOnClickListener(new yh(efVarArr, vk3Var, longValue, (byte) 0));
                    j2.addView(fb1Var, mgf.o(-1, -2));
                    efVar = efVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            ef efVar3 = efVar;
            efVarArr[b4] = efVar3;
            efVar3.show();
            TextView textView2 = (TextView) efVar3.d(-1);
            if (textView2 != null) {
                n9c.X(textView2, l8c.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        al3 al3Var2 = this.c2;
        int i4 = al3Var2.i;
        String G = i4 > 0 ? xo6.G(i4, "UsersReported", new Object[0]) : "";
        al3 al3Var3 = this.f2;
        if (al3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.a2;
            int i5 = al3Var3.i;
            G = z4 ? G.concat(xo6.G(i5, "UsersRestricted", new Object[0])) : G.concat(xo6.G(i5, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.u2;
        boolean z6 = z5 && !this.w2;
        int i6 = al3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.q1;
        if (isEmpty) {
            ax2.v(null, z6 ? 2131745942 : 2131748091, d61.b0(eVar), i6, 36);
        } else {
            d61.b0(eVar).I(i6, xo6.M0(z6 ? 2131745942 : 2131748091, null), G).j();
        }
        if (j == 0 || !this.j2) {
            b = 0;
        } else {
            pq7 v1 = pq7.v1(this.a);
            long j3 = this.T1.id;
            b = 0;
            os0 os0Var = new os0(b);
            TLMethod_communities_toggleParticipantBanned tLMethod_communities_toggleParticipantBanned = new TLMethod_communities_toggleParticipantBanned();
            tLMethod_communities_toggleParticipantBanned.community = v1.i1(j3);
            tLMethod_communities_toggleParticipantBanned.participant = v1.m1(j);
            tLMethod_communities_toggleParticipantBanned.unban = false;
            v1.getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleParticipantBanned, new oc((byte) 0), new a10(v1, j3, os0Var));
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: wk3
            public final /* synthetic */ bl3 b;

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
                bl3 bl3Var = this.b;
                fi7 fi7Var = (fi7) obj;
                switch (b5) {
                    case 0:
                        long j4 = bl3Var.W1;
                        TLRPC.Peer peer = fi7Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = fi7Var.k.peer_id;
                        if (peer2 != null) {
                            long j5 = peer2.chat_id;
                            long j6 = bl3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = fi7Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-bl3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new m20((byte) 6)).collect(Collectors.toCollection(new bp1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: wk3
            public final /* synthetic */ bl3 b;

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
                bl3 bl3Var = this.b;
                fi7 fi7Var = (fi7) obj;
                switch (b52) {
                    case 0:
                        long j4 = bl3Var.W1;
                        TLRPC.Peer peer = fi7Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = fi7Var.k.peer_id;
                        if (peer2 != null) {
                            long j5 = peer2.chat_id;
                            long j6 = bl3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = fi7Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-bl3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new m20((byte) 6)).collect(Collectors.toCollection(new bp1((byte) 0)));
        TLRPC.Chat chat = this.S1;
        al3 al3Var4 = this.d2;
        if (z5) {
            if (!this.x2) {
                al3Var4.b(new ez2(this, arrayList3, arrayList4, b3));
            }
            al3Var = al3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                al3Var = al3Var4;
            } else {
                al3Var = al3Var4;
                pq7.v1(this.a).X(arrayList3, null, null, -chat.id, this.X1, false, this.Y1);
            }
            if (!arrayList4.isEmpty()) {
                pq7.v1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        al3Var3.c(new vk3(this, (byte) 3));
        int i7 = 0;
        while (true) {
            b2 = 2;
            if (i7 >= al3Var2.g) {
                break;
            }
            if (al3Var2.d[i7] && ((zArr = al3Var2.e) == null || zArr[i7])) {
                TLObject tLObject = (TLObject) al3Var2.c.get(i7);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: wk3
                    public final /* synthetic */ bl3 b;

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
                        bl3 bl3Var = this.b;
                        fi7 fi7Var = (fi7) obj;
                        switch (b52) {
                            case 0:
                                long j4 = bl3Var.W1;
                                TLRPC.Peer peer = fi7Var.k.peer_id;
                                if ((peer != null && peer.chat_id != (-j4)) || j4 == 0) {
                                    break;
                                }
                                break;
                            case 1:
                                TLRPC.Peer peer2 = fi7Var.k.peer_id;
                                if (peer2 != null) {
                                    long j5 = peer2.chat_id;
                                    long j6 = bl3Var.W1;
                                    if (j5 == (-j6) && j6 != 0) {
                                        break;
                                    }
                                }
                                break;
                            default:
                                TLRPC.Peer peer3 = fi7Var.k.peer_id;
                                if (peer3 != null && peer3.chat_id != (-bl3Var.W1)) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }).filter(new ap1(tLObject, b2)).map(new m20((byte) 6)).collect(Collectors.toCollection(new bp1((byte) 0)));
                if (z5 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = pq7.o1(chat);
                    tL_messages_reportReaction.user_id = pq7.v1(this.a).t1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLMethod_channels_reportSpam tLMethod_channels_reportSpam = new TLMethod_channels_reportSpam();
                    tLMethod_channels_reportSpam.channel = pq7.j1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tLMethod_channels_reportSpam.participant = pq7.q1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tLMethod_channels_reportSpam.participant = pq7.o1((TLRPC.Chat) tLObject);
                    }
                    tLMethod_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_reportSpam, null);
                }
            }
            i7++;
        }
        if (this.t2) {
            al3Var.b(new vk3(this, (byte) 0));
        } else {
            al3Var.c(new vk3(this, (byte) 1));
            this.e2.c(new vk3(this, b2));
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        SharedPreferences.Editor edit = pq7.v1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        edit.putBoolean("delete_ban", !this.a2 && this.f2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // i01
    public final void l0() {
        super.l0();
        int u0 = l8c.u0(l8c.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            o0(u0);
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        w51.e();
    }
}
