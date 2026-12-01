// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class mca {
    public int A;
    public int B;
    public int C;
    public Object D;
    public v77 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public dv1 J;
    public y9a K;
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
    public vjc e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public bn8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public z77 r;
    public z77 s;
    public TLRPC.WebPage t;
    public boolean u;
    public z77 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static mca a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static mca b(String str, long j, z77 z77Var, z77 z77Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, v77 v77Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, v77Var, z3, false);
    }

    public static mca c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, vjc vjcVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, z77 z77Var, z77 z77Var2, TLRPC.WebPage webPage, boolean z, z77 z77Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, v77 v77Var, boolean z3, boolean z4) {
        mca mcaVar = new mca();
        mcaVar.a = str;
        mcaVar.b = str2;
        mcaVar.c = messageMedia;
        mcaVar.d = tL_photo;
        mcaVar.e = vjcVar;
        mcaVar.f = user;
        mcaVar.g = tL_document;
        mcaVar.h = tL_game;
        mcaVar.i = tL_messageMediaPoll;
        mcaVar.m = tL_messageMediaInvoice;
        mcaVar.p = j;
        mcaVar.q = str3;
        mcaVar.r = z77Var;
        mcaVar.s = z77Var2;
        mcaVar.t = webPage;
        mcaVar.u = z;
        mcaVar.v = z77Var3;
        mcaVar.w = arrayList;
        mcaVar.x = replyMarkup;
        mcaVar.y = hashMap;
        mcaVar.z = z2;
        mcaVar.A = i;
        mcaVar.B = i2;
        mcaVar.C = i3;
        mcaVar.D = obj;
        mcaVar.E = v77Var;
        mcaVar.F = z3;
        mcaVar.G = z4;
        return mcaVar;
    }

    public static mca d(TLRPC.MessageMedia messageMedia, long j, z77 z77Var, z77 z77Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static mca e(TLRPC.TL_document tL_document, vjc vjcVar, String str, long j, z77 z77Var, z77 z77Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, vjcVar, null, tL_document, null, null, null, j, str, z77Var, z77Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static mca f(TLRPC.TL_document tL_document, vjc vjcVar, String str, long j, z77 z77Var, z77 z77Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, v77 v77Var, boolean z2) {
        return c(null, str2, null, null, vjcVar, null, tL_document, null, null, null, j, str, z77Var, z77Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, v77Var, z2, false);
    }

    public static mca g(TLRPC.User user, long j, z77 z77Var, z77 z77Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
