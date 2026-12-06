// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tea {
    public int A;
    public int B;
    public int C;
    public Object D;
    public g97 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public vv1 J;
    public gca K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public wb7 T;
    public boolean U;
    public long V;
    public long W;
    public long X;
    public TL_iv.RichMessage Y;
    public ArrayList Z;
    public String a;
    public String b;
    public TLRPC.MessageMedia c;
    public TLRPC.TL_photo d;
    public lmc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public gp8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public k97 r;
    public k97 s;
    public TLRPC.WebPage t;
    public boolean u;
    public k97 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static tea a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static tea b(String str, long j, k97 k97Var, k97 k97Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, g97 g97Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, k97Var, k97Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, g97Var, z3, false);
    }

    public static tea c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, lmc lmcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, k97 k97Var, k97 k97Var2, TLRPC.WebPage webPage, boolean z, k97 k97Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, g97 g97Var, boolean z3, boolean z4) {
        tea teaVar = new tea();
        teaVar.a = str;
        teaVar.b = str2;
        teaVar.c = messageMedia;
        teaVar.d = tL_photo;
        teaVar.e = lmcVar;
        teaVar.f = user;
        teaVar.g = tL_document;
        teaVar.h = tL_game;
        teaVar.i = tL_messageMediaPoll;
        teaVar.m = tL_messageMediaInvoice;
        teaVar.p = j;
        teaVar.q = str3;
        teaVar.r = k97Var;
        teaVar.s = k97Var2;
        teaVar.t = webPage;
        teaVar.u = z;
        teaVar.v = k97Var3;
        teaVar.w = arrayList;
        teaVar.x = replyMarkup;
        teaVar.y = hashMap;
        teaVar.z = z2;
        teaVar.A = i;
        teaVar.B = i2;
        teaVar.C = i3;
        teaVar.D = obj;
        teaVar.E = g97Var;
        teaVar.F = z3;
        teaVar.G = z4;
        return teaVar;
    }

    public static tea d(TLRPC.MessageMedia messageMedia, long j, k97 k97Var, k97 k97Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, k97Var, k97Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static tea e(TLRPC.TL_document tL_document, lmc lmcVar, String str, long j, k97 k97Var, k97 k97Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, lmcVar, null, tL_document, null, null, null, j, str, k97Var, k97Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static tea f(TLRPC.TL_document tL_document, lmc lmcVar, String str, long j, k97 k97Var, k97 k97Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, g97 g97Var, boolean z2) {
        return c(null, str2, null, null, lmcVar, null, tL_document, null, null, null, j, str, k97Var, k97Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, g97Var, z2, false);
    }

    public static tea g(TLRPC.User user, long j, k97 k97Var, k97 k97Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, k97Var, k97Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
