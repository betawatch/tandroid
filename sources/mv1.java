// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv1 implements Runnable {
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

    public /* synthetic */ mv1(ey1 ey1Var, Object obj, vp6 vp6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ey1Var;
        this.b = obj;
        this.s = vp6Var;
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
        n57 threadMessage;
        n57 threadMessage2;
        n57 threadMessage3;
        n57 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                j57 j57Var = (j57) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).i1((dsb) obj, this.n, j57Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                vp6 vp6Var = (vp6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ey1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                ku1 ku1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.h2(false, true, false, true);
                }
                iy1 iy1Var = chatActivityEnterView.R3;
                i0d w0 = iy1Var != null ? iy1Var.w0() : null;
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof dsb;
                boolean z5 = this.c;
                int i = this.d;
                int i2 = this.e;
                Long l = this.h;
                int i3 = i;
                String str2 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    dsb dsbVar = (dsb) obj3;
                    bmf bmfVar = vp6Var != null ? vp6Var.s : null;
                    if (bmfVar != null && vp6Var != null) {
                        bmfVar.s = true;
                        boolean b2 = bmfVar.b();
                        bmfVar.s = false;
                        bmfVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        t6a t6aVar = new t6a();
                        if (vp6Var.b || (str = vp6Var.h) == null) {
                            String str3 = vp6Var.I;
                            if (str3 != null) {
                                t6aVar.c = str3;
                            }
                        } else {
                            t6aVar.c = str;
                            if (vp6Var.c()) {
                                t6aVar.y = vp6Var.clone();
                            }
                        }
                        t6aVar.e = vp6Var.c;
                        t6aVar.f = vp6Var.g;
                        t6aVar.g = vp6Var.e;
                        t6aVar.p = vp6Var.d();
                        t6aVar.o = vp6Var.b;
                        t6aVar.q = vp6Var.i();
                        t6aVar.z = vp6Var.m;
                        t6aVar.A = vp6Var.P;
                        CharSequence charSequence = vp6Var.a;
                        t6aVar.d = charSequence != null ? charSequence.toString() : null;
                        t6aVar.i = vp6Var.n;
                        t6aVar.j = vp6Var.r;
                        t6aVar.h = vp6Var.x;
                        t6aVar.k = vp6Var.s;
                        t6aVar.r = vp6Var.L;
                        t6aVar.t = u6a.h(vp6Var.a);
                        t6aVar.u = vp6Var.M;
                        t6aVar.w = vp6Var.N;
                        t6aVar.x = vp6Var.c();
                        arrayList.add(t6aVar);
                        vp6Var.e();
                        l5 a = l5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        n57 n57Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        u6a.W(a, arrayList, j, n57Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, ku1Var != null ? ku1Var.h7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        u6a B = u6a.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = vp6Var != null ? vp6Var.a : null;
                        i0d i0dVar = w0;
                        n57 n57Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(dsbVar, str2, j2, charSequence2, bmfVar, n57Var2, threadMessage3, i0dVar, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, ku1Var != null ? ku1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        ut6.e0(chatActivityEnterView.U).c(dsbVar, (int) (System.currentTimeMillis() / 1000), true);
                        if (pth.B(chatActivityEnterView.I3)) {
                            rd7.w1(chatActivityEnterView.V.a).J4(dsbVar, obj4);
                        }
                    }
                } else {
                    z = z5;
                    i0d i0dVar2 = w0;
                    if (obj3 instanceof ghb) {
                        ghb ghbVar = (ghb) obj3;
                        if (ghbVar.document != null) {
                            ut6.e0(chatActivityEnterView.U).c(ghbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (pth.B(chatActivityEnterView.I3)) {
                                rd7.w1(chatActivityEnterView.V.a).J4(ghbVar.document, obj4);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", ghbVar.id);
                        hashMap.put("query_id", String.valueOf(ghbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (i0dVar2 == null) {
                            ku1 ku1Var2 = chatActivityEnterView.H3;
                            l5 l5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            n57 n57Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            u6a.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), l5Var, chatActivityEnterView.N3, n57Var3, threadMessage2, ku1Var != null ? ku1Var.h7() : null, ghbVar, null, hashMap, ku1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            u6a B2 = u6a.B(chatActivityEnterView.U);
                            dsb dsbVar2 = ghbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            n57 n57Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(dsbVar2, str2, j4, n57Var4, threadMessage, i0dVar2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, ku1Var != null ? ku1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.g2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                iy1 iy1Var2 = chatActivityEnterView.R3;
                if (iy1Var2 != null) {
                    iy1Var2.P(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mv1(ChatActivityEnterView chatActivityEnterView, dsb dsbVar, String str, j57 j57Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = dsbVar;
        this.n = str;
        this.w = j57Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
