// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gfa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public y97 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public wv1 J;
    public tca K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public pc7 T;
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
    public wmc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public bq8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public ca7 r;
    public ca7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public ca7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static gfa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static gfa b(String str, long j, ca7 ca7Var, ca7 ca7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, y97 y97Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, ca7Var, ca7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, y97Var, z3, false);
    }

    public static gfa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, wmc wmcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, ca7 ca7Var, ca7 ca7Var2, TLRPC.WebPage webPage, boolean z, ca7 ca7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, y97 y97Var, boolean z3, boolean z4) {
        gfa gfaVar = new gfa();
        gfaVar.a = str;
        gfaVar.b = str2;
        gfaVar.c = messageMedia;
        gfaVar.d = tL_photo;
        gfaVar.e = wmcVar;
        gfaVar.f = user;
        gfaVar.g = tL_document;
        gfaVar.h = tL_game;
        gfaVar.i = tL_messageMediaPoll;
        gfaVar.m = tL_messageMediaInvoice;
        gfaVar.p = j;
        gfaVar.q = str3;
        gfaVar.r = ca7Var;
        gfaVar.s = ca7Var2;
        gfaVar.t = webPage;
        gfaVar.u = z;
        gfaVar.v = ca7Var3;
        gfaVar.w = arrayList;
        gfaVar.x = replyMarkup;
        gfaVar.y = hashMap;
        gfaVar.z = z2;
        gfaVar.A = i;
        gfaVar.B = i2;
        gfaVar.C = i3;
        gfaVar.D = obj;
        gfaVar.E = y97Var;
        gfaVar.F = z3;
        gfaVar.G = z4;
        return gfaVar;
    }

    public static gfa d(TLRPC.MessageMedia messageMedia, long j, ca7 ca7Var, ca7 ca7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, ca7Var, ca7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static gfa e(TLRPC.TL_document tL_document, wmc wmcVar, String str, long j, ca7 ca7Var, ca7 ca7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, wmcVar, null, tL_document, null, null, null, j, str, ca7Var, ca7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static gfa f(TLRPC.TL_document tL_document, wmc wmcVar, String str, long j, ca7 ca7Var, ca7 ca7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, y97 y97Var, boolean z2) {
        return c(null, str2, null, null, wmcVar, null, tL_document, null, null, null, j, str, ca7Var, ca7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, y97Var, z2, false);
    }

    public static gfa g(TLRPC.User user, long j, ca7 ca7Var, ca7 ca7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, ca7Var, ca7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
