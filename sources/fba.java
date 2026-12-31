// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fba {
    public int A;
    public int B;
    public int C;
    public Object D;
    public v77 E;
    public boolean F;
    public boolean G;
    public e0d H;
    public e0d I;
    public nu1 J;
    public v8a K;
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
    public ha7 V;
    public boolean W;
    public long X;
    public long Y;
    public long Z;
    public String a;
    public trc a0;
    public String b;
    public ArrayList b0;
    public mfc c;
    public TLRPC.TL_photo d;
    public bmf e;
    public s8d f;
    public TLRPC.TL_document g;
    public kyb h;
    public hgc i;
    public tn8 j;
    public int k;
    public kgc l;
    public TLRPC.TL_messageMediaInvoice m;
    public ogc n;
    public TLRPC.PhotoSize o;
    public long p;
    public String q;
    public z77 r;
    public z77 s;
    public tcd t;
    public boolean u;
    public z77 v;
    public ArrayList w;
    public TLRPC.ReplyMarkup x;
    public HashMap y;
    public boolean z;

    public static fba a(long j, String str) {
        return e(str, null, null, null, null, null, null, null, null, null, j, null, null, null, null, true, null, null, null, null, false, 0, 0, 0, null, null, false, false);
    }

    public static fba b(mfc mfcVar, long j, z77 z77Var, z77 z77Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i) {
        return e(null, null, mfcVar, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, replyMarkup, hashMap, z, i, 0, 0, null, null, false, false);
    }

    public static fba c(s8d s8dVar, long j, z77 z77Var, z77 z77Var2, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2) {
        return e(null, null, null, null, null, s8dVar, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, replyMarkup, hashMap, z, i, i2, 0, null, null, false, false);
    }

    public static fba d(String str, long j, z77 z77Var, z77 z77Var2, tcd tcdVar, boolean z, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, v77 v77Var, boolean z3) {
        return e(str, null, null, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, tcdVar, z, null, arrayList, replyMarkup, hashMap, z2, i, i2, 0, null, v77Var, z3, false);
    }

    public static fba e(String str, String str2, mfc mfcVar, TLRPC.TL_photo tL_photo, bmf bmfVar, s8d s8dVar, TLRPC.TL_document tL_document, kyb kybVar, hgc hgcVar, TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, long j, String str3, z77 z77Var, z77 z77Var2, tcd tcdVar, boolean z, z77 z77Var3, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z2, int i, int i2, int i3, Object obj, v77 v77Var, boolean z3, boolean z4) {
        fba fbaVar = new fba();
        fbaVar.a = str;
        fbaVar.b = str2;
        fbaVar.c = mfcVar;
        fbaVar.d = tL_photo;
        fbaVar.e = bmfVar;
        fbaVar.f = s8dVar;
        fbaVar.g = tL_document;
        fbaVar.h = kybVar;
        fbaVar.i = hgcVar;
        fbaVar.m = tL_messageMediaInvoice;
        fbaVar.p = j;
        fbaVar.q = str3;
        fbaVar.r = z77Var;
        fbaVar.s = z77Var2;
        fbaVar.t = tcdVar;
        fbaVar.u = z;
        fbaVar.v = z77Var3;
        fbaVar.w = arrayList;
        fbaVar.x = replyMarkup;
        fbaVar.y = hashMap;
        fbaVar.z = z2;
        fbaVar.A = i;
        fbaVar.B = i2;
        fbaVar.C = i3;
        fbaVar.D = obj;
        fbaVar.E = v77Var;
        fbaVar.F = z3;
        fbaVar.G = z4;
        return fbaVar;
    }

    public static fba f(TLRPC.TL_document tL_document, bmf bmfVar, String str, long j, z77 z77Var, z77 z77Var2, String str2, ArrayList arrayList, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, boolean z2) {
        return e(null, str2, null, null, bmfVar, null, tL_document, null, null, null, j, str, z77Var, z77Var2, null, true, null, arrayList, null, hashMap, z, i, i2, i3, obj, null, false, z2);
    }

    public static fba g(TLRPC.TL_document tL_document, bmf bmfVar, String str, long j, z77 z77Var, z77 z77Var2, String str2, ArrayList arrayList, TLRPC.ReplyMarkup replyMarkup, HashMap hashMap, boolean z, int i, int i2, int i3, Object obj, v77 v77Var, boolean z2) {
        return e(null, str2, null, null, bmfVar, null, tL_document, null, null, null, j, str, z77Var, z77Var2, null, true, null, arrayList, replyMarkup, hashMap, z, i, i2, i3, obj, v77Var, z2, false);
    }
}
