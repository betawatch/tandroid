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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gg3 extends sz0 {
    public int A2;
    public kgf R1;
    public final iqb S1;
    public final iqb T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final fg3 c2;
    public final fg3 d2;
    public final fg3 e2;
    public final fg3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public whd l2;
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
    public gg3(e eVar, iqb iqbVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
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
        o0(ave.u0(ave.U6, this.K0));
        this.w1 = true;
        D();
        this.H1 = true;
        this.u2 = z;
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, this.z1, i3, pm.M(63.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new bg3(this, (byte) 4));
        this.H1 = true;
        eg3 eg3Var = new eg3(this);
        eg3Var.m = false;
        eg3Var.C = false;
        eg3Var.o(t43.h);
        eg3Var.n(350L);
        this.m1.setItemAnimator(eg3Var);
        this.m1.z1();
        k61 k61Var = new k61(this.K0, getContext(), true);
        k61Var.f();
        k61Var.setText(rf6.M0(2131751436, null));
        k61Var.setOnClickListener(new dg3(this, (byte) 0));
        this.b.addView(k61Var, g2i.f(48.0f, -1, 87, pm.M(10.0f) + this.v0, 0, pm.M(10.0f) + this.v0, pm.M(10.0f)));
        this.S1 = iqbVar;
        this.U1 = gd2.c0(iqbVar);
        this.V1 = arrayList;
        this.W1 = j;
        this.X1 = i;
        this.Y1 = i2;
        this.Z1 = runnable;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = iqbVar.default_banned_rights;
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
        gg7.w1(this.a);
        this.c2 = new fg3(this, 0, arrayList2);
        this.d2 = new fg3(this, 1, arrayList2);
        byte b2 = 3;
        this.e2 = new fg3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.t2 = z2;
        this.b2 = gd2.p0(iqbVar);
        if (iqbVar.linked_community_id != 0) {
            this.T1 = gg7.w1(this.a).O0(Long.valueOf(iqbVar.linked_community_id));
        }
        if (gd2.y(2, this.T1) && gd2.y(27, this.T1) && z2) {
            long d = nth.d((TLObject) arrayList2.get(0));
            this.k2 = d;
            gg7 w1 = gg7.w1(this.a);
            long j2 = this.T1.id;
            zf3 zf3Var = new zf3(this, b);
            o4e o4eVar = new o4e();
            o4eVar.community = w1.j1(j2);
            o4eVar.participant = w1.n1(d);
            w1.getConnectionsManager().sendRequestTyped(o4eVar, new mc((byte) 0), new cd7(w1, zf3Var, b2));
        }
        if (gd2.w(2, iqbVar)) {
            this.g2 = new boolean[arrayList2.size()];
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                TLRPC.ChannelParticipant channelParticipant = i4 < channelParticipantArr.length ? channelParticipantArr[i4] : null;
                if ((iqbVar.creator || (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(channelParticipant instanceof TLRPC.TL_channelParticipantCreator))) && (!(channelParticipant instanceof TLRPC.TL_channelParticipantBanned) || (tL_chatBannedRights2 = channelParticipant.banned_rights) == null || !tL_chatBannedRights2.view_messages)) {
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
                    if (!(arrayList2.get(i5) instanceof iqb)) {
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
            this.r2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new q10((byte) 7)).collect(Collectors.toCollection(new sm1((byte) 0)));
            fg3 fg3Var = new fg3(this, 2, arrayList2);
            this.f2 = fg3Var;
            boolean[] zArr = this.g2;
            if (fg3Var.g != 0) {
                fg3Var.e = zArr;
                fg3Var.h();
                fg3Var.i();
            }
        } else {
            this.f2 = new fg3(this, 2, new ArrayList(0));
        }
        this.R1.O(false);
        this.n1.setTitle(E0());
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, this.q1.getClassGuid(), true, new zf3(this, (byte) 0), this.K0);
        this.R1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        boolean[] zArr;
        if (this.u2) {
            return this.w2 ? rf6.M0(2131751446, null) : this.x2 ? rf6.M0(2131751428, null) : rf6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (!this.t2) {
                int i = 0;
                while (true) {
                    fg3 fg3Var = this.d2;
                    if (i >= fg3Var.g) {
                        break;
                    }
                    if (fg3Var.d[i] && ((zArr = fg3Var.e) == null || zArr[i])) {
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
        return rf6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void V0(ArrayList arrayList, fg3 fg3Var) {
        boolean e = fg3Var.e();
        int i = fg3Var.g;
        byte b = fg3Var.a;
        if (e) {
            boolean d = fg3Var.d();
            String str = fg3Var.b;
            if (!d) {
                aff A = aff.A(b, str);
                A.N(fg3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = fg3Var.i;
            if (i2 <= 0) {
                i2 = fg3Var.e != null ? fg3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            aff affVar = new aff(36);
            affVar.d = b;
            affVar.m = str;
            affVar.p = valueOf;
            affVar.N(fg3Var.i > 0);
            affVar.f = fg3Var.f;
            affVar.E = new sc1((Object) this, (Object) fg3Var, (byte) 28);
            arrayList.add(affVar);
            if (fg3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = fg3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) fg3Var.c.get(i3);
                    aff affVar2 = new aff(37);
                    affVar2.d = (b << 24) | i3;
                    affVar2.H = tLObject;
                    affVar2.N(fg3Var.d[i3]);
                    affVar2.i = 1;
                    arrayList.add(affVar2);
                }
            }
        }
    }

    public final /* synthetic */ void W0(TLObject tLObject, h4c h4cVar, int i, int[] iArr) {
        if (tLObject instanceof qnd) {
            this.m2[i] = ((qnd) tLObject).count - ((int) Collection.-EL.stream(this.V1).filter(new rm1(h4cVar, (byte) 2)).count());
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
        fg3 fg3Var = this.d2;
        int i = fg3Var.g;
        this.m2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < fg3Var.g; i2++) {
            lee leeVar = new lee();
            leeVar.peer = gg7.o1(this.S1);
            leeVar.q = "";
            h4c r1 = gg7.r1((TLObject) fg3Var.c.get(i2));
            leeVar.from_id = r1;
            leeVar.flags |= 1;
            leeVar.filter = new ric((byte) 2);
            leeVar.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(leeVar, new xi((Object) this, (Object) r1, i2, (Object) iArr, (byte) 3));
        }
    }

    @Override // sy0
    public final void Y() {
        Rect rect = pm.Q;
        rb9 rb9Var = this.m1;
        rect.set(0, 0, rb9Var.getMeasuredWidth(), rb9Var.getMeasuredHeight() - pm.M(34.0f));
        rb9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z = this.a2;
        fg3 fg3Var = this.f2;
        if (z && fg3Var.e()) {
            this.y2 = fg3Var.i > 0;
        }
        if (this.a2 && fg3Var.e() && fg3Var.i == 0) {
            fg3Var.f();
        } else if (!this.a2 && fg3Var.e()) {
            if (this.y2 != (fg3Var.i > 0)) {
                fg3Var.f();
            }
        }
        if (this.a2 || !fg3Var.e()) {
            return;
        }
        this.y2 = fg3Var.i > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(boolean z) {
        final byte b;
        fg3 fg3Var;
        final byte b2;
        boolean[] zArr;
        whd whdVar;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.k2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.j2 && (whdVar = this.l2) != null && !whdVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            wue wueVar = this.K0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            bg3 bg3Var = new bg3(this, b3);
            ag3 ag3Var = new ag3(this, b4);
            Pattern pattern = sk.a;
            LinearLayout j2 = dd8.j(context, 1);
            bf[] bfVarArr = new bf[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
            String M0 = rf6.M0(2131751878, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.G(arrayList.size(), "CommunityBanWarningMessage", nth.r(i2, j)));
            alertDialog$Builder.j(rf6.M0(2131753683, null), new l0(ag3Var, (byte) 15));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Long l = arrayList.get(i3);
                i3++;
                Long l2 = l;
                bf bfVar2 = bfVar;
                long longValue = l2.longValue();
                iqb O0 = gg7.w1(i2).O0(l2);
                lqb P0 = gg7.w1(i2).P0(longValue);
                if (O0 == null) {
                    bfVar = bfVar2;
                } else {
                    b10 b10Var = new b10(wueVar, context, z3);
                    ((TextView) b10Var.c).setText(nth.l(O0));
                    TextView textView = (TextView) b10Var.d;
                    if (P0 != null) {
                        i = size;
                        z2 = 0;
                        str = rf6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((wf0) b10Var.b).g(O0, new nd0(O0));
                    b10Var.setBackground(ave.L0(z2));
                    b10Var.setOnClickListener(new wh(bfVarArr, bg3Var, longValue, (byte) 0));
                    j2.addView(b10Var, g2i.o(-1, -2));
                    bfVar = bfVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            bf bfVar3 = bfVar;
            bfVarArr[b4] = bfVar3;
            bfVar3.show();
            TextView textView2 = (TextView) bfVar3.d(-1);
            if (textView2 != null) {
                bwe.X(textView2, ave.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        fg3 fg3Var2 = this.c2;
        int i4 = fg3Var2.i;
        String G = i4 > 0 ? rf6.G(i4, "UsersReported", new Object[0]) : "";
        fg3 fg3Var3 = this.f2;
        if (fg3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.a2;
            int i5 = fg3Var3.i;
            G = z4 ? G.concat(rf6.G(i5, "UsersRestricted", new Object[0])) : G.concat(rf6.G(i5, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.u2;
        boolean z6 = z5 && !this.w2;
        int i6 = fg3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.q1;
        if (isEmpty) {
            os2.v(null, z6 ? 2131745912 : 2131748061, j41.b0(eVar), i6, 36);
        } else {
            j41.b0(eVar).I(i6, rf6.M0(z6 ? 2131745912 : 2131748061, null), G).j();
        }
        if (j == 0 || !this.j2) {
            b = 0;
        } else {
            gg7 w1 = gg7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            dr0 dr0Var = new dr0(b);
            s4e s4eVar = new s4e();
            s4eVar.community = w1.j1(j3);
            s4eVar.participant = w1.n1(j);
            s4eVar.unban = false;
            w1.getConnectionsManager().sendRequestTyped(s4eVar, new mc((byte) 0), new f00(w1, j3, dr0Var));
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: cg3
            public final /* synthetic */ gg3 b;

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
                gg3 gg3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b5) {
                    case 0:
                        long j4 = gg3Var.W1;
                        bnc bncVar = z77Var.k.peer_id;
                        if ((bncVar != null && bncVar.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        bnc bncVar2 = z77Var.k.peer_id;
                        if (bncVar2 != null) {
                            long j5 = bncVar2.chat_id;
                            long j6 = gg3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        bnc bncVar3 = z77Var.k.peer_id;
                        if (bncVar3 != null && bncVar3.chat_id != (-gg3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new q10((byte) 6)).collect(Collectors.toCollection(new sm1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: cg3
            public final /* synthetic */ gg3 b;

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
                gg3 gg3Var = this.b;
                z77 z77Var = (z77) obj;
                switch (b52) {
                    case 0:
                        long j4 = gg3Var.W1;
                        bnc bncVar = z77Var.k.peer_id;
                        if ((bncVar != null && bncVar.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        bnc bncVar2 = z77Var.k.peer_id;
                        if (bncVar2 != null) {
                            long j5 = bncVar2.chat_id;
                            long j6 = gg3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        bnc bncVar3 = z77Var.k.peer_id;
                        if (bncVar3 != null && bncVar3.chat_id != (-gg3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new q10((byte) 6)).collect(Collectors.toCollection(new sm1((byte) 0)));
        iqb iqbVar = this.S1;
        fg3 fg3Var4 = this.d2;
        if (z5) {
            if (!this.x2) {
                fg3Var4.b(new qu2(this, arrayList3, arrayList4, (byte) 6));
            }
            fg3Var = fg3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                fg3Var = fg3Var4;
            } else {
                fg3Var = fg3Var4;
                gg7.w1(this.a).X(arrayList3, null, null, -iqbVar.id, this.X1, false, this.Y1);
            }
            if (!arrayList4.isEmpty()) {
                gg7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        fg3Var3.c(new bg3(this, (byte) 3));
        int i7 = 0;
        while (true) {
            b2 = 2;
            if (i7 >= fg3Var2.g) {
                break;
            }
            if (fg3Var2.d[i7] && ((zArr = fg3Var2.e) == null || zArr[i7])) {
                TLObject tLObject = (TLObject) fg3Var2.c.get(i7);
                if (z5) {
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        int intValue = ((Integer) obj).intValue();
                        wde wdeVar = new wde();
                        wdeVar.peer = gg7.o1(iqbVar);
                        wdeVar.id = intValue;
                        wdeVar.reaction_peer = gg7.r1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(wdeVar, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: cg3
                        public final /* synthetic */ gg3 b;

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
                            gg3 gg3Var = this.b;
                            z77 z77Var = (z77) obj2;
                            switch (b52) {
                                case 0:
                                    long j4 = gg3Var.W1;
                                    bnc bncVar = z77Var.k.peer_id;
                                    if ((bncVar != null && bncVar.chat_id != (-j4)) || j4 == 0) {
                                        break;
                                    }
                                    break;
                                case 1:
                                    bnc bncVar2 = z77Var.k.peer_id;
                                    if (bncVar2 != null) {
                                        long j5 = bncVar2.chat_id;
                                        long j6 = gg3Var.W1;
                                        if (j5 == (-j6) && j6 != 0) {
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    bnc bncVar3 = z77Var.k.peer_id;
                                    if (bncVar3 != null && bncVar3.chat_id != (-gg3Var.W1)) {
                                        break;
                                    }
                                    break;
                            }
                            return true;
                        }
                    }).filter(new rm1(tLObject, (byte) 1)).map(new q10((byte) 6)).collect(Collectors.toCollection(new sm1((byte) 0)));
                    f3e f3eVar = new f3e();
                    f3eVar.id = new ArrayList<>();
                    f3eVar.channel = gg7.k1(iqbVar);
                    if (tLObject instanceof s8d) {
                        f3eVar.participant = gg7.q1((s8d) tLObject);
                    } else if (tLObject instanceof iqb) {
                        f3eVar.participant = gg7.o1((iqb) tLObject);
                    }
                    f3eVar.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(f3eVar, null);
                }
            }
            i7++;
        }
        if (this.t2) {
            fg3Var.b(new bg3(this, (byte) 0));
        } else {
            fg3Var.c(new bg3(this, (byte) 1));
            this.e2.c(new bg3(this, b2));
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        SharedPreferences.Editor edit = gg7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        edit.putBoolean("delete_ban", !this.a2 && this.f2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // sy0
    public final void l0() {
        super.l0();
        int u0 = ave.u0(ave.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            o0(u0);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        c41.e();
    }

    @Override // sz0
    public final boolean z0(View view, float f, float f2) {
        return !(view instanceof sl2);
    }
}
