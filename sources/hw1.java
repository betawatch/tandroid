// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw1 implements Runnable {
    public final /* synthetic */ byte a = 1;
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

    public /* synthetic */ hw1(fz1 fz1Var, Object obj, rr6 rr6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = fz1Var;
        this.b = obj;
        this.s = rr6Var;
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
        z77 threadMessage;
        z77 threadMessage2;
        z77 threadMessage3;
        z77 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                v77 v77Var = (v77) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, v77Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                rr6 rr6Var = (rr6) obj;
                ChatActivityEnterView chatActivityEnterView = ((fz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                ov1 ov1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.b2(false, true, false, true);
                }
                mz1 mz1Var = chatActivityEnterView.O3;
                TL_stories.StoryItem C0 = mz1Var != null ? mz1Var.C0() : null;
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
                    vjc vjcVar = rr6Var != null ? rr6Var.s : null;
                    if (vjcVar != null && rr6Var != null) {
                        vjcVar.s = true;
                        boolean b2 = vjcVar.b();
                        vjcVar.s = false;
                        vjcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        nca ncaVar = new nca();
                        if (rr6Var.b || (str = rr6Var.h) == null) {
                            String str3 = rr6Var.I;
                            if (str3 != null) {
                                ncaVar.c = str3;
                            }
                        } else {
                            ncaVar.c = str;
                            if (rr6Var.c()) {
                                ncaVar.y = rr6Var.clone();
                            }
                        }
                        ncaVar.e = rr6Var.c;
                        ncaVar.f = rr6Var.g;
                        ncaVar.g = rr6Var.e;
                        ncaVar.p = rr6Var.d();
                        ncaVar.o = rr6Var.b;
                        ncaVar.q = rr6Var.i();
                        ncaVar.z = rr6Var.m;
                        ncaVar.A = rr6Var.P;
                        CharSequence charSequence = rr6Var.a;
                        ncaVar.d = charSequence != null ? charSequence.toString() : null;
                        ncaVar.i = rr6Var.n;
                        ncaVar.j = rr6Var.r;
                        ncaVar.h = rr6Var.x;
                        ncaVar.k = rr6Var.s;
                        ncaVar.r = rr6Var.L;
                        ncaVar.t = oca.h(rr6Var.a);
                        ncaVar.u = rr6Var.M;
                        ncaVar.w = rr6Var.N;
                        ncaVar.x = rr6Var.c();
                        arrayList.add(ncaVar);
                        rr6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        z77 z77Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        oca.W(a, arrayList, j, z77Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, ov1Var != null ? ov1Var.X6() : null, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        oca B = oca.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = rr6Var != null ? rr6Var.a : null;
                        TL_stories.StoryItem storyItem = C0;
                        z77 z77Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, vjcVar, z77Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, ov1Var != null ? ov1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        nv6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (bh3.B(chatActivityEnterView.F3)) {
                            fg7.s1(chatActivityEnterView.S.a).E4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = C0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            nv6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (bh3.B(chatActivityEnterView.F3)) {
                                fg7.s1(chatActivityEnterView.S.a).E4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            ov1 ov1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            z77 z77Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            oca.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, z77Var3, threadMessage2, ov1Var != null ? ov1Var.X6() : null, hashMap, botInlineResult, null, ov1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            oca B2 = oca.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            z77 z77Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, z77Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, ov1Var != null ? ov1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                mz1 mz1Var2 = chatActivityEnterView.O3;
                if (mz1Var2 != null) {
                    mz1Var2.w(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = v77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
