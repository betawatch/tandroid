// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class loa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public qg7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public ow1 J;
    public yla K;
    public boolean L;
    public boolean M;
    public ArrayList N;
    public String O;
    public int P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public boolean U;
    public ij7 V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public String a;
    public TL_iv.RichMessage a0;
    public String b;
    public ArrayList b0;
    public TLRPC.MessageMedia c;
    public TLRPC.TL_photo d;
    public byc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public yx8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public ug7 r;
    public ug7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public ug7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static loa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static loa b(String str, long j, ug7 ug7Var, ug7 ug7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, qg7 qg7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, ug7Var, ug7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, qg7Var, z3, false);
    }

    public static loa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, byc bycVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, ug7 ug7Var, ug7 ug7Var2, TLRPC.WebPage webPage, boolean z, ug7 ug7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, qg7 qg7Var, boolean z3, boolean z4) {
        loa loaVar = new loa();
        loaVar.a = str;
        loaVar.b = str2;
        loaVar.c = messageMedia;
        loaVar.d = tL_photo;
        loaVar.e = bycVar;
        loaVar.f = user;
        loaVar.g = tL_document;
        loaVar.h = tL_game;
        loaVar.i = tL_messageMediaPoll;
        loaVar.m = tL_messageMediaInvoice;
        loaVar.p = j;
        loaVar.q = str3;
        loaVar.r = ug7Var;
        loaVar.s = ug7Var2;
        loaVar.t = webPage;
        loaVar.u = z;
        loaVar.v = ug7Var3;
        loaVar.w = arrayList;
        loaVar.x = replyMarkup;
        loaVar.y = hashMap;
        loaVar.z = z2;
        loaVar.A = i;
        loaVar.B = i2;
        loaVar.C = i3;
        loaVar.D = obj;
        loaVar.E = qg7Var;
        loaVar.F = z3;
        loaVar.G = z4;
        return loaVar;
    }

    public static loa d(TLRPC.MessageMedia messageMedia, long j, ug7 ug7Var, ug7 ug7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, ug7Var, ug7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static loa e(TLRPC.TL_document tL_document, byc bycVar, String str, long j, ug7 ug7Var, ug7 ug7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, bycVar, null, tL_document, null, null, null, j, str, ug7Var, ug7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static loa f(TLRPC.TL_document tL_document, byc bycVar, String str, long j, ug7 ug7Var, ug7 ug7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, qg7 qg7Var, boolean z2) {
        return c(null, str2, null, null, bycVar, null, tL_document, null, null, null, j, str, ug7Var, ug7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, qg7Var, z2, false);
    }

    public static loa g(TLRPC.User user, long j, ug7 ug7Var, ug7 ug7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, ug7Var, ug7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
