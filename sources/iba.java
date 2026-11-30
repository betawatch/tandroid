// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iba {
    public int A;
    public int B;
    public int C;
    public Object D;
    public w67 E;
    public boolean F;
    public boolean G;
    public TL_stories.StoryItem H;
    public TL_stories.StoryItem I;
    public ru1 J;
    public u8a K;
    public boolean L;
    public String M;
    public int N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public boolean S;
    public k97 T;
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
    public nic e;
    public TLRPC.User f;
    public TLRPC.TL_document g;
    public TLRPC.TL_game h;
    public TLRPC.TL_messageMediaPoll i;
    public vl8 j;
    public int k;
    public TLRPC.TL_messageMediaToDo l;
    public TLRPC.TL_messageMediaInvoice m;
    public TLRPC.TL_messageMediaWebPage n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public a77 r;
    public a77 s;
    public TLRPC.WebPage t;
    public boolean u;
    public a77 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static iba a(long j, String str) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static iba b(String str, long j, a77 a77Var, a77 a77Var2, TLRPC.WebPage webPage, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, w67 w67Var, boolean z3) {
        return c(str, null, null, null, null, null, null, null, null, null, j, null, a77Var, a77Var2, webPage, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, w67Var, z3, false);
    }

    public static iba c(String str, String str2, TLRPC.MessageMedia messageMedia, TLRPC.TL_photo tL_photo, nic nicVar, TLRPC.User user, TLRPC.TL_document tL_document, TLRPC.TL_game tL_game, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, a77 a77Var, a77 a77Var2, TLRPC.WebPage webPage, boolean z, a77 a77Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, w67 w67Var, boolean z3, boolean z4) {
        iba ibaVar = new iba();
        ibaVar.a = str;
        ibaVar.b = str2;
        ibaVar.c = messageMedia;
        ibaVar.d = tL_photo;
        ibaVar.e = nicVar;
        ibaVar.f = user;
        ibaVar.g = tL_document;
        ibaVar.h = tL_game;
        ibaVar.i = tL_messageMediaPoll;
        ibaVar.m = tL_messageMediaInvoice;
        ibaVar.p = j;
        ibaVar.q = str3;
        ibaVar.r = a77Var;
        ibaVar.s = a77Var2;
        ibaVar.t = webPage;
        ibaVar.u = z;
        ibaVar.v = a77Var3;
        ibaVar.w = arrayList;
        ibaVar.x = replyMarkup;
        ibaVar.y = hashMap;
        ibaVar.z = z2;
        ibaVar.A = i;
        ibaVar.B = i2;
        ibaVar.C = i3;
        ibaVar.D = obj;
        ibaVar.E = w67Var;
        ibaVar.F = z3;
        ibaVar.G = z4;
        return ibaVar;
    }

    public static iba d(TLRPC.MessageMedia messageMedia, long j, a77 a77Var, a77 a77Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return c(null, null, messageMedia, null, null, null, null, null, null, null, j, null, a77Var, a77Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static iba e(TLRPC.TL_document tL_document, nic nicVar, String str, long j, a77 a77Var, a77 a77Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return c(null, str2, null, null, nicVar, null, tL_document, null, null, null, j, str, a77Var, a77Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static iba f(TLRPC.TL_document tL_document, nic nicVar, String str, long j, a77 a77Var, a77 a77Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, w67 w67Var, boolean z2) {
        return c(null, str2, null, null, nicVar, null, tL_document, null, null, null, j, str, a77Var, a77Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, w67Var, z2, false);
    }

    public static iba g(TLRPC.User user, long j, a77 a77Var, a77 a77Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return c(null, null, null, null, null, user, null, null, null, null, j, null, a77Var, a77Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }
}
