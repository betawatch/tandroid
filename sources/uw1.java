// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    public /* synthetic */ uw1(sz1 sz1Var, Object obj, ws6 ws6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = sz1Var;
        this.b = obj;
        this.s = ws6Var;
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
        e97 threadMessage;
        e97 threadMessage2;
        e97 threadMessage3;
        e97 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                a97 a97Var = (a97) this.w;
                int i = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, a97Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                ws6 ws6Var = (ws6) obj;
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                bw1 bw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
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
                    emc emcVar = ws6Var != null ? ws6Var.s : null;
                    if (emcVar != null && ws6Var != null) {
                        emcVar.s = true;
                        boolean b2 = emcVar.b();
                        emcVar.s = false;
                        emcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        jea jeaVar = new jea();
                        if (ws6Var.b || (str = ws6Var.h) == null) {
                            String str3 = ws6Var.I;
                            if (str3 != null) {
                                jeaVar.c = str3;
                            }
                        } else {
                            jeaVar.c = str;
                            if (ws6Var.c()) {
                                jeaVar.y = ws6Var.clone();
                            }
                        }
                        jeaVar.e = ws6Var.c;
                        jeaVar.f = ws6Var.g;
                        jeaVar.g = ws6Var.e;
                        jeaVar.p = ws6Var.d();
                        jeaVar.o = ws6Var.b;
                        jeaVar.q = ws6Var.i();
                        jeaVar.z = ws6Var.m;
                        jeaVar.A = ws6Var.P;
                        CharSequence charSequence = ws6Var.a;
                        jeaVar.d = charSequence != null ? charSequence.toString() : null;
                        jeaVar.i = ws6Var.n;
                        jeaVar.j = ws6Var.r;
                        jeaVar.h = ws6Var.x;
                        jeaVar.k = ws6Var.s;
                        jeaVar.r = ws6Var.L;
                        jeaVar.t = kea.h(ws6Var.a);
                        jeaVar.u = ws6Var.M;
                        jeaVar.w = ws6Var.N;
                        jeaVar.x = ws6Var.c();
                        arrayList.add(jeaVar);
                        ws6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        e97 e97Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        kea.W(a, arrayList, j, e97Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, bw1Var != null ? bw1Var.X6() : null, chatActivityEnterView.p7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        kea B = kea.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = ws6Var != null ? ws6Var.a : null;
                        TL_stories.StoryItem storyItem = E0;
                        e97 e97Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, emcVar, e97Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, bw1Var != null ? bw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        sw6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (uh3.B(chatActivityEnterView.F3)) {
                            kh7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = E0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            sw6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (uh3.B(chatActivityEnterView.F3)) {
                                kh7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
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
                            e97 e97Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            kea.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, e97Var3, threadMessage2, bw1Var != null ? bw1Var.X6() : null, hashMap, botInlineResult, null, bw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            kea B2 = kea.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            e97 e97Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, e97Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, bw1Var != null ? bw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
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

    public /* synthetic */ uw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, a97 a97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = a97Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
