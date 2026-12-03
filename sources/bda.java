// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bda {
    public int A;
    public int B;
    public int C;
    public Object D;
    public q87 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public rv1 J;
    public naa K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public fb7 T;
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
    public pkc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public qn8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public u87 r;
    public u87 s;
    public TLRPC.WebPage t;
    public boolean u;
    public u87 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static bda a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static bda b(String str, long j, u87 u87Var, u87 u87Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, q87 q87Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, u87Var, u87Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, q87Var, z3, false);
    }

    public static bda c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, pkc pkcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, u87 u87Var, u87 u87Var2, TLRPC.WebPage webPage, boolean z, u87 u87Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, q87 q87Var, boolean z3, boolean z4) {
        bda bdaVar = new bda();
        bdaVar.a = str;
        bdaVar.b = str2;
        bdaVar.c = messageMedia;
        bdaVar.d = tL_photo;
        bdaVar.e = pkcVar;
        bdaVar.f = user;
        bdaVar.g = tL_document;
        bdaVar.h = tL_game;
        bdaVar.i = tL_messageMediaPoll;
        bdaVar.m = tL_messageMediaInvoice;
        bdaVar.p = j;
        bdaVar.q = str3;
        bdaVar.r = u87Var;
        bdaVar.s = u87Var2;
        bdaVar.t = webPage;
        bdaVar.u = z;
        bdaVar.v = u87Var3;
        bdaVar.w = arrayList;
        bdaVar.x = replyMarkup;
        bdaVar.y = hashMap;
        bdaVar.z = z2;
        bdaVar.A = i;
        bdaVar.B = i2;
        bdaVar.C = i3;
        bdaVar.D = obj;
        bdaVar.E = q87Var;
        bdaVar.F = z3;
        bdaVar.G = z4;
        return bdaVar;
    }

    public static bda d(TLRPC.MessageMedia messageMedia, long j, u87 u87Var, u87 u87Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, u87Var, u87Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static bda e(TLRPC.TL_document tL_document, pkc pkcVar, String str, long j, u87 u87Var, u87 u87Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, pkcVar, null, tL_document, null, null, null, j, str, u87Var, u87Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static bda f(TLRPC.TL_document tL_document, pkc pkcVar, String str, long j, u87 u87Var, u87 u87Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, q87 q87Var, boolean z2) {
        return c(null, str2, null, null, pkcVar, null, tL_document, null, null, null, j, str, u87Var, u87Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, q87Var, z2, false);
    }

    public static bda g(TLRPC.User user, long j, u87 u87Var, u87 u87Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, u87Var, u87Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
