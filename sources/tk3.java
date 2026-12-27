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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tk3 extends e11 {
    public int A2;
    public wde R1;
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
    public final sk3 c2;
    public final sk3 d2;
    public final sk3 e2;
    public final sk3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public yic l2;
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
    public tk3(e eVar, TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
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
        p0(ord.u0(ord.U6, this.K0));
        this.w1 = true;
        D();
        this.H1 = true;
        this.u2 = z;
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, this.z1, i3, an.M(63.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new nk3(this, (byte) 4));
        this.H1 = true;
        rk3 rk3Var = new rk3(this);
        rk3Var.m = false;
        rk3Var.C = false;
        rk3Var.o(d93.h);
        rk3Var.n(350L);
        this.m1.setItemAnimator(rk3Var);
        this.m1.z1();
        z71 z71Var = new z71(this.K0, getContext(), true);
        z71Var.f();
        z71Var.setText(qo6.M0(2131751436, null));
        z71Var.setOnClickListener(new pk3(this, (byte) 0));
        this.b.addView(z71Var, tzg.f(48.0f, -1, 87, an.M(10.0f) + this.v0, 0, an.M(10.0f) + this.v0, an.M(10.0f)));
        this.S1 = chat;
        this.U1 = yg2.c0(chat);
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
        kq7.w1(this.a);
        this.c2 = new sk3(this, 0, arrayList2);
        this.d2 = new sk3(this, 1, arrayList2);
        byte b2 = 3;
        this.e2 = new sk3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.t2 = z2;
        this.b2 = yg2.p0(chat);
        if (chat.linked_community_id != 0) {
            this.T1 = kq7.w1(this.a).O0(Long.valueOf(chat.linked_community_id));
        }
        if (yg2.y(2, this.T1) && yg2.y(27, this.T1) && z2) {
            long d = dm3.d((TLObject) arrayList2.get(0));
            this.k2 = d;
            kq7 w1 = kq7.w1(this.a);
            long j2 = this.T1.id;
            lk3 lk3Var = new lk3(this, b);
            o0d o0dVar = new o0d();
            o0dVar.community = w1.j1(j2);
            o0dVar.participant = w1.n1(d);
            w1.getConnectionsManager().sendRequestTyped(o0dVar, new oc((byte) 0), new en7(w1, lk3Var, b2));
        }
        if (yg2.w(2, chat)) {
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
            this.r2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new k20((byte) 7)).collect(Collectors.toCollection(new vo1((byte) 0)));
            sk3 sk3Var = new sk3(this, 2, arrayList2);
            this.f2 = sk3Var;
            boolean[] zArr = this.g2;
            if (sk3Var.g != 0) {
                sk3Var.e = zArr;
                sk3Var.h();
                sk3Var.i();
            }
        } else {
            this.f2 = new sk3(this, 2, new ArrayList(0));
        }
        this.R1.O(false);
        this.n1.setTitle(F0());
    }

    @Override // e11
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof up2);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, this.q1.getClassGuid(), true, new lk3(this, (byte) 0), this.K0);
        this.R1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        boolean[] zArr;
        if (this.u2) {
            return this.w2 ? qo6.M0(2131751446, null) : this.x2 ? qo6.M0(2131751428, null) : qo6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (!this.t2) {
                int i = 0;
                while (true) {
                    sk3 sk3Var = this.d2;
                    if (i >= sk3Var.g) {
                        break;
                    }
                    if (sk3Var.d[i] && ((zArr = sk3Var.e) == null || zArr[i])) {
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
        return qo6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void V0(ArrayList arrayList, sk3 sk3Var) {
        boolean e = sk3Var.e();
        int i = sk3Var.g;
        byte b = sk3Var.a;
        if (e) {
            boolean d = sk3Var.d();
            String str = sk3Var.b;
            if (!d) {
                lce A = lce.A(b, str);
                A.N(sk3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = sk3Var.i;
            if (i2 <= 0) {
                i2 = sk3Var.e != null ? sk3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            lce lceVar = new lce(36);
            lceVar.d = b;
            lceVar.m = str;
            lceVar.p = valueOf;
            lceVar.N(sk3Var.i > 0);
            lceVar.f = sk3Var.f;
            lceVar.E = new pe1((Object) this, (Object) sk3Var, (byte) 29);
            arrayList.add(lceVar);
            if (sk3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = sk3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) sk3Var.c.get(i3);
                    lce lceVar2 = new lce(37);
                    lceVar2.d = (b << 24) | i3;
                    lceVar2.H = tLObject;
                    lceVar2.N(sk3Var.d[i3]);
                    lceVar2.i = 1;
                    arrayList.add(lceVar2);
                }
            }
        }
    }

    public final /* synthetic */ void W0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        byte b = 1;
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.m2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.-EL.stream(this.V1).filter(new uo1(inputPeer, b)).count());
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
        sk3 sk3Var = this.d2;
        int i = sk3Var.g;
        this.m2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < sk3Var.g; i2++) {
            pad padVar = new pad();
            padVar.peer = kq7.p1(this.S1);
            padVar.q = "";
            TLRPC.InputPeer o1 = kq7.o1((TLObject) sk3Var.c.get(i2));
            padVar.from_id = o1;
            padVar.flags |= 1;
            padVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            padVar.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(padVar, new fj((Object) this, (Object) o1, i2, (Object) iArr, (byte) 3));
        }
    }

    @Override // d01
    public final void Y() {
        Rect rect = an.Q;
        oo9 oo9Var = this.m1;
        rect.set(0, 0, oo9Var.getMeasuredWidth(), oo9Var.getMeasuredHeight() - an.M(34.0f));
        oo9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z = this.a2;
        sk3 sk3Var = this.f2;
        if (z && sk3Var.e()) {
            this.y2 = sk3Var.i > 0;
        }
        if (this.a2 && sk3Var.e() && sk3Var.i == 0) {
            sk3Var.f();
        } else if (!this.a2 && sk3Var.e()) {
            if (this.y2 != (sk3Var.i > 0)) {
                sk3Var.f();
            }
        }
        if (this.a2 || !sk3Var.e()) {
            return;
        }
        this.y2 = sk3Var.i > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(boolean z) {
        final byte b;
        sk3 sk3Var;
        final byte b2;
        boolean[] zArr;
        yic yicVar;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.k2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.j2 && (yicVar = this.l2) != null && !yicVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            krd krdVar = this.K0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            nk3 nk3Var = new nk3(this, b3);
            mk3 mk3Var = new mk3(this, b4);
            Pattern pattern = dl.a;
            LinearLayout j2 = de9.j(context, 1);
            df[] dfVarArr = new df[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            String M0 = qo6.M0(2131751878, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(qo6.G(arrayList.size(), "CommunityBanWarningMessage", dm3.r(i2, j)));
            alertDialog$Builder.j(qo6.M0(2131753683, null), new l0(mk3Var, (byte) 15));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Long l = arrayList.get(i3);
                i3++;
                Long l2 = l;
                df dfVar2 = dfVar;
                long longValue = l2.longValue();
                TLRPC.Chat O0 = kq7.w1(i2).O0(l2);
                TLRPC.ChatFull P0 = kq7.w1(i2).P0(longValue);
                if (O0 == null) {
                    dfVar = dfVar2;
                } else {
                    za1 za1Var = new za1(krdVar, context, z3);
                    ((TextView) za1Var.c).setText(dm3.l(O0));
                    TextView textView = (TextView) za1Var.d;
                    if (P0 != null) {
                        i = size;
                        z2 = 0;
                        str = qo6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((vg0) za1Var.b).g(O0, new je0(O0));
                    za1Var.setBackground(ord.L0(z2));
                    za1Var.setOnClickListener(new xh(dfVarArr, nk3Var, longValue, (byte) 0));
                    j2.addView(za1Var, tzg.o(-1, -2));
                    dfVar = dfVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            df dfVar3 = dfVar;
            dfVarArr[b4] = dfVar3;
            dfVar3.show();
            TextView textView2 = (TextView) dfVar3.d(-1);
            if (textView2 != null) {
                qsd.X(textView2, ord.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        sk3 sk3Var2 = this.c2;
        int i4 = sk3Var2.i;
        String G = i4 > 0 ? qo6.G(i4, "UsersReported", new Object[0]) : "";
        sk3 sk3Var3 = this.f2;
        if (sk3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.a2;
            int i5 = sk3Var3.i;
            G = z4 ? G.concat(qo6.G(i5, "UsersRestricted", new Object[0])) : G.concat(qo6.G(i5, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.u2;
        boolean z6 = z5 && !this.w2;
        int i6 = sk3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.q1;
        if (isEmpty) {
            sw2.v(null, z6 ? 2131745945 : 2131748094, x51.b0(eVar), i6, 36);
        } else {
            x51.b0(eVar).I(i6, qo6.M0(z6 ? 2131745945 : 2131748094, null), G).j();
        }
        if (j == 0 || !this.j2) {
            b = 0;
        } else {
            kq7 w1 = kq7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            js0 js0Var = new js0(b);
            s0d s0dVar = new s0d();
            s0dVar.community = w1.j1(j3);
            s0dVar.participant = w1.n1(j);
            s0dVar.unban = false;
            w1.getConnectionsManager().sendRequestTyped(s0dVar, new oc((byte) 0), new y00(w1, j3, js0Var));
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ok3
            public final /* synthetic */ tk3 b;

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
                tk3 tk3Var = this.b;
                vh7 vh7Var = (vh7) obj;
                switch (b5) {
                    case 0:
                        long j4 = tk3Var.W1;
                        TLRPC.Peer peer = vh7Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = vh7Var.k.peer_id;
                        if (peer2 != null) {
                            long j5 = peer2.chat_id;
                            long j6 = tk3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = vh7Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-tk3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new k20((byte) 6)).collect(Collectors.toCollection(new vo1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ok3
            public final /* synthetic */ tk3 b;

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
                tk3 tk3Var = this.b;
                vh7 vh7Var = (vh7) obj;
                switch (b52) {
                    case 0:
                        long j4 = tk3Var.W1;
                        TLRPC.Peer peer = vh7Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = vh7Var.k.peer_id;
                        if (peer2 != null) {
                            long j5 = peer2.chat_id;
                            long j6 = tk3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = vh7Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-tk3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new k20((byte) 6)).collect(Collectors.toCollection(new vo1((byte) 0)));
        TLRPC.Chat chat = this.S1;
        sk3 sk3Var4 = this.d2;
        if (z5) {
            if (!this.x2) {
                sk3Var4.b(new wy2(this, arrayList3, arrayList4, (byte) 6));
            }
            sk3Var = sk3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                sk3Var = sk3Var4;
            } else {
                sk3Var = sk3Var4;
                kq7.w1(this.a).X(arrayList3, null, null, -chat.id, this.X1, false, this.Y1);
            }
            if (!arrayList4.isEmpty()) {
                kq7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        sk3Var3.c(new nk3(this, (byte) 3));
        int i7 = 0;
        while (true) {
            b2 = 2;
            if (i7 >= sk3Var2.g) {
                break;
            }
            if (sk3Var2.d[i7] && ((zArr = sk3Var2.e) == null || zArr[i7])) {
                TLObject tLObject = (TLObject) sk3Var2.c.get(i7);
                if (z5) {
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        int intValue = ((Integer) obj).intValue();
                        aad aadVar = new aad();
                        aadVar.peer = kq7.p1(chat);
                        aadVar.id = intValue;
                        aadVar.reaction_peer = kq7.o1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(aadVar, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ok3
                        public final /* synthetic */ tk3 b;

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
                        public final boolean test(Object obj2) {
                            byte b52 = b2;
                            tk3 tk3Var = this.b;
                            vh7 vh7Var = (vh7) obj2;
                            switch (b52) {
                                case 0:
                                    long j4 = tk3Var.W1;
                                    TLRPC.Peer peer = vh7Var.k.peer_id;
                                    if ((peer != null && peer.chat_id != (-j4)) || j4 == 0) {
                                        break;
                                    }
                                    break;
                                case 1:
                                    TLRPC.Peer peer2 = vh7Var.k.peer_id;
                                    if (peer2 != null) {
                                        long j5 = peer2.chat_id;
                                        long j6 = tk3Var.W1;
                                        if (j5 == (-j6) && j6 != 0) {
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    TLRPC.Peer peer3 = vh7Var.k.peer_id;
                                    if (peer3 != null && peer3.chat_id != (-tk3Var.W1)) {
                                        break;
                                    }
                                    break;
                            }
                            return true;
                        }
                    }).filter(new uo1(tLObject, b2)).map(new k20((byte) 6)).collect(Collectors.toCollection(new vo1((byte) 0)));
                    fzc fzcVar = new fzc();
                    fzcVar.id = new ArrayList<>();
                    fzcVar.channel = kq7.k1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        fzcVar.participant = kq7.r1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        fzcVar.participant = kq7.p1((TLRPC.Chat) tLObject);
                    }
                    fzcVar.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(fzcVar, null);
                }
            }
            i7++;
        }
        if (this.t2) {
            sk3Var.b(new nk3(this, (byte) 0));
        } else {
            sk3Var.c(new nk3(this, (byte) 1));
            this.e2.c(new nk3(this, b2));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        SharedPreferences.Editor edit = kq7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        edit.putBoolean("delete_ban", !this.a2 && this.f2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        int u0 = ord.u0(ord.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            p0(u0);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q51.e();
    }
}
