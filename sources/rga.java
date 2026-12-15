// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rga {
    public int A;
    public int B;
    public int C;
    public Object D;
    public za7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public vv1 J;
    public dea K;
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
    public sd7 V;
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
    public bpc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public hr8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public db7 r;
    public db7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public db7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static rga a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static rga b(String str, long j, db7 db7Var, db7 db7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, za7 za7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, db7Var, db7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, za7Var, z3, false);
    }

    public static rga c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, bpc bpcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, db7 db7Var, db7 db7Var2, TLRPC.WebPage webPage, boolean z, db7 db7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, za7 za7Var, boolean z3, boolean z4) {
        rga rgaVar = new rga();
        rgaVar.a = str;
        rgaVar.b = str2;
        rgaVar.c = messageMedia;
        rgaVar.d = tL_photo;
        rgaVar.e = bpcVar;
        rgaVar.f = user;
        rgaVar.g = tL_document;
        rgaVar.h = tL_game;
        rgaVar.i = tL_messageMediaPoll;
        rgaVar.m = tL_messageMediaInvoice;
        rgaVar.p = j;
        rgaVar.q = str3;
        rgaVar.r = db7Var;
        rgaVar.s = db7Var2;
        rgaVar.t = webPage;
        rgaVar.u = z;
        rgaVar.v = db7Var3;
        rgaVar.w = arrayList;
        rgaVar.x = replyMarkup;
        rgaVar.y = hashMap;
        rgaVar.z = z2;
        rgaVar.A = i;
        rgaVar.B = i2;
        rgaVar.C = i3;
        rgaVar.D = obj;
        rgaVar.E = za7Var;
        rgaVar.F = z3;
        rgaVar.G = z4;
        return rgaVar;
    }

    public static rga d(TLRPC.MessageMedia messageMedia, long j, db7 db7Var, db7 db7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, db7Var, db7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static rga e(TLRPC.TL_document tL_document, bpc bpcVar, String str, long j, db7 db7Var, db7 db7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, bpcVar, null, tL_document, null, null, null, j, str, db7Var, db7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static rga f(TLRPC.TL_document tL_document, bpc bpcVar, String str, long j, db7 db7Var, db7 db7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, za7 za7Var, boolean z2) {
        return c(null, str2, null, null, bpcVar, null, tL_document, null, null, null, j, str, db7Var, db7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, za7Var, z2, false);
    }

    public static rga g(TLRPC.User user, long j, db7 db7Var, db7 db7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, db7Var, db7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
