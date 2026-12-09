// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx1 implements Runnable {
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

    public /* synthetic */ dx1(b02 b02Var, Object obj, hu6 hu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = b02Var;
        this.b = obj;
        this.s = hu6Var;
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
        pa7 threadMessage;
        pa7 threadMessage2;
        pa7 threadMessage3;
        pa7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                la7 la7Var = (la7) this.w;
                int i = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, la7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                hu6 hu6Var = (hu6) obj;
                ChatActivityEnterView chatActivityEnterView = ((b02) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                kw1 kw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                i02 i02Var = chatActivityEnterView.O3;
                TL_stories.StoryItem F0 = i02Var != null ? i02Var.F0() : null;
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
                    gnc gncVar = hu6Var != null ? hu6Var.s : null;
                    if (gncVar != null && hu6Var != null) {
                        gncVar.s = true;
                        boolean b2 = gncVar.b();
                        gncVar.s = false;
                        gncVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        pfa pfaVar = new pfa();
                        if (hu6Var.b || (str = hu6Var.h) == null) {
                            String str3 = hu6Var.I;
                            if (str3 != null) {
                                pfaVar.c = str3;
                            }
                        } else {
                            pfaVar.c = str;
                            if (hu6Var.c()) {
                                pfaVar.y = hu6Var.clone();
                            }
                        }
                        pfaVar.e = hu6Var.c;
                        pfaVar.f = hu6Var.g;
                        pfaVar.g = hu6Var.e;
                        pfaVar.p = hu6Var.d();
                        pfaVar.o = hu6Var.b;
                        pfaVar.q = hu6Var.i();
                        pfaVar.z = hu6Var.m;
                        pfaVar.A = hu6Var.P;
                        CharSequence charSequence = hu6Var.a;
                        pfaVar.d = charSequence != null ? charSequence.toString() : null;
                        pfaVar.i = hu6Var.n;
                        pfaVar.j = hu6Var.r;
                        pfaVar.h = hu6Var.x;
                        pfaVar.k = hu6Var.s;
                        pfaVar.r = hu6Var.L;
                        pfaVar.t = qfa.h(hu6Var.a);
                        pfaVar.u = hu6Var.M;
                        pfaVar.w = hu6Var.N;
                        pfaVar.x = hu6Var.c();
                        arrayList.add(pfaVar);
                        hu6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        pa7 pa7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        qfa.W(a, arrayList, j, pa7Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, kw1Var != null ? kw1Var.X6() : null, chatActivityEnterView.n7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        qfa B = qfa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = hu6Var != null ? hu6Var.a : null;
                        TL_stories.StoryItem storyItem = F0;
                        pa7 pa7Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, gncVar, pa7Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, kw1Var != null ? kw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        dy6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (gi3.B(chatActivityEnterView.F3)) {
                            xi7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = F0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            dy6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (gi3.B(chatActivityEnterView.F3)) {
                                xi7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            kw1 kw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            pa7 pa7Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            qfa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, pa7Var3, threadMessage2, kw1Var != null ? kw1Var.X6() : null, hashMap, botInlineResult, null, kw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            qfa B2 = qfa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            pa7 pa7Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, pa7Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, kw1Var != null ? kw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                i02 i02Var2 = chatActivityEnterView.O3;
                if (i02Var2 != null) {
                    i02Var2.v(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, la7 la7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = la7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
