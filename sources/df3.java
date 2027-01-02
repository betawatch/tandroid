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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class df3 extends nz0 {
    public int A2;
    public jgf R1;
    public final jlb S1;
    public final jlb T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final cf3 c2;
    public final cf3 d2;
    public final cf3 e2;
    public final cf3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public aid l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final mlb p2;
    public final mlb q2;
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
    public df3(e eVar, jlb jlbVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        mlb mlbVar;
        mlb mlbVar2;
        this.a2 = false;
        this.n2 = false;
        this.o2 = false;
        byte b = 1;
        this.s2 = true;
        this.v2 = true;
        this.w2 = false;
        this.x2 = false;
        this.z2 = 10.0f;
        p0(eve.u0(eve.U6, this.K0));
        this.w1 = true;
        D();
        this.H1 = true;
        this.u2 = z;
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, this.z1, i3, pm.M(63.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new ye3(this, (byte) 4));
        this.H1 = true;
        bf3 bf3Var = new bf3(this);
        bf3Var.m = false;
        bf3Var.C = false;
        bf3Var.o(q33.h);
        bf3Var.n(350L);
        this.m1.setItemAnimator(bf3Var);
        this.m1.z1();
        e61 e61Var = new e61(this.K0, getContext(), true);
        e61Var.f();
        e61Var.setText(md6.M0(2131751436, null));
        e61Var.setOnClickListener(new af3(this, (byte) 0));
        this.b.addView(e61Var, f2i.f(48.0f, -1, 87, pm.M(10.0f) + this.v0, 0, pm.M(10.0f) + this.v0, pm.M(10.0f)));
        this.S1 = jlbVar;
        this.U1 = lc2.c0(jlbVar);
        this.V1 = arrayList;
        this.W1 = j;
        this.X1 = i;
        this.Y1 = i2;
        this.Z1 = runnable;
        mlb mlbVar3 = jlbVar.default_banned_rights;
        this.p2 = mlbVar3;
        mlb mlbVar4 = new mlb();
        this.q2 = mlbVar4;
        if (mlbVar3.view_messages) {
            mlbVar4.view_messages = true;
        }
        if (mlbVar3.send_messages) {
            mlbVar4.send_messages = true;
        }
        if (mlbVar3.send_media) {
            mlbVar4.send_media = true;
        }
        if (mlbVar3.send_stickers) {
            mlbVar4.send_stickers = true;
        }
        if (mlbVar3.send_gifs) {
            mlbVar4.send_gifs = true;
        }
        if (mlbVar3.send_games) {
            mlbVar4.send_games = true;
        }
        if (mlbVar3.send_inline) {
            mlbVar4.send_inline = true;
        }
        if (mlbVar3.embed_links) {
            mlbVar4.embed_links = true;
        }
        if (mlbVar3.send_polls) {
            mlbVar4.send_polls = true;
        }
        if (mlbVar3.invite_users) {
            mlbVar4.invite_users = true;
        }
        if (mlbVar3.change_info) {
            mlbVar4.change_info = true;
        }
        if (mlbVar3.pin_messages) {
            mlbVar4.pin_messages = true;
        }
        if (mlbVar3.manage_topics) {
            mlbVar4.manage_topics = true;
        }
        if (mlbVar3.send_photos) {
            mlbVar4.send_photos = true;
        }
        if (mlbVar3.send_videos) {
            mlbVar4.send_videos = true;
        }
        if (mlbVar3.send_audios) {
            mlbVar4.send_audios = true;
        }
        if (mlbVar3.send_docs) {
            mlbVar4.send_docs = true;
        }
        if (mlbVar3.send_voices) {
            mlbVar4.send_voices = true;
        }
        if (mlbVar3.send_roundvideos) {
            mlbVar4.send_roundvideos = true;
        }
        if (mlbVar3.send_plain) {
            mlbVar4.send_plain = true;
        }
        if (mlbVar3.send_reactions) {
            mlbVar4.send_reactions = true;
        }
        rd7.w1(this.a);
        this.c2 = new cf3(this, 0, arrayList2);
        this.d2 = new cf3(this, 1, arrayList2);
        byte b2 = 3;
        this.e2 = new cf3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.t2 = z2;
        this.b2 = lc2.p0(jlbVar);
        if (jlbVar.linked_community_id != 0) {
            this.T1 = rd7.w1(this.a).O0(Long.valueOf(jlbVar.linked_community_id));
        }
        if (lc2.y(2, this.T1) && lc2.y(27, this.T1) && z2) {
            long d = pth.d((TLObject) arrayList2.get(0));
            this.k2 = d;
            rd7 w1 = rd7.w1(this.a);
            long j2 = this.T1.id;
            we3 we3Var = new we3(this, b);
            t4e t4eVar = new t4e();
            t4eVar.community = w1.j1(j2);
            t4eVar.participant = w1.n1(d);
            w1.getConnectionsManager().sendRequestTyped(t4eVar, new mc((byte) 0), new pa7(w1, we3Var, b2));
        }
        if (lc2.w(2, jlbVar)) {
            this.g2 = new boolean[arrayList2.size()];
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                TLRPC.ChannelParticipant channelParticipant = i4 < channelParticipantArr.length ? channelParticipantArr[i4] : null;
                if ((jlbVar.creator || (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(channelParticipant instanceof TLRPC.TL_channelParticipantCreator))) && (!(channelParticipant instanceof TLRPC.TL_channelParticipantBanned) || (mlbVar2 = channelParticipant.banned_rights) == null || !mlbVar2.view_messages)) {
                    this.g2[i4] = true;
                }
                i4++;
            }
            this.h2 = new boolean[arrayList2.size()];
            mlb mlbVar5 = this.p2;
            if (!mlbVar5.send_messages || !mlbVar5.send_media || !mlbVar5.send_stickers || !mlbVar5.send_gifs || !mlbVar5.send_games || !mlbVar5.send_inline || !mlbVar5.embed_links || !mlbVar5.send_polls || !mlbVar5.send_reactions || !mlbVar5.change_info || !mlbVar5.invite_users || !mlbVar5.pin_messages || ((!mlbVar5.manage_topics && this.U1) || !mlbVar5.send_photos || !mlbVar5.send_videos || !mlbVar5.send_roundvideos || !mlbVar5.send_audios || !mlbVar5.send_voices || !mlbVar5.send_docs || !mlbVar5.send_plain)) {
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    TLRPC.ChannelParticipant channelParticipant2 = i5 < channelParticipantArr.length ? channelParticipantArr[i5] : null;
                    if (!(arrayList2.get(i5) instanceof jlb)) {
                        if ((channelParticipant2 instanceof TLRPC.TL_channelParticipantBanned) && (mlbVar = channelParticipant2.banned_rights) != null) {
                            mlb mlbVar6 = this.p2;
                            if (!mlbVar.send_stickers) {
                            }
                            if (!mlbVar.send_gifs) {
                            }
                            if (!mlbVar.send_games) {
                            }
                            if (!mlbVar.send_inline) {
                            }
                            if (!mlbVar.embed_links) {
                                if (!mlbVar.send_plain) {
                                    if (!mlbVar6.embed_links) {
                                    }
                                }
                            }
                            if (!mlbVar.send_polls) {
                            }
                            if (!mlbVar.send_reactions) {
                            }
                            if (!mlbVar.change_info) {
                            }
                            if (!mlbVar.invite_users) {
                            }
                            if (!mlbVar.pin_messages) {
                            }
                            if (!mlbVar.manage_topics) {
                                if (!mlbVar6.manage_topics) {
                                }
                            }
                            if (!mlbVar.send_photos) {
                            }
                            if (!mlbVar.send_videos) {
                            }
                            if (!mlbVar.send_roundvideos) {
                            }
                            if (!mlbVar.send_audios) {
                            }
                            if (!mlbVar.send_voices) {
                            }
                            if (!mlbVar.send_docs) {
                            }
                            if (!mlbVar.send_plain) {
                                if (mlbVar6.send_plain) {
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
            this.r2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new p10((byte) 7)).collect(Collectors.toCollection(new lm1((byte) 0)));
            cf3 cf3Var = new cf3(this, 2, arrayList2);
            this.f2 = cf3Var;
            boolean[] zArr = this.g2;
            if (cf3Var.g != 0) {
                cf3Var.e = zArr;
                cf3Var.h();
                cf3Var.i();
            }
        } else {
            this.f2 = new cf3(this, 2, new ArrayList(0));
        }
        this.R1.O(false);
        this.n1.setTitle(F0());
    }

    @Override // nz0
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof wk2);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, this.q1.getClassGuid(), true, new we3(this, (byte) 0), this.K0);
        this.R1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        boolean[] zArr;
        if (this.u2) {
            return this.w2 ? md6.M0(2131751446, null) : this.x2 ? md6.M0(2131751428, null) : md6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (!this.t2) {
                int i = 0;
                while (true) {
                    cf3 cf3Var = this.d2;
                    if (i >= cf3Var.g) {
                        break;
                    }
                    if (cf3Var.d[i] && ((zArr = cf3Var.e) == null || zArr[i])) {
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
        return md6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        mlb mlbVar = this.p2;
        return mlbVar.send_photos && mlbVar.send_videos && mlbVar.send_stickers && mlbVar.send_audios && mlbVar.send_docs && mlbVar.send_voices && mlbVar.send_roundvideos && mlbVar.embed_links && mlbVar.send_polls && mlbVar.send_reactions;
    }

    public final void V0(ArrayList arrayList, cf3 cf3Var) {
        boolean e = cf3Var.e();
        int i = cf3Var.g;
        byte b = cf3Var.a;
        if (e) {
            boolean d = cf3Var.d();
            String str = cf3Var.b;
            if (!d) {
                zef A = zef.A(b, str);
                A.N(cf3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = cf3Var.i;
            if (i2 <= 0) {
                i2 = cf3Var.e != null ? cf3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            zef zefVar = new zef(36);
            zefVar.d = b;
            zefVar.m = str;
            zefVar.p = valueOf;
            zefVar.N(cf3Var.i > 0);
            zefVar.f = cf3Var.f;
            zefVar.E = new mc1((Object) this, (Object) cf3Var, (byte) 28);
            arrayList.add(zefVar);
            if (cf3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = cf3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) cf3Var.c.get(i3);
                    zef zefVar2 = new zef(37);
                    zefVar2.d = (b << 24) | i3;
                    zefVar2.H = tLObject;
                    zefVar2.N(cf3Var.d[i3]);
                    zefVar2.i = 1;
                    arrayList.add(zefVar2);
                }
            }
        }
    }

    public final /* synthetic */ void W0(TLObject tLObject, r2c r2cVar, int i, int[] iArr) {
        if (tLObject instanceof vnd) {
            this.m2[i] = ((vnd) tLObject).count - ((int) Collection.-EL.stream(this.V1).filter(new km1(r2cVar, (byte) 2)).count());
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
        cf3 cf3Var = this.d2;
        int i = cf3Var.g;
        this.m2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < cf3Var.g; i2++) {
            ree reeVar = new ree();
            reeVar.peer = rd7.o1(this.S1);
            reeVar.q = "";
            r2c r1 = rd7.r1((TLObject) cf3Var.c.get(i2));
            reeVar.from_id = r1;
            reeVar.filter = new jhc((byte) 2);
            reeVar.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(reeVar, new wi((Object) this, (Object) r1, i2, (Object) iArr, (byte) 3));
        }
    }

    @Override // ny0
    public final void Y() {
        Rect rect = pm.Q;
        a89 a89Var = this.m1;
        rect.set(0, 0, a89Var.getMeasuredWidth(), a89Var.getMeasuredHeight() - pm.M(34.0f));
        a89Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z = this.a2;
        cf3 cf3Var = this.f2;
        if (z && cf3Var.e()) {
            this.y2 = cf3Var.i > 0;
        }
        if (this.a2 && cf3Var.e() && cf3Var.i == 0) {
            cf3Var.f();
        } else if (!this.a2 && cf3Var.e()) {
            if (this.y2 != (cf3Var.i > 0)) {
                cf3Var.f();
            }
        }
        if (this.a2 || !cf3Var.e()) {
            return;
        }
        this.y2 = cf3Var.i > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(boolean z) {
        final byte b;
        cf3 cf3Var;
        final byte b2;
        boolean[] zArr;
        aid aidVar;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.k2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.j2 && (aidVar = this.l2) != null && !aidVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            ave aveVar = this.K0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            ye3 ye3Var = new ye3(this, b3);
            xe3 xe3Var = new xe3(this, b4);
            Pattern pattern = sk.a;
            LinearLayout j2 = s98.j(context, 1);
            bf[] bfVarArr = new bf[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
            String M0 = md6.M0(2131751878, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(md6.G(arrayList.size(), "CommunityBanWarningMessage", pth.r(i2, j)));
            alertDialog$Builder.j(md6.M0(2131753683, null), new l0(xe3Var, (byte) 15));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Long l = arrayList.get(i3);
                i3++;
                Long l2 = l;
                bf bfVar2 = bfVar;
                long longValue = l2.longValue();
                jlb O0 = rd7.w1(i2).O0(l2);
                nlb P0 = rd7.w1(i2).P0(longValue);
                if (O0 == null) {
                    bfVar = bfVar2;
                } else {
                    a10 a10Var = new a10(aveVar, context, z3);
                    ((TextView) a10Var.c).setText(pth.l(O0));
                    TextView textView = (TextView) a10Var.d;
                    if (P0 != null) {
                        i = size;
                        z2 = 0;
                        str = md6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((vf0) a10Var.b).h(O0, new md0(O0));
                    a10Var.setBackground(eve.L0(z2));
                    a10Var.setOnClickListener(new yh(bfVarArr, ye3Var, longValue, (byte) 0));
                    j2.addView(a10Var, f2i.o(-1, -2));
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
                fwe.X(textView2, eve.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        cf3 cf3Var2 = this.c2;
        int i4 = cf3Var2.i;
        String G = i4 > 0 ? md6.G(i4, "UsersReported", new Object[0]) : "";
        cf3 cf3Var3 = this.f2;
        if (cf3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.a2;
            int i5 = cf3Var3.i;
            G = z4 ? G.concat(md6.G(i5, "UsersRestricted", new Object[0])) : G.concat(md6.G(i5, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.u2;
        boolean z6 = z5 && !this.w2;
        int i6 = cf3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.q1;
        if (isEmpty) {
            sr2.u(null, z6 ? 2131745912 : 2131748061, d41.b0(eVar), i6, 36);
        } else {
            d41.b0(eVar).I(i6, md6.M0(z6 ? 2131745912 : 2131748061, null), G).j();
        }
        if (j == 0 || !this.j2) {
            b = 0;
        } else {
            rd7 w1 = rd7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            ar0 ar0Var = new ar0(b);
            x4e x4eVar = new x4e();
            x4eVar.community = w1.j1(j3);
            x4eVar.participant = w1.n1(j);
            x4eVar.unban = false;
            w1.getConnectionsManager().sendRequestTyped(x4eVar, new mc((byte) 0), new e00(w1, j3, ar0Var));
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ze3
            public final /* synthetic */ df3 b;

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
                df3 df3Var = this.b;
                n57 n57Var = (n57) obj;
                switch (b5) {
                    case 0:
                        long j4 = df3Var.W1;
                        ylc ylcVar = n57Var.k.peer_id;
                        if ((ylcVar != null && ylcVar.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        ylc ylcVar2 = n57Var.k.peer_id;
                        if (ylcVar2 != null) {
                            long j5 = ylcVar2.chat_id;
                            long j6 = df3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        ylc ylcVar3 = n57Var.k.peer_id;
                        if (ylcVar3 != null && ylcVar3.chat_id != (-df3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new p10((byte) 6)).collect(Collectors.toCollection(new lm1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ze3
            public final /* synthetic */ df3 b;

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
                df3 df3Var = this.b;
                n57 n57Var = (n57) obj;
                switch (b52) {
                    case 0:
                        long j4 = df3Var.W1;
                        ylc ylcVar = n57Var.k.peer_id;
                        if ((ylcVar != null && ylcVar.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        ylc ylcVar2 = n57Var.k.peer_id;
                        if (ylcVar2 != null) {
                            long j5 = ylcVar2.chat_id;
                            long j6 = df3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        ylc ylcVar3 = n57Var.k.peer_id;
                        if (ylcVar3 != null && ylcVar3.chat_id != (-df3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new p10((byte) 6)).collect(Collectors.toCollection(new lm1((byte) 0)));
        jlb jlbVar = this.S1;
        cf3 cf3Var4 = this.d2;
        if (z5) {
            if (!this.x2) {
                cf3Var4.b(new st2(this, arrayList3, arrayList4, b3));
            }
            cf3Var = cf3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                cf3Var = cf3Var4;
            } else {
                cf3Var = cf3Var4;
                rd7.w1(this.a).X(arrayList3, null, null, -jlbVar.id, this.X1, false, this.Y1);
            }
            if (!arrayList4.isEmpty()) {
                rd7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        cf3Var3.c(new ye3(this, (byte) 3));
        int i7 = 0;
        while (true) {
            b2 = 2;
            if (i7 >= cf3Var2.g) {
                break;
            }
            if (cf3Var2.d[i7] && ((zArr = cf3Var2.e) == null || zArr[i7])) {
                TLObject tLObject = (TLObject) cf3Var2.c.get(i7);
                if (z5) {
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        int intValue = ((Integer) obj).intValue();
                        cee ceeVar = new cee();
                        ceeVar.peer = rd7.o1(jlbVar);
                        ceeVar.id = intValue;
                        ceeVar.reaction_peer = rd7.r1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(ceeVar, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: ze3
                        public final /* synthetic */ df3 b;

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
                            df3 df3Var = this.b;
                            n57 n57Var = (n57) obj2;
                            switch (b52) {
                                case 0:
                                    long j4 = df3Var.W1;
                                    ylc ylcVar = n57Var.k.peer_id;
                                    if ((ylcVar != null && ylcVar.chat_id != (-j4)) || j4 == 0) {
                                        break;
                                    }
                                    break;
                                case 1:
                                    ylc ylcVar2 = n57Var.k.peer_id;
                                    if (ylcVar2 != null) {
                                        long j5 = ylcVar2.chat_id;
                                        long j6 = df3Var.W1;
                                        if (j5 == (-j6) && j6 != 0) {
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    ylc ylcVar3 = n57Var.k.peer_id;
                                    if (ylcVar3 != null && ylcVar3.chat_id != (-df3Var.W1)) {
                                        break;
                                    }
                                    break;
                            }
                            return true;
                        }
                    }).filter(new km1(tLObject, (byte) 1)).map(new p10((byte) 6)).collect(Collectors.toCollection(new lm1((byte) 0)));
                    k3e k3eVar = new k3e();
                    k3eVar.id = new ArrayList<>();
                    k3eVar.channel = rd7.k1(jlbVar);
                    if (tLObject instanceof w8d) {
                        k3eVar.participant = rd7.q1((w8d) tLObject);
                    } else if (tLObject instanceof jlb) {
                        k3eVar.participant = rd7.o1((jlb) tLObject);
                    }
                    k3eVar.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(k3eVar, null);
                }
            }
            i7++;
        }
        if (this.t2) {
            cf3Var.b(new ye3(this, (byte) 0));
        } else {
            cf3Var.c(new ye3(this, (byte) 1));
            this.e2.c(new ye3(this, b2));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        SharedPreferences.Editor edit = rd7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        edit.putBoolean("delete_ban", !this.a2 && this.f2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        int u0 = eve.u0(eve.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            p0(u0);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        w31.e();
    }
}
