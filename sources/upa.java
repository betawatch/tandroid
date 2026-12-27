// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class upa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public rh7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public gx1 J;
    public hna K;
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
    public kk7 V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public String a;
    public r7c a0;
    public String b;
    public ArrayList b0;
    public TLRPC.MessageMedia c;
    public TLRPC.TL_photo d;
    public sje e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public gz8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public vh7 r;
    public vh7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public vh7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static upa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static upa b(String str, long j, vh7 vh7Var, vh7 vh7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, rh7 rh7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, vh7Var, vh7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, rh7Var, z3, false);
    }

    public static upa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, sje sjeVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, vh7 vh7Var, vh7 vh7Var2, TLRPC.WebPage webPage, boolean z, vh7 vh7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, rh7 rh7Var, boolean z3, boolean z4) {
        upa upaVar = new upa();
        upaVar.a = str;
        upaVar.b = str2;
        upaVar.c = messageMedia;
        upaVar.d = tL_photo;
        upaVar.e = sjeVar;
        upaVar.f = user;
        upaVar.g = tL_document;
        upaVar.h = tL_game;
        upaVar.i = tL_messageMediaPoll;
        upaVar.m = tL_messageMediaInvoice;
        upaVar.p = j;
        upaVar.q = str3;
        upaVar.r = vh7Var;
        upaVar.s = vh7Var2;
        upaVar.t = webPage;
        upaVar.u = z;
        upaVar.v = vh7Var3;
        upaVar.w = arrayList;
        upaVar.x = replyMarkup;
        upaVar.y = hashMap;
        upaVar.z = z2;
        upaVar.A = i;
        upaVar.B = i2;
        upaVar.C = i3;
        upaVar.D = obj;
        upaVar.E = rh7Var;
        upaVar.F = z3;
        upaVar.G = z4;
        return upaVar;
    }

    public static upa d(TLRPC.MessageMedia messageMedia, long j, vh7 vh7Var, vh7 vh7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, vh7Var, vh7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static upa e(TLRPC.TL_document tL_document, sje sjeVar, String str, long j, vh7 vh7Var, vh7 vh7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, sjeVar, null, tL_document, null, null, null, j, str, vh7Var, vh7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static upa f(TLRPC.TL_document tL_document, sje sjeVar, String str, long j, vh7 vh7Var, vh7 vh7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, rh7 rh7Var, boolean z2) {
        return c(null, str2, null, null, sjeVar, null, tL_document, null, null, null, j, str, vh7Var, vh7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, rh7Var, z2, false);
    }

    public static upa g(TLRPC.User user, long j, vh7 vh7Var, vh7 vh7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, vh7Var, vh7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
