// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx1 implements Runnable {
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

    public /* synthetic */ fx1(xz1 xz1Var, Object obj, wu6 wu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = wu6Var;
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
        db7 threadMessage;
        db7 threadMessage2;
        db7 threadMessage3;
        db7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                za7 za7Var = (za7) this.w;
                int i = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, za7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                wu6 wu6Var = (wu6) obj;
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
                    bpc bpcVar = wu6Var != null ? wu6Var.s : null;
                    if (bpcVar != null && wu6Var != null) {
                        bpcVar.s = true;
                        boolean b2 = bpcVar.b();
                        bpcVar.s = false;
                        bpcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        sga sgaVar = new sga();
                        if (wu6Var.b || (str = wu6Var.h) == null) {
                            String str3 = wu6Var.I;
                            if (str3 != null) {
                                sgaVar.c = str3;
                            }
                        } else {
                            sgaVar.c = str;
                            if (wu6Var.c()) {
                                sgaVar.y = wu6Var.clone();
                            }
                        }
                        sgaVar.e = wu6Var.c;
                        sgaVar.f = wu6Var.g;
                        sgaVar.g = wu6Var.e;
                        sgaVar.p = wu6Var.d();
                        sgaVar.o = wu6Var.b;
                        sgaVar.q = wu6Var.i();
                        sgaVar.z = wu6Var.m;
                        sgaVar.A = wu6Var.P;
                        CharSequence charSequence = wu6Var.a;
                        sgaVar.d = charSequence != null ? charSequence.toString() : null;
                        sgaVar.i = wu6Var.n;
                        sgaVar.j = wu6Var.r;
                        sgaVar.h = wu6Var.x;
                        sgaVar.k = wu6Var.s;
                        sgaVar.r = wu6Var.L;
                        sgaVar.t = tga.h(wu6Var.a);
                        sgaVar.u = wu6Var.M;
                        sgaVar.w = wu6Var.N;
                        sgaVar.x = wu6Var.c();
                        arrayList.add(sgaVar);
                        wu6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        db7 db7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        tga.W(a, arrayList, j, db7Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, gw1Var != null ? gw1Var.W6() : null, chatActivityEnterView.l7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        tga B = tga.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = wu6Var != null ? wu6Var.a : null;
                        TL_stories.StoryItem storyItem = q0;
                        db7 db7Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, bpcVar, db7Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, gw1Var != null ? gw1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        sy6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (si3.B(chatActivityEnterView.F3)) {
                            oj7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = q0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            sy6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (si3.B(chatActivityEnterView.F3)) {
                                oj7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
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
                            db7 db7Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            tga.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, db7Var3, threadMessage2, gw1Var != null ? gw1Var.W6() : null, hashMap, botInlineResult, null, gw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            tga B2 = tga.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            db7 db7Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, db7Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, gw1Var != null ? gw1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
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

    public /* synthetic */ fx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, za7 za7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = za7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
