// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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

    public /* synthetic */ ax1(xz1 xz1Var, Object obj, vt6 vt6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = vt6Var;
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
        ca7 threadMessage;
        ca7 threadMessage2;
        ca7 threadMessage3;
        ca7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                y97 y97Var = (y97) this.w;
                int i = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, y97Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                vt6 vt6Var = (vt6) obj;
                ChatActivityEnterView chatActivityEnterView = ((xz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                hw1 hw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                e02 e02Var = chatActivityEnterView.O3;
                TL_stories.StoryItem L0 = e02Var != null ? e02Var.L0() : null;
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
                    wmc wmcVar = vt6Var != null ? vt6Var.s : null;
                    if (wmcVar != null && vt6Var != null) {
                        wmcVar.s = true;
                        boolean b2 = wmcVar.b();
                        wmcVar.s = false;
                        wmcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        hfa hfaVar = new hfa();
                        if (vt6Var.b || (str = vt6Var.h) == null) {
                            String str3 = vt6Var.I;
                            if (str3 != null) {
                                hfaVar.c = str3;
                            }
                        } else {
                            hfaVar.c = str;
                            if (vt6Var.c()) {
                                hfaVar.y = vt6Var.clone();
                            }
                        }
                        hfaVar.e = vt6Var.c;
                        hfaVar.f = vt6Var.g;
                        hfaVar.g = vt6Var.e;
                        hfaVar.p = vt6Var.d();
                        hfaVar.o = vt6Var.b;
                        hfaVar.q = vt6Var.i();
                        hfaVar.z = vt6Var.m;
                        hfaVar.A = vt6Var.P;
                        CharSequence charSequence = vt6Var.a;
                        hfaVar.d = charSequence != null ? charSequence.toString() : null;
                        hfaVar.i = vt6Var.n;
                        hfaVar.j = vt6Var.r;
                        hfaVar.h = vt6Var.x;
                        hfaVar.k = vt6Var.s;
                        hfaVar.r = vt6Var.L;
                        hfaVar.t = ifa.h(vt6Var.a);
                        hfaVar.u = vt6Var.M;
                        hfaVar.w = vt6Var.N;
                        hfaVar.x = vt6Var.c();
                        arrayList.add(hfaVar);
                        vt6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        ca7 ca7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        ifa.W(a, arrayList, j, ca7Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, hw1Var != null ? hw1Var.Y6() : null, chatActivityEnterView.n7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        ifa B = ifa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = vt6Var != null ? vt6Var.a : null;
                        TL_stories.StoryItem storyItem = L0;
                        ca7 ca7Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, wmcVar, ca7Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, hw1Var != null ? hw1Var.Y6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        rx6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fi3.B(chatActivityEnterView.F3)) {
                            li7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = L0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            rx6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fi3.B(chatActivityEnterView.F3)) {
                                li7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            hw1 hw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            ca7 ca7Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            ifa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, ca7Var3, threadMessage2, hw1Var != null ? hw1Var.Y6() : null, hashMap, botInlineResult, null, hw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            ifa B2 = ifa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            ca7 ca7Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, ca7Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, hw1Var != null ? hw1Var.Y6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.s(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.v(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ax1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, y97 y97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = y97Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
