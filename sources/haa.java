// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class haa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public o67 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public ov1 J;
    public u7a K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public e97 T;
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
    public qhc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public wk8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public s67 r;
    public s67 s;
    public TLRPC.WebPage t;
    public boolean u;
    public s67 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static haa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static haa b(String str, long j, s67 s67Var, s67 s67Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, o67 o67Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, s67Var, s67Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, o67Var, z3, false);
    }

    public static haa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, qhc qhcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, s67 s67Var, s67 s67Var2, TLRPC.WebPage webPage, boolean z, s67 s67Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, o67 o67Var, boolean z3, boolean z4) {
        haa haaVar = new haa();
        haaVar.a = str;
        haaVar.b = str2;
        haaVar.c = messageMedia;
        haaVar.d = tL_photo;
        haaVar.e = qhcVar;
        haaVar.f = user;
        haaVar.g = tL_document;
        haaVar.h = tL_game;
        haaVar.i = tL_messageMediaPoll;
        haaVar.m = tL_messageMediaInvoice;
        haaVar.p = j;
        haaVar.q = str3;
        haaVar.r = s67Var;
        haaVar.s = s67Var2;
        haaVar.t = webPage;
        haaVar.u = z;
        haaVar.v = s67Var3;
        haaVar.w = arrayList;
        haaVar.x = replyMarkup;
        haaVar.y = hashMap;
        haaVar.z = z2;
        haaVar.A = i;
        haaVar.B = i2;
        haaVar.C = i3;
        haaVar.D = obj;
        haaVar.E = o67Var;
        haaVar.F = z3;
        haaVar.G = z4;
        return haaVar;
    }

    public static haa d(TLRPC.MessageMedia messageMedia, long j, s67 s67Var, s67 s67Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, s67Var, s67Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static haa e(TLRPC.TL_document tL_document, qhc qhcVar, String str, long j, s67 s67Var, s67 s67Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, qhcVar, null, tL_document, null, null, null, j, str, s67Var, s67Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static haa f(TLRPC.TL_document tL_document, qhc qhcVar, String str, long j, s67 s67Var, s67 s67Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, o67 o67Var, boolean z2) {
        return c(null, str2, null, null, qhcVar, null, tL_document, null, null, null, j, str, s67Var, s67Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, o67Var, z2, false);
    }

    public static haa g(TLRPC.User user, long j, s67 s67Var, s67 s67Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, s67Var, s67Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
