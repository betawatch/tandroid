// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ada {
    public int A;
    public int B;
    public int C;
    public Object D;
    public o87 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public qv1 J;
    public maa K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public db7 T;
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
    public okc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public pn8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public s87 r;
    public s87 s;
    public TLRPC.WebPage t;
    public boolean u;
    public s87 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static ada a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static ada b(String str, long j, s87 s87Var, s87 s87Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, o87 o87Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, s87Var, s87Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, o87Var, z3, false);
    }

    public static ada c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, okc okcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, s87 s87Var, s87 s87Var2, TLRPC.WebPage webPage, boolean z, s87 s87Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, o87 o87Var, boolean z3, boolean z4) {
        ada adaVar = new ada();
        adaVar.a = str;
        adaVar.b = str2;
        adaVar.c = messageMedia;
        adaVar.d = tL_photo;
        adaVar.e = okcVar;
        adaVar.f = user;
        adaVar.g = tL_document;
        adaVar.h = tL_game;
        adaVar.i = tL_messageMediaPoll;
        adaVar.m = tL_messageMediaInvoice;
        adaVar.p = j;
        adaVar.q = str3;
        adaVar.r = s87Var;
        adaVar.s = s87Var2;
        adaVar.t = webPage;
        adaVar.u = z;
        adaVar.v = s87Var3;
        adaVar.w = arrayList;
        adaVar.x = replyMarkup;
        adaVar.y = hashMap;
        adaVar.z = z2;
        adaVar.A = i;
        adaVar.B = i2;
        adaVar.C = i3;
        adaVar.D = obj;
        adaVar.E = o87Var;
        adaVar.F = z3;
        adaVar.G = z4;
        return adaVar;
    }

    public static ada d(TLRPC.MessageMedia messageMedia, long j, s87 s87Var, s87 s87Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, s87Var, s87Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static ada e(TLRPC.TL_document tL_document, okc okcVar, String str, long j, s87 s87Var, s87 s87Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, okcVar, null, tL_document, null, null, null, j, str, s87Var, s87Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static ada f(TLRPC.TL_document tL_document, okc okcVar, String str, long j, s87 s87Var, s87 s87Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, o87 o87Var, boolean z2) {
        return c(null, str2, null, null, okcVar, null, tL_document, null, null, null, j, str, s87Var, s87Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, o87Var, z2, false);
    }

    public static ada g(TLRPC.User user, long j, s87 s87Var, s87 s87Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, s87Var, s87Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
