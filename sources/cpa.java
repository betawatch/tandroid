// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cpa {
    public int A;
    public int B;
    public int C;
    public Object D;
    public mh7 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public lx1 J;
    public pma K;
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
    public fk7 V;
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
    public bzc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public ly8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public qh7 r;
    public qh7 s;
    public TLRPC.WebPage t;
    public boolean u;
    public qh7 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static cpa a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static cpa b(String str, long j, qh7 qh7Var, qh7 qh7Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, mh7 mh7Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, qh7Var, qh7Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, mh7Var, z3, false);
    }

    public static cpa c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, bzc bzcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, qh7 qh7Var, qh7 qh7Var2, TLRPC.WebPage webPage, boolean z, qh7 qh7Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, mh7 mh7Var, boolean z3, boolean z4) {
        cpa cpaVar = new cpa();
        cpaVar.a = str;
        cpaVar.b = str2;
        cpaVar.c = messageMedia;
        cpaVar.d = tL_photo;
        cpaVar.e = bzcVar;
        cpaVar.f = user;
        cpaVar.g = tL_document;
        cpaVar.h = tL_game;
        cpaVar.i = tL_messageMediaPoll;
        cpaVar.m = tL_messageMediaInvoice;
        cpaVar.p = j;
        cpaVar.q = str3;
        cpaVar.r = qh7Var;
        cpaVar.s = qh7Var2;
        cpaVar.t = webPage;
        cpaVar.u = z;
        cpaVar.v = qh7Var3;
        cpaVar.w = arrayList;
        cpaVar.x = replyMarkup;
        cpaVar.y = hashMap;
        cpaVar.z = z2;
        cpaVar.A = i;
        cpaVar.B = i2;
        cpaVar.C = i3;
        cpaVar.D = obj;
        cpaVar.E = mh7Var;
        cpaVar.F = z3;
        cpaVar.G = z4;
        return cpaVar;
    }

    public static cpa d(TLRPC.MessageMedia messageMedia, long j, qh7 qh7Var, qh7 qh7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, qh7Var, qh7Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static cpa e(TLRPC.TL_document tL_document, bzc bzcVar, String str, long j, qh7 qh7Var, qh7 qh7Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, bzcVar, null, tL_document, null, null, null, j, str, qh7Var, qh7Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static cpa f(TLRPC.TL_document tL_document, bzc bzcVar, String str, long j, qh7 qh7Var, qh7 qh7Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, mh7 mh7Var, boolean z2) {
        return c(null, str2, null, null, bzcVar, null, tL_document, null, null, null, j, str, qh7Var, qh7Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, mh7Var, z2, false);
    }

    public static cpa g(TLRPC.User user, long j, qh7 qh7Var, qh7 qh7Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, qh7Var, qh7Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
