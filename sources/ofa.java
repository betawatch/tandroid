// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ofa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public la7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public zv1 J;
    public ada K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public bd7 T;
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
    public gnc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public lq8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public pa7 r;
    public pa7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public pa7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static ofa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static ofa b(String str, long j, pa7 pa7Var, pa7 pa7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, la7 la7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, pa7Var, pa7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, la7Var, z3, false);
    }

    public static ofa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, gnc gncVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, pa7 pa7Var, pa7 pa7Var2, TLRPC.WebPage webPage, boolean z, pa7 pa7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, la7 la7Var, boolean z3, boolean z4) {
        ofa ofaVar = new ofa();
        ofaVar.a = str;
        ofaVar.b = str2;
        ofaVar.c = messageMedia;
        ofaVar.d = tL_photo;
        ofaVar.e = gncVar;
        ofaVar.f = user;
        ofaVar.g = tL_document;
        ofaVar.h = tL_game;
        ofaVar.i = tL_messageMediaPoll;
        ofaVar.m = tL_messageMediaInvoice;
        ofaVar.p = j;
        ofaVar.q = str3;
        ofaVar.r = pa7Var;
        ofaVar.s = pa7Var2;
        ofaVar.t = webPage;
        ofaVar.u = z;
        ofaVar.v = pa7Var3;
        ofaVar.w = arrayList;
        ofaVar.x = replyMarkup;
        ofaVar.y = hashMap;
        ofaVar.z = z2;
        ofaVar.A = i;
        ofaVar.B = i2;
        ofaVar.C = i3;
        ofaVar.D = obj;
        ofaVar.E = la7Var;
        ofaVar.F = z3;
        ofaVar.G = z4;
        return ofaVar;
    }

    public static ofa d(TLRPC.MessageMedia messageMedia, long j, pa7 pa7Var, pa7 pa7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, pa7Var, pa7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static ofa e(TLRPC.TL_document tL_document, gnc gncVar, String str, long j, pa7 pa7Var, pa7 pa7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, gncVar, null, tL_document, null, null, null, j, str, pa7Var, pa7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static ofa f(TLRPC.TL_document tL_document, gnc gncVar, String str, long j, pa7 pa7Var, pa7 pa7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, la7 la7Var, boolean z2) {
        return c(null, str2, null, null, gncVar, null, tL_document, null, null, null, j, str, pa7Var, pa7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, la7Var, z2, false);
    }

    public static ofa g(TLRPC.User user, long j, pa7 pa7Var, pa7 pa7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, pa7Var, pa7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
