// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw1 implements Runnable {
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

    public /* synthetic */ uw1(sz1 sz1Var, Object obj, ls6 ls6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = sz1Var;
        this.b = obj;
        this.s = ls6Var;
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
        t87 threadMessage;
        t87 threadMessage2;
        t87 threadMessage3;
        t87 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                p87 p87Var = (p87) this.w;
                int i = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, p87Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                ls6 ls6Var = (ls6) obj;
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                bw1 bw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
                }
                zz1 zz1Var = chatActivityEnterView.O3;
                TL_stories.StoryItem E0 = zz1Var != null ? zz1Var.E0() : null;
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
                    pkc pkcVar = ls6Var != null ? ls6Var.s : null;
                    if (pkcVar != null && ls6Var != null) {
                        pkcVar.s = true;
                        boolean b2 = pkcVar.b();
                        pkcVar.s = false;
                        pkcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        cda cdaVar = new cda();
                        if (ls6Var.b || (str = ls6Var.h) == null) {
                            String str3 = ls6Var.I;
                            if (str3 != null) {
                                cdaVar.c = str3;
                            }
                        } else {
                            cdaVar.c = str;
                            if (ls6Var.c()) {
                                cdaVar.y = ls6Var.clone();
                            }
                        }
                        cdaVar.e = ls6Var.c;
                        cdaVar.f = ls6Var.g;
                        cdaVar.g = ls6Var.e;
                        cdaVar.p = ls6Var.d();
                        cdaVar.o = ls6Var.b;
                        cdaVar.q = ls6Var.i();
                        cdaVar.z = ls6Var.m;
                        cdaVar.A = ls6Var.P;
                        CharSequence charSequence = ls6Var.a;
                        cdaVar.d = charSequence != null ? charSequence.toString() : null;
                        cdaVar.i = ls6Var.n;
                        cdaVar.j = ls6Var.r;
                        cdaVar.h = ls6Var.x;
                        cdaVar.k = ls6Var.s;
                        cdaVar.r = ls6Var.L;
                        cdaVar.t = dda.h(ls6Var.a);
                        cdaVar.u = ls6Var.M;
                        cdaVar.w = ls6Var.N;
                        cdaVar.x = ls6Var.c();
                        arrayList.add(cdaVar);
                        ls6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        t87 t87Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        dda.W(a, arrayList, j, t87Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, bw1Var != null ? bw1Var.X6() : null, chatActivityEnterView.p7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        dda B = dda.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = ls6Var != null ? ls6Var.a : null;
                        TL_stories.StoryItem storyItem = E0;
                        t87 t87Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, pkcVar, t87Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, bw1Var != null ? bw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        hw6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (uh3.B(chatActivityEnterView.F3)) {
                            zg7.s1(chatActivityEnterView.S.a).D4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = E0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            hw6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (uh3.B(chatActivityEnterView.F3)) {
                                zg7.s1(chatActivityEnterView.S.a).D4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            bw1 bw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            t87 t87Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            dda.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, t87Var3, threadMessage2, bw1Var != null ? bw1Var.X6() : null, hashMap, botInlineResult, null, bw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            dda B2 = dda.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            t87 t87Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, t87Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, bw1Var != null ? bw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                zz1 zz1Var2 = chatActivityEnterView.O3;
                if (zz1Var2 != null) {
                    zz1Var2.w(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, p87 p87Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = p87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
