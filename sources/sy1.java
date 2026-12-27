// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy1 implements Runnable {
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

    public /* synthetic */ sy1(n12 n12Var, Object obj, t17 t17Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = n12Var;
        this.b = obj;
        this.s = t17Var;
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
        vh7 threadMessage;
        vh7 threadMessage2;
        vh7 threadMessage3;
        vh7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                rh7 rh7Var = (rh7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, rh7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                t17 t17Var = (t17) obj;
                ChatActivityEnterView chatActivityEnterView = ((n12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                rx1 rx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                t12 t12Var = chatActivityEnterView.R3;
                TL_stories.StoryItem w0 = t12Var != null ? t12Var.w0() : null;
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i = this.d;
                int i2 = this.e;
                Long l = this.h;
                int i3 = i;
                String str2 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    sje sjeVar = t17Var != null ? t17Var.s : null;
                    if (sjeVar != null && t17Var != null) {
                        sjeVar.s = true;
                        boolean b2 = sjeVar.b();
                        sjeVar.s = false;
                        sjeVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        vpa vpaVar = new vpa();
                        if (t17Var.b || (str = t17Var.h) == null) {
                            String str3 = t17Var.I;
                            if (str3 != null) {
                                vpaVar.c = str3;
                            }
                        } else {
                            vpaVar.c = str;
                            if (t17Var.c()) {
                                vpaVar.y = t17Var.clone();
                            }
                        }
                        vpaVar.e = t17Var.c;
                        vpaVar.f = t17Var.g;
                        vpaVar.g = t17Var.e;
                        vpaVar.p = t17Var.d();
                        vpaVar.o = t17Var.b;
                        vpaVar.q = t17Var.i();
                        vpaVar.z = t17Var.m;
                        vpaVar.A = t17Var.P;
                        CharSequence charSequence = t17Var.a;
                        vpaVar.d = charSequence != null ? charSequence.toString() : null;
                        vpaVar.i = t17Var.n;
                        vpaVar.j = t17Var.r;
                        vpaVar.h = t17Var.x;
                        vpaVar.k = t17Var.s;
                        vpaVar.r = t17Var.L;
                        vpaVar.t = wpa.h(t17Var.a);
                        vpaVar.u = t17Var.M;
                        vpaVar.w = t17Var.N;
                        vpaVar.x = t17Var.c();
                        arrayList.add(vpaVar);
                        t17Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        vh7 vh7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        wpa.W(a, arrayList, j, vh7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, rx1Var != null ? rx1Var.h7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        wpa B = wpa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = t17Var != null ? t17Var.a : null;
                        TL_stories.StoryItem storyItem = w0;
                        vh7 vh7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, sjeVar, vh7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, rx1Var != null ? rx1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        q57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (dm3.B(chatActivityEnterView.I3)) {
                            kq7.w1(chatActivityEnterView.V.a).L4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = w0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            q57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (dm3.B(chatActivityEnterView.I3)) {
                                kq7.w1(chatActivityEnterView.V.a).L4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            rx1 rx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            vh7 vh7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            wpa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.N3, vh7Var3, threadMessage2, rx1Var != null ? rx1Var.h7() : null, hashMap, botInlineResult, null, rx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            wpa B2 = wpa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            vh7 vh7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, vh7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, rx1Var != null ? rx1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                t12 t12Var2 = chatActivityEnterView.R3;
                if (t12Var2 != null) {
                    t12Var2.o(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, rh7 rh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = rh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
