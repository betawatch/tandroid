// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iea {
    public int A;
    public int B;
    public int C;
    public Object D;
    public a97 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public qv1 J;
    public vba K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public qb7 T;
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
    public emc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public yo8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public e97 r;
    public e97 s;
    public TLRPC.WebPage t;
    public boolean u;
    public e97 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static iea a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static iea b(String str, long j, e97 e97Var, e97 e97Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, a97 a97Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, e97Var, e97Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, a97Var, z3, false);
    }

    public static iea c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, emc emcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, e97 e97Var, e97 e97Var2, TLRPC.WebPage webPage, boolean z, e97 e97Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, a97 a97Var, boolean z3, boolean z4) {
        iea ieaVar = new iea();
        ieaVar.a = str;
        ieaVar.b = str2;
        ieaVar.c = messageMedia;
        ieaVar.d = tL_photo;
        ieaVar.e = emcVar;
        ieaVar.f = user;
        ieaVar.g = tL_document;
        ieaVar.h = tL_game;
        ieaVar.i = tL_messageMediaPoll;
        ieaVar.m = tL_messageMediaInvoice;
        ieaVar.p = j;
        ieaVar.q = str3;
        ieaVar.r = e97Var;
        ieaVar.s = e97Var2;
        ieaVar.t = webPage;
        ieaVar.u = z;
        ieaVar.v = e97Var3;
        ieaVar.w = arrayList;
        ieaVar.x = replyMarkup;
        ieaVar.y = hashMap;
        ieaVar.z = z2;
        ieaVar.A = i;
        ieaVar.B = i2;
        ieaVar.C = i3;
        ieaVar.D = obj;
        ieaVar.E = a97Var;
        ieaVar.F = z3;
        ieaVar.G = z4;
        return ieaVar;
    }

    public static iea d(TLRPC.MessageMedia messageMedia, long j, e97 e97Var, e97 e97Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, e97Var, e97Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static iea e(TLRPC.TL_document tL_document, emc emcVar, String str, long j, e97 e97Var, e97 e97Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, emcVar, null, tL_document, null, null, null, j, str, e97Var, e97Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static iea f(TLRPC.TL_document tL_document, emc emcVar, String str, long j, e97 e97Var, e97 e97Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, a97 a97Var, boolean z2) {
        return c(null, str2, null, null, emcVar, null, tL_document, null, null, null, j, str, e97Var, e97Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, a97Var, z2, false);
    }

    public static iea g(TLRPC.User user, long j, e97 e97Var, e97 e97Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, e97Var, e97Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
