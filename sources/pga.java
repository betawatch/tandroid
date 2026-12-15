// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pga {
    public int A;
    public int B;
    public int C;
    public Object D;
    public xa7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public vv1 J;
    public bea K;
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
    public qd7 V;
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
    public zoc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public fr8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public bb7 r;
    public bb7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public bb7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static pga a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static pga b(String str, long j, bb7 bb7Var, bb7 bb7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, xa7 xa7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, bb7Var, bb7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, xa7Var, z3, false);
    }

    public static pga c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, zoc zocVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, bb7 bb7Var, bb7 bb7Var2, TLRPC.WebPage webPage, boolean z, bb7 bb7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, xa7 xa7Var, boolean z3, boolean z4) {
        pga pgaVar = new pga();
        pgaVar.a = str;
        pgaVar.b = str2;
        pgaVar.c = messageMedia;
        pgaVar.d = tL_photo;
        pgaVar.e = zocVar;
        pgaVar.f = user;
        pgaVar.g = tL_document;
        pgaVar.h = tL_game;
        pgaVar.i = tL_messageMediaPoll;
        pgaVar.m = tL_messageMediaInvoice;
        pgaVar.p = j;
        pgaVar.q = str3;
        pgaVar.r = bb7Var;
        pgaVar.s = bb7Var2;
        pgaVar.t = webPage;
        pgaVar.u = z;
        pgaVar.v = bb7Var3;
        pgaVar.w = arrayList;
        pgaVar.x = replyMarkup;
        pgaVar.y = hashMap;
        pgaVar.z = z2;
        pgaVar.A = i;
        pgaVar.B = i2;
        pgaVar.C = i3;
        pgaVar.D = obj;
        pgaVar.E = xa7Var;
        pgaVar.F = z3;
        pgaVar.G = z4;
        return pgaVar;
    }

    public static pga d(TLRPC.MessageMedia messageMedia, long j, bb7 bb7Var, bb7 bb7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, bb7Var, bb7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static pga e(TLRPC.TL_document tL_document, zoc zocVar, String str, long j, bb7 bb7Var, bb7 bb7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, zocVar, null, tL_document, null, null, null, j, str, bb7Var, bb7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static pga f(TLRPC.TL_document tL_document, zoc zocVar, String str, long j, bb7 bb7Var, bb7 bb7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, xa7 xa7Var, boolean z2) {
        return c(null, str2, null, null, zocVar, null, tL_document, null, null, null, j, str, bb7Var, bb7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, xa7Var, z2, false);
    }

    public static pga g(TLRPC.User user, long j, bb7 bb7Var, bb7 bb7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, bb7Var, bb7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
