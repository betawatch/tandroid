// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Long h;
    public final /* synthetic */ String n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ ax1(xz1 xz1Var, Object obj, qu6 qu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = qu6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.h = l;
        this.n = str;
        this.w = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        xa7 threadMessage;
        xa7 threadMessage2;
        xa7 threadMessage3;
        xa7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                ta7 ta7Var = (ta7) this.w;
                int i = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, ta7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                qu6 qu6Var = (qu6) obj;
                ChatActivityEnterView chatActivityEnterView = ((xz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                gw1 gw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                e02 e02Var = chatActivityEnterView.O3;
                TL_stories.StoryItem q0 = e02Var != null ? e02Var.q0() : null;
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i2 = this.d;
                int i3 = this.e;
                Long l = this.h;
                int i4 = i2;
                String str2 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    qoc qocVar = qu6Var != null ? qu6Var.s : null;
                    if (qocVar != null && qu6Var != null) {
                        qocVar.s = true;
                        boolean b2 = qocVar.b();
                        qocVar.s = false;
                        qocVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        mga mgaVar = new mga();
                        if (qu6Var.b || (str = qu6Var.h) == null) {
                            String str3 = qu6Var.I;
                            if (str3 != null) {
                                mgaVar.c = str3;
                            }
                        } else {
                            mgaVar.c = str;
                            if (qu6Var.c()) {
                                mgaVar.y = qu6Var.clone();
                            }
                        }
                        mgaVar.e = qu6Var.c;
                        mgaVar.f = qu6Var.g;
                        mgaVar.g = qu6Var.e;
                        mgaVar.p = qu6Var.d();
                        mgaVar.o = qu6Var.b;
                        mgaVar.q = qu6Var.i();
                        mgaVar.z = qu6Var.m;
                        mgaVar.A = qu6Var.P;
                        CharSequence charSequence = qu6Var.a;
                        mgaVar.d = charSequence != null ? charSequence.toString() : null;
                        mgaVar.i = qu6Var.n;
                        mgaVar.j = qu6Var.r;
                        mgaVar.h = qu6Var.x;
                        mgaVar.k = qu6Var.s;
                        mgaVar.r = qu6Var.L;
                        mgaVar.t = nga.h(qu6Var.a);
                        mgaVar.u = qu6Var.M;
                        mgaVar.w = qu6Var.N;
                        mgaVar.x = qu6Var.c();
                        arrayList.add(mgaVar);
                        qu6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        xa7 xa7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        nga.W(a, arrayList, j, xa7Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, gw1Var != null ? gw1Var.W6() : null, chatActivityEnterView.l7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        nga B = nga.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = qu6Var != null ? qu6Var.a : null;
                        TL_stories.StoryItem storyItem = q0;
                        xa7 xa7Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, qocVar, xa7Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, gw1Var != null ? gw1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        my6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (ri3.B(chatActivityEnterView.F3)) {
                            ij7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = q0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            my6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (ri3.B(chatActivityEnterView.F3)) {
                                ij7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            gw1 gw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            xa7 xa7Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            nga.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, xa7Var3, threadMessage2, gw1Var != null ? gw1Var.W6() : null, hashMap, botInlineResult, null, gw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            nga B2 = nga.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            xa7 xa7Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, xa7Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, gw1Var != null ? gw1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.p(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ax1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, ta7 ta7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = ta7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
