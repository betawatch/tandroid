// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oga {
    public int A;
    public int B;
    public int C;
    public Object D;
    public wa7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public vv1 J;
    public aea K;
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
    public pd7 V;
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
    public xoc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public er8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public ab7 r;
    public ab7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public ab7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static oga a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static oga b(String str, long j, ab7 ab7Var, ab7 ab7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, wa7 wa7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, ab7Var, ab7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, wa7Var, z3, false);
    }

    public static oga c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, xoc xocVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, ab7 ab7Var, ab7 ab7Var2, TLRPC.WebPage webPage, boolean z, ab7 ab7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, wa7 wa7Var, boolean z3, boolean z4) {
        oga ogaVar = new oga();
        ogaVar.a = str;
        ogaVar.b = str2;
        ogaVar.c = messageMedia;
        ogaVar.d = tL_photo;
        ogaVar.e = xocVar;
        ogaVar.f = user;
        ogaVar.g = tL_document;
        ogaVar.h = tL_game;
        ogaVar.i = tL_messageMediaPoll;
        ogaVar.m = tL_messageMediaInvoice;
        ogaVar.p = j;
        ogaVar.q = str3;
        ogaVar.r = ab7Var;
        ogaVar.s = ab7Var2;
        ogaVar.t = webPage;
        ogaVar.u = z;
        ogaVar.v = ab7Var3;
        ogaVar.w = arrayList;
        ogaVar.x = replyMarkup;
        ogaVar.y = hashMap;
        ogaVar.z = z2;
        ogaVar.A = i;
        ogaVar.B = i2;
        ogaVar.C = i3;
        ogaVar.D = obj;
        ogaVar.E = wa7Var;
        ogaVar.F = z3;
        ogaVar.G = z4;
        return ogaVar;
    }

    public static oga d(TLRPC.MessageMedia messageMedia, long j, ab7 ab7Var, ab7 ab7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, ab7Var, ab7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static oga e(TLRPC.TL_document tL_document, xoc xocVar, String str, long j, ab7 ab7Var, ab7 ab7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, xocVar, null, tL_document, null, null, null, j, str, ab7Var, ab7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static oga f(TLRPC.TL_document tL_document, xoc xocVar, String str, long j, ab7 ab7Var, ab7 ab7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, wa7 wa7Var, boolean z2) {
        return c(null, str2, null, null, xocVar, null, tL_document, null, null, null, j, str, ab7Var, ab7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, wa7Var, z2, false);
    }

    public static oga g(TLRPC.User user, long j, ab7 ab7Var, ab7 ab7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, ab7Var, ab7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
