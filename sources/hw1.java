// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    public /* synthetic */ hw1(fz1 fz1Var, Object obj, sr6 sr6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = fz1Var;
        this.b = obj;
        this.s = sr6Var;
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
        a87 threadMessage;
        a87 threadMessage2;
        a87 threadMessage3;
        a87 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                w77 w77Var = (w77) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, w77Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                sr6 sr6Var = (sr6) obj;
                ChatActivityEnterView chatActivityEnterView = ((fz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                ov1 ov1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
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
                    sjc sjcVar = sr6Var != null ? sr6Var.s : null;
                    if (sjcVar != null && sr6Var != null) {
                        sjcVar.s = true;
                        boolean b2 = sjcVar.b();
                        sjcVar.s = false;
                        sjcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        mca mcaVar = new mca();
                        if (sr6Var.b || (str = sr6Var.h) == null) {
                            String str3 = sr6Var.I;
                            if (str3 != null) {
                                mcaVar.c = str3;
                            }
                        } else {
                            mcaVar.c = str;
                            if (sr6Var.c()) {
                                mcaVar.y = sr6Var.clone();
                            }
                        }
                        mcaVar.e = sr6Var.c;
                        mcaVar.f = sr6Var.g;
                        mcaVar.g = sr6Var.e;
                        mcaVar.p = sr6Var.d();
                        mcaVar.o = sr6Var.b;
                        mcaVar.q = sr6Var.i();
                        mcaVar.z = sr6Var.m;
                        mcaVar.A = sr6Var.P;
                        CharSequence charSequence = sr6Var.a;
                        mcaVar.d = charSequence != null ? charSequence.toString() : null;
                        mcaVar.i = sr6Var.n;
                        mcaVar.j = sr6Var.r;
                        mcaVar.h = sr6Var.x;
                        mcaVar.k = sr6Var.s;
                        mcaVar.r = sr6Var.L;
                        mcaVar.t = nca.h(sr6Var.a);
                        mcaVar.u = sr6Var.M;
                        mcaVar.w = sr6Var.N;
                        mcaVar.x = sr6Var.c();
                        arrayList.add(mcaVar);
                        sr6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        a87 a87Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        nca.W(a, arrayList, j, a87Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, ov1Var != null ? ov1Var.W6() : null, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        nca B = nca.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = sr6Var != null ? sr6Var.a : null;
                        TL_stories.StoryItem storyItem = C0;
                        a87 a87Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, sjcVar, a87Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, ov1Var != null ? ov1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        ov6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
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
                            ov6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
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
                            a87 a87Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            nca.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, a87Var3, threadMessage2, ov1Var != null ? ov1Var.W6() : null, hashMap, botInlineResult, null, ov1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            nca B2 = nca.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            a87 a87Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, a87Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, ov1Var != null ? ov1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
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

    public /* synthetic */ hw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, w77 w77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = w77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
