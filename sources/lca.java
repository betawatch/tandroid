// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lca {
    public int A;
    public int B;
    public int C;
    public Object D;
    public w77 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public dv1 J;
    public x9a K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public la7 T;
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
    public sjc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public an8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public a87 r;
    public a87 s;
    public TLRPC.WebPage t;
    public boolean u;
    public a87 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static lca a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static lca b(String str, long j, a87 a87Var, a87 a87Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, w77 w77Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, a87Var, a87Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, w77Var, z3, false);
    }

    public static lca c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, sjc sjcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, a87 a87Var, a87 a87Var2, TLRPC.WebPage webPage, boolean z, a87 a87Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, w77 w77Var, boolean z3, boolean z4) {
        lca lcaVar = new lca();
        lcaVar.a = str;
        lcaVar.b = str2;
        lcaVar.c = messageMedia;
        lcaVar.d = tL_photo;
        lcaVar.e = sjcVar;
        lcaVar.f = user;
        lcaVar.g = tL_document;
        lcaVar.h = tL_game;
        lcaVar.i = tL_messageMediaPoll;
        lcaVar.m = tL_messageMediaInvoice;
        lcaVar.p = j;
        lcaVar.q = str3;
        lcaVar.r = a87Var;
        lcaVar.s = a87Var2;
        lcaVar.t = webPage;
        lcaVar.u = z;
        lcaVar.v = a87Var3;
        lcaVar.w = arrayList;
        lcaVar.x = replyMarkup;
        lcaVar.y = hashMap;
        lcaVar.z = z2;
        lcaVar.A = i;
        lcaVar.B = i2;
        lcaVar.C = i3;
        lcaVar.D = obj;
        lcaVar.E = w77Var;
        lcaVar.F = z3;
        lcaVar.G = z4;
        return lcaVar;
    }

    public static lca d(TLRPC.MessageMedia messageMedia, long j, a87 a87Var, a87 a87Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, a87Var, a87Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static lca e(TLRPC.TL_document tL_document, sjc sjcVar, String str, long j, a87 a87Var, a87 a87Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, sjcVar, null, tL_document, null, null, null, j, str, a87Var, a87Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static lca f(TLRPC.TL_document tL_document, sjc sjcVar, String str, long j, a87 a87Var, a87 a87Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, w77 w77Var, boolean z2) {
        return c(null, str2, null, null, sjcVar, null, tL_document, null, null, null, j, str, a87Var, a87Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, w77Var, z2, false);
    }

    public static lca g(TLRPC.User user, long j, a87 a87Var, a87 a87Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, a87Var, a87Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
