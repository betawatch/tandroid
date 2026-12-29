// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps8 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ps8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        l4a l4aVar = (l4a) this.b;
        l4aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        l4aVar.e = paint;
        Bitmap bitmap = l4aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        l4aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        l4aVar.f = new Matrix();
        z65 z65Var = l4aVar.h;
        z65Var.b((Bitmap) obj2);
        vm0.d(z65Var, l4aVar.s);
        ViewGroup viewGroup = l4aVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        yba ybaVar = (yba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        xba xbaVar = ybaVar.a2;
        xba xbaVar2 = ybaVar.Z1;
        k2d k2dVar = ybaVar.S1;
        xba xbaVar3 = ybaVar.Y1;
        if (xbaVar3 != null) {
            ArrayList arrayList2 = xbaVar3.d;
            if (xbaVar2 != null) {
                ArrayList arrayList3 = xbaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(t9f.h(ybaVar.a).e()));
                arrayList.add(v6f.G(3, nm.M(64.0f)));
                int i = 29;
                if (xbaVar != null && !TextUtils.isEmpty(xbaVar.c.q)) {
                    ArrayList arrayList4 = xbaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(gj3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(gj3.d(tLObject)));
                            v6f x = v6f.x(tLObject);
                            x.N(gj3.d(tLObject) == gj3.d(ybaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (xbaVar.f) {
                        arrayList.add(v6f.p(29));
                        arrayList.add(v6f.p(29));
                        arrayList.add(v6f.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(v6f.k(ybaVar.X1));
                        return;
                    }
                    return;
                }
                if (k2dVar != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (gj3.d((TLObject) obj4) == gj3.d(k2dVar)) {
                            if (!hashSet.contains(Long.valueOf(gj3.d(k2dVar)))) {
                                arrayList.add(v6f.s(fj6.M0(qe2.V(ybaVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(gj3.d(k2dVar)));
                                v6f x2 = v6f.x(k2dVar);
                                x2.N(gj3.d(k2dVar) == gj3.d(ybaVar.U1));
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList2.get(i4);
                    i4++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i5 = i;
                    if (!hashSet.contains(Long.valueOf(gj3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(v6f.s(fj6.M0(qe2.V(ybaVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(gj3.d(tLObject2)));
                        v6f x3 = v6f.x(tLObject2);
                        x3.N(gj3.d(tLObject2) == gj3.d(ybaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (xbaVar3.f) {
                    arrayList.add(v6f.p(i6));
                    arrayList.add(v6f.p(i6));
                    arrayList.add(v6f.p(i6));
                }
                if (k2dVar == null || hashSet.contains(Long.valueOf(gj3.d(k2dVar)))) {
                    z2 = true;
                } else {
                    arrayList.add(v6f.s(fj6.M0(qe2.V(ybaVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(gj3.d(k2dVar)));
                    v6f x4 = v6f.x(k2dVar);
                    x4.N(gj3.d(k2dVar) == gj3.d(ybaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(gj3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(v6f.s(fj6.M0(qe2.V(ybaVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(gj3.d(tLObject3)));
                        v6f x5 = v6f.x(tLObject3);
                        x5.N(gj3.d(tLObject3) == gj3.d(ybaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !xbaVar2.f) {
                    return;
                }
                arrayList.add(v6f.p(i6));
                arrayList.add(v6f.p(i6));
                arrayList.add(v6f.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        xba xbaVar = (xba) this.b;
        ArrayList arrayList = xbaVar.e;
        f9d f9dVar = (f9d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = xbaVar.a;
        ArrayList arrayList2 = xbaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (xbaVar.r) {
                arrayList2.clear();
                xbaVar.r = false;
            }
            xbaVar.h = true;
            xbaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        mk7.w1(i).o4(f9dVar.users, false);
        mk7.w1(i).h4(f9dVar.chats, false);
        if (xbaVar.r) {
            arrayList2.clear();
            xbaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = f9dVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = mk7.w1(i).f2(gj3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (f9dVar.participants.size() < 30) {
            xbaVar.h = true;
        }
        xbaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        dca dcaVar = (dca) this.b;
        ArrayList arrayList = (ArrayList) obj;
        y6b y6bVar = dcaVar.S1;
        if (y6bVar == null) {
            return;
        }
        ArrayList arrayList2 = y6bVar.l;
        arrayList.add(v6f.F(nm.M(16.0f)));
        if (y6bVar.i && arrayList2.isEmpty()) {
            v6f q = v6f.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            v6f q2 = v6f.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            v6f q3 = v6f.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            v6f q4 = v6f.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            v6f q5 = v6f.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            v6f q6 = v6f.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            v6f q7 = v6f.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            v6f q8 = v6f.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            v6f q9 = v6f.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i = 0;
            int i2 = 3;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                voc vocVar = (voc) obj3;
                if (!vocVar.collection_id.contains(Integer.valueOf(dcaVar.R1))) {
                    v6f j = p45.j(vocVar, true, false);
                    HashSet hashSet = dcaVar.T1;
                    int i4 = vocVar.msg_id;
                    j.N(hashSet.contains(Long.valueOf(i4 == 0 ? vocVar.saved_id : i4)));
                    j.v = 1;
                    arrayList.add(j);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (y6bVar.i || !y6bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    v6f q10 = v6f.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(v6f.F(nm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        gca gcaVar = (gca) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = gcaVar.V1;
        pfb pfbVar = gcaVar.T1;
        if (pfbVar == null) {
            return;
        }
        arrayList.add(v6f.F(nm.M(16.0f)));
        ArrayList arrayList2 = pfbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            dc7 dc7Var = (dc7) obj3;
            int i5 = vhb.c;
            v6f M = v6f.M(vhb.class);
            M.v = 1;
            M.A = 0;
            M.H = dc7Var;
            M.C = (dc7Var == null || (storyItem = dc7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(gcaVar.U1.containsKey(Integer.valueOf(dc7Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (pfbVar.k() || !pfbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                v6f q = v6f.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(v6f.F(nm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((ula) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        n0b n0bVar = (n0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = n0bVar.S1;
        if (linearLayout != null) {
            arrayList.add(v6f.k(linearLayout));
        }
        LinearLayout linearLayout2 = n0bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(v6f.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        a1b a1bVar = (a1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = a1bVar.X1;
        boolean z = a1bVar.o2;
        fg0 fg0Var = a1bVar.a2;
        ArrayList arrayList3 = a1bVar.V1;
        ArrayList arrayList4 = a1bVar.U1;
        fg0 fg0Var2 = a1bVar.Z1;
        fg0 fg0Var3 = a1bVar.Y1;
        ArrayList arrayList5 = a1bVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(v6f.F(nm.M(315.0f)));
        int i = 0;
        fg0Var3.a = 0;
        fg0Var3.e();
        fg0Var2.a = 0;
        fg0Var2.e();
        fg0Var.a = 0;
        fg0Var.e();
        int i2 = a1bVar.d2.s;
        if (i2 == 0) {
            arrayList.add(v6f.g(nm.X2(fj6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(x0b.i(i2, new w0b((jsc) fg0Var3.e(), (psc) fg0Var2.e(), (lsc) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(v6f.g(nm.X2(fj6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(x0b.i(i2, new w0b((jsc) fg0Var3.e(), (psc) fg0Var2.e(), (lsc) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(v6f.g(nm.X2(fj6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(x0b.i(i2, new w0b((jsc) obj5, (psc) fg0Var2.e(), (lsc) fg0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(v6f.g(nm.X2(fj6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(x0b.i(i2, new w0b((jsc) fg0Var3.e(), (psc) obj6, (lsc) fg0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((l9b) this.b).N0((ArrayList) obj, (f8f) obj2);
    }

    private final void k(Object obj, Object obj2) {
        w8b w8bVar = (w8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(v6f.k(w8bVar.R1));
        arrayList.add(v6f.v(fj6.M0(2131743629, null)));
        ArrayList r = h7b.v(w8bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(v6f.p(31));
            arrayList.add(v6f.p(31));
            arrayList.add(v6f.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                dtc dtcVar = (dtc) r.get(i3);
                if (w8bVar.W1 || !dtcVar.extended) {
                    int i4 = i2 + 1;
                    int i5 = x8b.b;
                    v6f M = v6f.M(x8b.class);
                    M.d = i3;
                    M.A = i2;
                    long j = dtcVar.stars;
                    M.C = j;
                    M.m = fj6.H(' ', "StarsCount", (int) j);
                    M.n = dtcVar.loadingStorePrice ? null : ck0.h().e(dtcVar.amount, dtcVar.currency);
                    M.H = dtcVar;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = w8bVar.W1;
            if (!z && i > 0) {
                String M0 = fj6.M0(z ? 2131747377 : 2131747368, null);
                boolean z2 = !w8bVar.W1;
                int i6 = t8b.b;
                v6f M2 = v6f.M(t8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(v6f.k(w8bVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        a9b a9bVar = (a9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = a9bVar.R1;
        ys0 ys0Var = a9bVar.S1;
        arrayList.add(v6f.m(ys0Var));
        boolean z = a9bVar.X1;
        if (z) {
            arrayList.add(v6f.v(fj6.M0(2131743629, null)));
        }
        ArrayList w = h7b.v(a9bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(v6f.p(31));
                arrayList.add(v6f.p(31));
                arrayList.add(v6f.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    mtc mtcVar = (mtc) w.get(i4);
                    if (mtcVar.stars >= j) {
                        if (mtcVar.extended && !a9bVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(x8b.i(i4, i3, mtcVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(v6f.k(ys0Var));
                    arrayList.add(v6f.v(fj6.M0(2131743629, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        mtc mtcVar2 = (mtc) w.get(i6);
                        if (mtcVar2.stars >= j) {
                            arrayList.add(x8b.i(i6, i3, mtcVar2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(x8b.i(i7, i3, (mtc) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = a9bVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = fj6.M0(z3 ? 2131747377 : 2131747368, null);
                            boolean z4 = !a9bVar.Z1;
                            int i8 = t8b.b;
                            v6f M = v6f.M(t8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        a9bVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = a9bVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = fj6.M0(z5 ? 2131747377 : 2131747368, null);
                        boolean z6 = !a9bVar.Z1;
                        int i9 = t8b.b;
                        v6f M2 = v6f.M(t8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(x8b.i(i10, i3, (mtc) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(v6f.k(a9bVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        float f;
        int i;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        boolean z;
        int i3;
        uq9 uq9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                fbb fbbVar = ((qs8) this.b).S1;
                if (fbbVar != null) {
                    arrayList3.add(v6f.F(nm.M(12.0f)));
                    arrayList3.add(v6f.h(0, 0, fbbVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((zjd) obj);
                break;
            case 2:
                nt8 nt8Var = (nt8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = fj6.M0(2131754229, null);
                v6f v6fVar = new v6f(2);
                v6fVar.m = M0;
                v6fVar.k = R.raw.bubble;
                arrayList4.add(v6fVar);
                v6f i6 = v6f.i(1, fj6.M0(2131754230, null));
                i6.N(nt8Var.n);
                arrayList4.add(i6);
                arrayList4.add(v6f.D(2, null));
                if (nt8Var.n) {
                    arrayList4.add(v6f.v(fj6.M0(2131746408, null)));
                    int[] a = zwa.a(new int[]{0, 10, 50, 100, ex7.d3, ex7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) nt8Var.getMessagesController().r4.Z1.f());
                    s98 s98Var = new s98((byte) 13);
                    ywa ywaVar = new ywa();
                    ywaVar.c = a;
                    ywaVar.d = (byte) 20;
                    ywaVar.e = s98Var;
                    nt8Var.b.d((int) Utilities.k(nt8Var.r, 10000L, 0L), ywaVar, new mc7(nt8Var, (byte) 18));
                    arrayList4.add(v6f.j(3, nt8Var.b));
                    arrayList4.add(v6f.D(4, nt8Var.r > 0 ? nt8Var.i0() : null));
                    bxb O0 = nt8Var.getMessagesController().O0(Long.valueOf(nt8Var.a));
                    if (O0 != null && !TextUtils.isEmpty(qe2.K(O0, false))) {
                        nt8Var.c.setLink(nt8Var.getMessagesController().S2 + "/" + qe2.K(O0, false) + "?direct");
                        arrayList4.add(v6f.v(fj6.M0(2131752318, null)));
                        arrayList4.add(v6f.j(5, nt8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                rt8 rt8Var = (rt8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = rt8Var.e;
                ArrayList arrayList7 = rt8Var.n;
                if (rt8Var.d == null) {
                    arrayList5.add(v6f.q(-1, 7));
                    arrayList5.add(v6f.q(-2, 7));
                    arrayList5.add(v6f.q(-3, 7));
                    rt8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(rt8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(v6f.s(fj6.M0(2131745251, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            v6f v6fVar2 = new v6f(33);
                            v6fVar2.H = (dc7) obj3;
                            arrayList5.add(v6fVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(v6f.s(fj6.M0(2131745252, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            v6f v6fVar3 = new v6f(33);
                            v6fVar3.H = (dc7) obj4;
                            arrayList5.add(v6fVar3);
                        }
                    }
                    if (rt8Var.w || ((rt8Var.Q && !rt8Var.R) || (!isEmpty && !arrayList7.isEmpty() && !rt8Var.s))) {
                        arrayList5.add(v6f.q(rt8Var.P * 3, 7));
                        arrayList5.add(v6f.q((rt8Var.P * 3) + 1, 7));
                        arrayList5.add(v6f.q((rt8Var.P * 3) + 2, 7));
                    }
                    rt8Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                i6d i6dVar = (i6d) obj;
                if (i6dVar != null) {
                    privacySettingsActivity.e = i6dVar.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                z65 z65Var = profileActivity.f7;
                z65Var.b((Bitmap) obj2);
                vm0.d(z65Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                i49 i49Var = (i49) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                ule uleVar = i49Var.c;
                eqa eqaVar = i49Var.a;
                y6b y6bVar = i49Var.e;
                if (y6bVar != null) {
                    if ((!y6bVar.e || y6bVar.g != 783) && y6bVar.l.size() <= 0) {
                        y6b y6bVar2 = i49Var.e;
                        if (y6bVar2.j && !y6bVar2.i) {
                        }
                    }
                    y6b y6bVar3 = i49Var.e;
                    int max = Math.max(1, (y6bVar3 == null || (i = y6bVar3.n) == 0) ? 3 : Math.min(3, i));
                    y6b y6bVar4 = i49Var.e;
                    if (y6bVar4 != null) {
                        ArrayList arrayList9 = y6bVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            voc vocVar = (voc) obj5;
                            v6f j = p45.j(vocVar, false, i49Var.d);
                            j.h = i49Var.h && (i49Var.e != eqaVar.d || vocVar.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        y6b y6bVar5 = i49Var.e;
                        if (y6bVar5.i || !y6bVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    v6f q = v6f.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (eqaVar.d == i49Var.e) {
                        arrayList8.add(v6f.F(nm.M(20.0f)));
                        if (eqaVar.c == t9f.h(i49Var.b).e()) {
                            int i12 = yle.t6;
                            int u0 = yle.u0(i12, uleVar);
                            String M02 = fj6.M0(2131746202, null);
                            int M = nm.M(24.0f);
                            int i13 = j49.b;
                            v6f M2 = v6f.M(j49.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = uleVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(v6f.F(nm.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(v6f.F(nm.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, v6f.F(nm.M(i49Var.M ? 42.0f : f)));
                    }
                    if (i49Var.f.getSpanCount() != max) {
                        nm.h3(new u39(i49Var, max, (byte) 1));
                    }
                    eqaVar.s();
                    eqaVar.post(new o39(eqaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                b69 b69Var = (b69) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!b69Var.W && !b69Var.V) {
                    b69Var.K = bitmap;
                    b69Var.n.invalidate();
                    b69Var.d();
                    b69Var.I.b(bitmap2);
                    b69Var.h.post(new x59(b69Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                y89 y89Var = (y89) this.b;
                jrc jrcVar = (jrc) obj;
                ArrayList arrayList10 = y89Var.e;
                y89Var.c = false;
                if (jrcVar instanceof krc) {
                    krc krcVar = (krc) jrcVar;
                    y89Var.b = krcVar;
                    try {
                        SerializedData serializedData = new SerializedData(krcVar.getObjectSize());
                        y89Var.b.serializeToStream(serializedData);
                        mk7.w1(y89Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                y89Var.d = jrcVar != null;
                ArrayList arrayList11 = new ArrayList(arrayList10);
                arrayList10.clear();
                int size4 = arrayList11.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj6 = arrayList11.get(i14);
                    i14++;
                    ((Runnable) obj6).run();
                }
                break;
            case 9:
                ll9 ll9Var = (ll9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                l8f l8fVar = ll9Var.f;
                ml9 ml9Var = ll9Var.w;
                ArrayList arrayList13 = ml9Var.q1;
                fq0 fq0Var = ll9Var.h;
                if (fq0Var.getMeasuredHeight() <= 0) {
                    fq0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_31));
                }
                v6f F = v6f.F(fq0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((fq0Var.getMeasuredHeight() / nm.p) + 0.0f);
                l9d l9dVar = ll9Var.b;
                if (l9dVar != null || ll9Var.c != null || ll9Var.d != null) {
                    if (l9dVar != null || ll9Var.c != null) {
                        Context context = ll9Var.getContext();
                        int i15 = yle.F6;
                        int i16 = ml9.u1;
                        bm5 bm5Var = new bm5(context, i15, 21, 0, 0, false, false, ml9Var.K0);
                        l9d l9dVar2 = ll9Var.b;
                        if (l9dVar2 != null) {
                            bm5Var.setText(l9dVar2.title);
                        } else {
                            ioc iocVar = ll9Var.c;
                            if (iocVar != null) {
                                bm5Var.setText(iocVar.title);
                            }
                        }
                        ane.h(yle.b5, ml9Var.K0, bm5Var);
                        v6f k = v6f.k(bm5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (ll9Var.b != null) {
                        for (int i17 = 0; i17 < ll9Var.b.options.size(); i17++) {
                            v6f v6fVar4 = new v6f(30);
                            v6fVar4.m = ll9Var.b.options.get(i17).text;
                            v6fVar4.k = R.drawable.msg_arrowright;
                            v6fVar4.d = i17;
                            arrayList12.add(v6fVar4);
                            measuredHeight += 50;
                        }
                    } else if (ll9Var.c != null) {
                        for (int i18 = 0; i18 < ll9Var.c.options.size(); i18++) {
                            v6f v6fVar5 = new v6f(30);
                            v6fVar5.m = ll9Var.c.options.get(i18).text;
                            v6fVar5.k = R.drawable.msg_arrowright;
                            v6fVar5.d = i18;
                            arrayList12.add(v6fVar5);
                            measuredHeight += 50;
                        }
                    } else if (ll9Var.d != null) {
                        if (ll9Var.n == null) {
                            Context context2 = ll9Var.getContext();
                            int i19 = ml9.u1;
                            zf1 zf1Var = new zf1(ll9Var, context2, ml9Var.K0);
                            ll9Var.n = zf1Var;
                            zf1Var.setShowLimitWhenNear(100);
                        }
                        ll9Var.n.d.setHint(fj6.M0(ll9Var.d.optional ? 2131745765 : 2131745771, null));
                        v6f k2 = v6f.k(ll9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = ml9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(v6f.E(fj6.M0(arrayList13.size() > 1 ? 2131745767 : 2131745770, null)));
                        } else if (gj3.D(j2)) {
                            arrayList12.add(v6f.E(fj6.M0(2131745766, null)));
                        } else if (qe2.V(mk7.w1(ml9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(v6f.E(fj6.M0(2131745769, null)));
                        } else {
                            arrayList12.add(v6f.E(fj6.M0(2131745768, null)));
                        }
                        if (ll9Var.r == null) {
                            w61 w61Var = new w61(ml9Var.K0, ll9Var.getContext(), true);
                            ll9Var.s = w61Var;
                            w61Var.i(fj6.M0(2131745764, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ll9Var.getContext());
                            ll9Var.r = frameLayout;
                            ane.h(yle.b5, ml9Var.K0, frameLayout);
                            ll9Var.r.addView(ll9Var.s, euh.d(-1, 48.0f, ex7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ll9Var.getContext());
                            ane.h(yle.X6, ml9Var.K0, view);
                            ll9Var.r.addView(view, euh.a(-1.0f, 1.0f / nm.p, 48));
                        }
                        ll9Var.s.setEnabled(ll9Var.d.optional || !TextUtils.isEmpty(ll9Var.n.getText()));
                        ll9Var.s.setOnClickListener(new xs8(ll9Var, (byte) 13));
                        v6f k3 = v6f.k(ll9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += ex7.w1;
                    }
                    ((v6f) h50.g(1, arrayList12)).j = true;
                    if (ml9Var.n1 && ll9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ll9Var.getContext());
                        Drawable mutate = ll9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        ane.x(frameLayout2, mutate, yle.V6, ml9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        ane.x(frameLayout2, colorDrawable, yle.U6, ml9Var.K0, PorterDuff.Mode.SRC_IN);
                        wo2 wo2Var = new wo2(colorDrawable, mutate, 0, 0);
                        wo2Var.x = true;
                        frameLayout2.setBackground(wo2Var);
                        od6 od6Var = new od6(ll9Var.getContext(), null);
                        od6Var.setTextSize(1, 14.0f);
                        od6Var.setText(nm.M2(fj6.M0(2131745762, null), ml9Var.K0, null));
                        ane.X(od6Var, yle.u6, ml9Var.K0);
                        od6Var.setGravity(17);
                        frameLayout2.addView(od6Var, euh.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        v6f k4 = v6f.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (l8fVar != null) {
                    int i20 = ml9.u1;
                    if (ml9Var.b.getMeasuredHeight() - nm.m < nm.M(measuredHeight)) {
                        l8fVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        l8fVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((hn9) this.b).k0((ArrayList) obj);
                break;
            case 11:
                gn9 gn9Var = (gn9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = gn9Var.e2;
                fn9 fn9Var = gn9Var.S1;
                if (fn9Var != null) {
                    xm9 xm9Var = fn9Var.d;
                    y6b y6bVar6 = fn9Var.c;
                    if (y6bVar6 != null) {
                        ArrayList arrayList15 = y6bVar6.l;
                        if (xm9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(gn9Var.a).getCurrentTime();
                            arrayList14.add(v6f.u(-1, fj6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            ka5 ka5Var = fn9Var.e;
                            if (ka5Var != null) {
                                ArrayList arrayList17 = ka5Var.a;
                                int size5 = arrayList17.size();
                                int i21 = 0;
                                while (i21 < size5) {
                                    Object obj7 = arrayList17.get(i21);
                                    i21++;
                                    TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj7;
                                    c[] cVarArr = c.U;
                                    if (nftitem != null) {
                                        TL_stars.StarGift starGift = nftitem.gift;
                                        i2 = i5;
                                        if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) nftitem.gift;
                                            arrayList = arrayList17;
                                            ArrayList arrayList18 = arrayList15;
                                            if (tL_starGiftUnique.gift_id != fn9Var.b || v38.p(tL_starGiftUnique) || fn9Var.e.e(nftitem.address)) {
                                                arrayList17 = arrayList;
                                                arrayList15 = arrayList18;
                                                i5 = i2;
                                            } else {
                                                int size6 = arrayList18.size();
                                                int i22 = 0;
                                                while (true) {
                                                    arrayList2 = arrayList18;
                                                    if (i22 < size6) {
                                                        Object obj8 = arrayList2.get(i22);
                                                        i22++;
                                                        TL_stars.StarGift starGift2 = ((voc) obj8).gift;
                                                        if (starGift2 == null || !TextUtils.equals(starGift2.slug, tL_starGiftUnique.slug)) {
                                                            arrayList18 = arrayList2;
                                                        }
                                                    } else {
                                                        arrayList16.add(tL_starGiftUnique);
                                                    }
                                                }
                                                arrayList15 = arrayList2;
                                                i5 = i2;
                                                arrayList17 = arrayList;
                                            }
                                        } else {
                                            arrayList = arrayList17;
                                        }
                                    } else {
                                        arrayList = arrayList17;
                                        i2 = i5;
                                    }
                                    arrayList2 = arrayList15;
                                    arrayList15 = arrayList2;
                                    i5 = i2;
                                    arrayList17 = arrayList;
                                }
                            }
                            int i23 = i5;
                            ArrayList arrayList19 = arrayList15;
                            int size7 = arrayList16.size();
                            int i24 = i23;
                            int i25 = 0;
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj9 = arrayList16.get(i26);
                                i26++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj9;
                                if (!hashSet.contains(Long.valueOf(tL_starGiftUnique2.id))) {
                                    arrayList14.add(p45.i(0, tL_starGiftUnique2, false, true, false, false, true));
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            int size8 = arrayList19.size();
                            int i27 = 0;
                            while (i27 < size8) {
                                Object obj10 = arrayList19.get(i27);
                                i27++;
                                voc vocVar2 = (voc) obj10;
                                if (!hashSet.contains(Long.valueOf(vocVar2.gift.id)) && !v38.p(vocVar2.gift)) {
                                    boolean z2 = vocVar2.can_craft_at <= currentTime ? i23 : 0;
                                    v6f i28 = p45.i(0, vocVar2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (y6bVar6.i || !y6bVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    v6f q2 = v6f.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(v6f.g(fj6.M0(2131749632, null)));
                            }
                            if (xm9Var.f > 0 || gn9Var.h2) {
                                gn9Var.h2 = true;
                                String M03 = fj6.M0(2131749635, null);
                                v6f v6fVar6 = new v6f(42);
                                v6fVar6.d = -2;
                                v6fVar6.p = M03;
                                arrayList14.add(v6fVar6);
                                HorizontalScrollView horizontalScrollView = gn9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(v6f.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = xm9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(p45.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (xm9Var.A || !xm9Var.B) {
                                    v6f q3 = v6f.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    v6f q4 = v6f.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    v6f q5 = v6f.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    v6f q6 = v6f.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    v6f q7 = v6f.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    v6f q8 = v6f.q(15, 35);
                                    q8.v = 1;
                                    arrayList14.add(q8);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(v6f.k(((nk5) this.b).S1));
                break;
            case 13:
                qo9 qo9Var = (qo9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(v6f.j(1, qo9Var.U1));
                arrayList21.add(v6f.j(3, qo9Var.X1));
                if (qo9Var.c2 != null) {
                    arrayList21.add(v6f.j(2, qo9Var.V1));
                    break;
                }
                break;
            case 14:
                fs9.T3((fs9[]) this.b, (ArrayList) obj, (f8f) obj2);
                break;
            case 15:
                fs9 fs9Var = (fs9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = fs9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((v6f) obj12).H;
                    if (obj13 instanceof nm0) {
                        arrayList24.add((nm0) obj13);
                    }
                }
                if (arrayList24.size() >= 2) {
                    ArrayList arrayList25 = new ArrayList();
                    int size11 = arrayList24.size();
                    int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i35 = 0;
                    int i36 = 0;
                    while (i36 < size11) {
                        Object obj14 = arrayList24.get(i36);
                        i36++;
                        nm0 nm0Var = (nm0) obj14;
                        int indexOf = arrayList23.indexOf(nm0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (fs9.C3(nm0Var) && !((TL_iv.pageBlockDetails) nm0Var.b).open) {
                                int V3 = fs9Var.V3(indexOf);
                                i37 = V3 >= arrayList23.size() ? arrayList23.size() : V3 + 1;
                            }
                            arrayList25.add(new ArrayList(arrayList23.subList(indexOf, i37)));
                            i34 = Math.min(i34, indexOf);
                            i4 = Math.max(i4, i37);
                            i35 += i37 - indexOf;
                        }
                    }
                    if (i35 == i4 - i34) {
                        ArrayList arrayList26 = new ArrayList(i35);
                        int size12 = arrayList25.size();
                        int i38 = 0;
                        while (i38 < size12) {
                            Object obj15 = arrayList25.get(i38);
                            i38++;
                            arrayList26.addAll((ArrayList) obj15);
                        }
                        for (int i39 = 0; i39 < arrayList26.size(); i39++) {
                            if (arrayList23.get(i34 + i39) != arrayList26.get(i39)) {
                                uq9 uq9Var2 = fs9Var.U3;
                                if (uq9Var2 != null) {
                                    uq9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (nm0) arrayList26.get(i40));
                                }
                                nm0 nm0Var2 = fs9Var.d4;
                                ArrayList arrayList27 = fs9.D4;
                                if (nm0Var2 != null) {
                                    ArrayList arrayList28 = nm0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(nm0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((nm0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((nm0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean C2 = fs9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                nm0 nm0Var3 = (nm0) arrayList23.get(i3);
                                                if (!nm0Var3.i && !fs9.C3(nm0Var3)) {
                                                    nm0 nm0Var4 = i3 > 0 ? (nm0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = nm0Var4 != null ? Math.max(0, nm0Var4.c) : 0;
                                                    if (fs9.J3(nm0Var3.b)) {
                                                        nm0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            nm0Var3.d = nm0Var4.d > 0 ? 1 : 0;
                                                            nm0Var3.e = false;
                                                            nm0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = nm0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            nm0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        nm0Var3.c = 0;
                                                        nm0Var3.d = 0;
                                                        nm0Var3.e = false;
                                                        nm0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            fs9Var.C4();
                                            fs9Var.e2();
                                            if (!z || C2) {
                                                fs9Var.j3.O(true);
                                                fs9Var.I4();
                                            } else {
                                                fs9Var.I4();
                                            }
                                            uq9Var = fs9Var.U3;
                                            if (uq9Var == null) {
                                                uq9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = fs9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                fs9Var.C4();
                                fs9Var.e2();
                                if (z) {
                                }
                                fs9Var.j3.O(true);
                                fs9Var.I4();
                                uq9Var = fs9Var.U3;
                                if (uq9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 16:
                b(obj, obj2);
                break;
            case 17:
                ((ArrayList) obj).add(v6f.k(((nk5) this.b).S1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                d(obj, obj2);
                break;
            case 20:
                e(obj, obj2);
                break;
            case 21:
                f(obj, obj2);
                break;
            case 22:
                oha ohaVar = (oha) this.b;
                y1d y1dVar = (y1d) obj;
                if (y1dVar != null) {
                    ohaVar.getMessagesController().d4(y1dVar, false);
                    break;
                }
                break;
            case 23:
                g(obj, obj2);
                break;
            case 24:
                h(obj, obj2);
                break;
            case 25:
                i(obj, obj2);
                break;
            case 26:
                j(obj, obj2);
                break;
            case 27:
                k(obj, obj2);
                break;
            case 28:
                l(obj, obj2);
                break;
            default:
                b9b b9bVar = (b9b) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(v6f.v(fj6.M0(2131743629, null)));
                ArrayList w = h7b.v(b9bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(v6f.p(31));
                    arrayList30.add(v6f.p(31));
                    arrayList30.add(v6f.p(31));
                    arrayList30.add(v6f.p(31));
                    arrayList30.add(v6f.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        mtc mtcVar = (mtc) w.get(i45);
                        if (!mtcVar.extended || b9bVar.T1) {
                            arrayList30.add(x8b.i(i45, i44, mtcVar));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = b9bVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = fj6.M0(z3 ? 2131747377 : 2131747368, null);
                        boolean z4 = !b9bVar.T1;
                        int i46 = t8b.b;
                        v6f M3 = v6f.M(t8b.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(v6f.k(b9bVar.R1));
                break;
        }
    }
}
