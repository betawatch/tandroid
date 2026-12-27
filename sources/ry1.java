// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry1 implements Runnable {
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

    public /* synthetic */ ry1(m12 m12Var, Object obj, f17 f17Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = m12Var;
        this.b = obj;
        this.s = f17Var;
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
        hh7 threadMessage;
        hh7 threadMessage2;
        hh7 threadMessage3;
        hh7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                dh7 dh7Var = (dh7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, dh7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                f17 f17Var = (f17) obj;
                ChatActivityEnterView chatActivityEnterView = ((m12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                qx1 qx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                s12 s12Var = chatActivityEnterView.R3;
                TL_stories.StoryItem v0 = s12Var != null ? s12Var.v0() : null;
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
                    die dieVar = f17Var != null ? f17Var.s : null;
                    if (dieVar != null && f17Var != null) {
                        dieVar.s = true;
                        boolean b2 = dieVar.b();
                        dieVar.s = false;
                        dieVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        woa woaVar = new woa();
                        if (f17Var.b || (str = f17Var.h) == null) {
                            String str3 = f17Var.I;
                            if (str3 != null) {
                                woaVar.c = str3;
                            }
                        } else {
                            woaVar.c = str;
                            if (f17Var.c()) {
                                woaVar.y = f17Var.clone();
                            }
                        }
                        woaVar.e = f17Var.c;
                        woaVar.f = f17Var.g;
                        woaVar.g = f17Var.e;
                        woaVar.p = f17Var.d();
                        woaVar.o = f17Var.b;
                        woaVar.q = f17Var.i();
                        woaVar.z = f17Var.m;
                        woaVar.A = f17Var.P;
                        CharSequence charSequence = f17Var.a;
                        woaVar.d = charSequence != null ? charSequence.toString() : null;
                        woaVar.i = f17Var.n;
                        woaVar.j = f17Var.r;
                        woaVar.h = f17Var.x;
                        woaVar.k = f17Var.s;
                        woaVar.r = f17Var.L;
                        woaVar.t = xoa.h(f17Var.a);
                        woaVar.u = f17Var.M;
                        woaVar.w = f17Var.N;
                        woaVar.x = f17Var.c();
                        arrayList.add(woaVar);
                        f17Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        hh7 hh7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        xoa.W(a, arrayList, j, hh7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, qx1Var != null ? qx1Var.h7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        xoa B = xoa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = f17Var != null ? f17Var.a : null;
                        TL_stories.StoryItem storyItem = v0;
                        hh7 hh7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, dieVar, hh7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, qx1Var != null ? qx1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        c57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (cm3.B(chatActivityEnterView.I3)) {
                            wp7.w1(chatActivityEnterView.V.a).L4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = v0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            c57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (cm3.B(chatActivityEnterView.I3)) {
                                wp7.w1(chatActivityEnterView.V.a).L4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            qx1 qx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            hh7 hh7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            xoa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.N3, hh7Var3, threadMessage2, qx1Var != null ? qx1Var.h7() : null, hashMap, botInlineResult, null, qx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            xoa B2 = xoa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            hh7 hh7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, hh7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, qx1Var != null ? qx1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                s12 s12Var2 = chatActivityEnterView.R3;
                if (s12Var2 != null) {
                    s12Var2.o(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ry1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, dh7 dh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = dh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
