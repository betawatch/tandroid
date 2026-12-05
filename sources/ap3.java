// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ap3 implements fp3, dqa, k39, s9, wn5, fd1, sn5, dh9, ux7, fj4, l38, q22, xe9, v3d {
    public static ap3 b;
    public static ap3 c;
    public Object a;

    public ap3(byte b2) {
        switch (b2) {
            case 2:
                this.a = new HashMap();
                break;
            case 7:
                this.a = new SparseArray();
                break;
            case 12:
                this.a = new l48(10);
                break;
            case 15:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 20:
                this.a = new Bundle();
                break;
            case 29:
                this.a = new Paint(2);
                break;
            default:
                this.a = new lm6();
                break;
        }
    }

    public static void R(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    public static jc6 u(Looper looper, Object obj, String str) {
        n4f.i(obj, "Listener must not be null");
        n4f.i(looper, "Looper must not be null");
        return new jc6(looper, obj, str);
    }

    public static ap3 z(boolean z) {
        if (z) {
            ap3 ap3Var = c;
            if (ap3Var != null) {
                return ap3Var;
            }
            Point point = pl.q;
            ap3 ap3Var2 = new ap3("pip_round_", point.x, point.y);
            c = ap3Var2;
            return ap3Var2;
        }
        ap3 ap3Var3 = b;
        if (ap3Var3 != null) {
            return ap3Var3;
        }
        Point point2 = pl.q;
        ap3 ap3Var4 = new ap3("pip_floating_", point2.x, point2.y);
        b = ap3Var4;
        return ap3Var4;
    }

    @Override // dh9
    public final boolean A() {
        return true;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        eb7 eb7Var = (eb7) this.a;
        nu5 I0 = pl.I0(tadVar, false);
        eb7Var.d = I0;
        eb7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        eb7Var.F.requestLayout();
        return tad.b;
    }

    @Override // fd1
    public final long B() {
        return ((ri8) this.a).getCaptionsVideoPosition();
    }

    public final ws6 C(nw4 nw4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        gx4 gx4Var = (gx4) sparseArray.get(nw4Var.a);
        if (gx4Var == null) {
            int i = nw4Var.b;
            int i2 = nw4Var.a;
            long j = nw4Var.d;
            String str = nw4Var.e;
            gx4Var = new gx4(nw4Var, new ws6(i, i2, nw4Var.f, nw4Var.g, nw4Var.h, nw4Var.i, j, nw4Var.j, str, nw4Var.c));
            sparseArray.put(i2, gx4Var);
        }
        return gx4Var.b;
    }

    @Override // v3d
    public final void D(Canvas canvas, j3d j3dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(j3dVar.a);
        canvas.save();
        canvas.concat(j3dVar.c);
        canvas.drawBitmap(j3dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    public final SparseIntArray E(long j) {
        return (SparseIntArray) ((lm6) this.a).f(j);
    }

    @Override // fd1
    public final FrameLayout F() {
        return (ri8) this.a;
    }

    @Override // fd1
    public final long G() {
        return ((ri8) this.a).getCaptionsTrimEnd();
    }

    @Override // fd1
    public final long H() {
        return ((ri8) this.a).getCaptionsTrimStart();
    }

    public final nw4 I(ws6 ws6Var) {
        gx4 gx4Var = (gx4) ((SparseArray) this.a).get(ws6Var.C);
        if (gx4Var == null || gx4Var.b != ws6Var) {
            return null;
        }
        return gx4Var.a;
    }

    public final void J(h07 h07Var, mz6 mz6Var, ArrayList arrayList) {
        t35 t35Var = (t35) this.a;
        if (h07Var != t35Var.y || mz6Var == null) {
            if (h07Var == t35Var.e) {
                if (mz6Var != null) {
                    t35Var.n(t35Var.d, mz6Var);
                }
                t35Var.d.n(arrayList);
                return;
            }
            return;
        }
        q07 q07Var = t35Var.x.a;
        String d = mz6Var.d();
        r07 r07Var = new r07(q07Var, d, t35Var.b(q07Var, d), false);
        r07Var.i(mz6Var);
        if (t35Var.d != r07Var) {
            t35Var.h(t35Var, r07Var, t35Var.y, 3, t35Var.x, arrayList);
            t35Var.x = null;
            t35Var.y = null;
        }
    }

    @Override // dh9
    public final void K() {
        qi8 qi8Var = (qi8) this.a;
        qi8Var.b.a.k();
        qi8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = qi8Var.L;
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.g2(true, true);
    }

    @Override // fd1
    public final void M(ld1 ld1Var) {
        ((ri8) this.a).c0(ld1Var);
    }

    @Override // l38
    public final void N(float f) {
        fib fibVar = (fib) this.a;
        id8.e(fibVar.z1).k(String.valueOf(u11.a.indexOf(fibVar.I0.getCurrentBrush())), f);
        rnb rnbVar = fibVar.u1;
        rnbVar.c = f;
        fibVar.F0(rnbVar, null, false);
    }

    @Override // fd1
    public final void O(long j) {
        t84 t84Var;
        PhotoViewer photoViewer = ((ri8) this.a).n2;
        bnc bncVar = photoViewer.G2;
        if (bncVar == null || (t84Var = bncVar.d) == null || !t84Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // fd1
    public final void P(j64 j64Var) {
        ((ri8) this.a).u0(j64Var);
    }

    @Override // dh9
    public final void Q() {
        ((qi8) this.a).x.setViewHidden(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.e() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        qnd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new yp5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lk7 S(bd3 bd3Var, wp5 wp5Var, int i) {
        int i2;
        long j = bd3Var.c;
        l48 l48Var = (l48) this.a;
        int i3 = 0;
        lk7 lk7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = l48Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    bd3Var.d(l48Var.a, i6 - i7, i7, false);
                    l48Var.N(i5);
                    l48Var.M(i6);
                    if (l48Var.a() < 3) {
                        ea5.j("position=", l48Var.b, ", limit=", l48Var.c);
                        return null;
                    }
                    int D = l48Var.D();
                    l48Var.b -= 3;
                    if (D != 4801587) {
                        if (xnd.a(l48Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        l48Var.O(3);
                        int A = l48Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        l48Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        bd3Var.f = 0;
        bd3Var.a(i3, false);
        return lk7Var;
    }

    public final void T(String str, Bitmap bitmap) {
        Integer num = (Integer) yx6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void U(long j, String str) {
        Integer num = (Integer) yx6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a long"));
        }
    }

    public final void V(String str, n99 n99Var) {
        Rating rating;
        float f = n99Var.b;
        Integer num = (Integer) yx6.c.get(str);
        if (num != null && num.intValue() != 3) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = n99Var.c;
        if (rating2 == null) {
            boolean b2 = n99Var.b();
            int i = n99Var.a;
            if (b2) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        n99Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        n99Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, n99Var.a());
                        n99Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !n99Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        n99Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            n99Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void W(String str, String str2) {
        Integer num = (Integer) yx6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void X(CharSequence charSequence, String str) {
        Integer num = (Integer) yx6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public final void Y() {
        e59 e59Var = (e59) this.a;
        e59Var.getClass();
        try {
            gtd gtdVar = (gtd) e59Var.b;
            Parcel R = gtdVar.R();
            int i = rtd.a;
            R.writeInt(0);
            gtdVar.V(R, 2);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void Z() {
        e59 e59Var = (e59) this.a;
        e59Var.getClass();
        try {
            gtd gtdVar = (gtd) e59Var.b;
            Parcel R = gtdVar.R();
            int i = rtd.a;
            R.writeInt(0);
            gtdVar.V(R, 3);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void a0() {
        e59 e59Var = (e59) this.a;
        e59Var.getClass();
        try {
            gtd gtdVar = (gtd) e59Var.b;
            Parcel R = gtdVar.R();
            int i = rtd.a;
            R.writeInt(0);
            gtdVar.V(R, 1);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    @Override // fj4
    public final boolean b() {
        return !((lr7) this.a).N;
    }

    @Override // q22
    public final void b0() {
        pl.v1(((k78) this.a).fragmentView.findFocus());
    }

    @Override // xe9
    public final void c(boolean z) {
        zo5 zo5Var;
        sf8 sf8Var = (sf8) this.a;
        sf8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            zo5Var = ((e) sf8Var).parentLayout;
            zo5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        sf8Var.L.h1(true);
    }

    public final void c0(nx4 nx4Var, fx4 fx4Var) {
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            gx4 gx4Var = (gx4) ((SparseArray) this.a).valueAt(size);
            nw4 nw4Var = gx4Var.a;
            nw4 c2 = nx4Var.c(nw4Var.a, nw4Var.c);
            if (c2 == null) {
                c2 = nx4Var.c(gx4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!fx4Var.c(gx4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c2 != gx4Var.a) {
                ws6 ws6Var = gx4Var.b;
                boolean z = (TextUtils.equals(ws6Var.I, c2.e) && ws6Var.H == c2.j && ws6Var.D == c2.d) ? false : true;
                ws6Var.B = c2.b;
                ws6Var.D = c2.d;
                ws6Var.I = c2.e;
                ws6Var.J = c2.f;
                ws6Var.E = c2.g;
                ws6Var.F = c2.h;
                ws6Var.G = c2.i;
                ws6Var.H = c2.j;
                if (z) {
                    synchronized (ws6Var) {
                        ws6Var.V = false;
                        ws6Var.W = false;
                        ws6Var.m = 0L;
                        ws6Var.P = 0L;
                        ws6Var.b = c2.c;
                    }
                }
                gx4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    public final void d(StringBuilder sb, Iterator it) {
        re3 re3Var = (re3) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(re3.h(entry.getKey()));
            sb.append("=");
            sb.append(re3.h(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) re3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(re3.h(entry2.getKey()));
                sb.append("=");
                sb.append(re3.h(entry2.getValue()));
            }
        }
    }

    public final void d0(sm5 sm5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((x6d) this.a).c) {
        }
        throw new zz7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), sm5Var);
    }

    @Override // fj4
    public final void e() {
        ((lr7) this.a).v();
    }

    @Override // fj4
    public final boolean f(ij4 ij4Var) {
        return false;
    }

    @Override // dh9
    public final void g() {
        qi8 qi8Var = (qi8) this.a;
        qi8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new pd6(qi8Var, (byte) 2)).setInterpolator(j63.h);
    }

    @Override // l38
    public final float get() {
        fib fibVar = (fib) this.a;
        u11 currentBrush = fibVar.I0.getCurrentBrush();
        int i = fibVar.z1;
        return currentBrush == null ? id8.e(i).i : id8.e(i).f(String.valueOf(u11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // xe9
    public final boolean h(int i) {
        return ((sf8) this.a).M.d(i) == 0;
    }

    @Override // xe9
    public final void h0(View view, boolean z) {
        if (z == ((sf8) this.a).Y && (view instanceof le8)) {
            le8 le8Var = (le8) view;
            le8Var.y.d(le8Var);
        }
    }

    @Override // fj4
    public final boolean i() {
        return false;
    }

    @Override // s9
    public final void k(Object obj) {
        Map map = (Map) obj;
        lt4 lt4Var = (lt4) this.a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        ht4 ht4Var = (ht4) lt4Var.F.pollFirst();
        if (ht4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = ht4Var.a;
            if (lt4Var.c.q(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // fj4
    public final int m(int i) {
        return 0;
    }

    @Override // fd1
    public final void n(boolean z) {
        ri8 ri8Var = (ri8) this.a;
        PhotoViewer photoViewer = ri8Var.n2;
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            if (z) {
                if (bncVar.c0()) {
                    ri8Var.m2 = true;
                    photoViewer.n();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (ri8Var.m2) {
                ri8Var.m2 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    @Override // q22
    public final void o(p1 p1Var) {
        p1Var.run();
    }

    @Override // sn5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((uh6) this.a).m(location);
    }

    @Override // fd1
    public final FrameLayout p() {
        return ((ri8) this.a).n2.f0;
    }

    @Override // fd1
    public final hvb q() {
        return ((ri8) this.a).K1;
    }

    @Override // fj4
    public final void r(gj4 gj4Var, boolean z) {
        is1 is1Var = ((lr7) this.a).x;
        if (is1Var != null) {
            is1Var.D(gj4Var.a);
        }
    }

    @Override // xe9
    public final boolean r0(int i) {
        sf8 sf8Var = (sf8) this.a;
        ms6 ms6Var = sf8Var.K;
        return sf8Var.b.containsKey(ms6Var != null ? Integer.valueOf(((ws6) ms6Var.e.get(i)).C) : ((at6) sf8Var.f.get(i)).B);
    }

    @Override // fd1
    public final ld1 s() {
        return ((ri8) this.a).e0();
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        k78 k78Var = (k78) this.a;
        if (k78Var.getParentActivity() == null || (w22Var = k78Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                w22Var.Y(i);
                k78Var.I1(i);
                return;
            }
            w22Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = k78Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = k78Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            ws6 ws6Var = (ws6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            jea jeaVar = new jea();
            String str = ws6Var.h;
            if (str != null) {
                jeaVar.c = str;
            } else {
                jeaVar.c = ws6Var.I;
            }
            arrayList.add(jeaVar);
            ws6Var.e();
        }
        k78Var.J1(arrayList);
    }

    @Override // fd1
    public final ld1 w() {
        x26 x26Var = ((ri8) this.a).T0;
        for (int i = 0; i < x26Var.getChildCount(); i++) {
            if (x26Var.getChildAt(i) instanceof ld1) {
                return (ld1) x26Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup y(Activity activity, int i) {
        boolean z;
        String str;
        xd8 xd8Var;
        ol olVar;
        int i2;
        String str2;
        zd8 zd8Var = (zd8) this.a;
        ArrayList arrayList = zd8Var.B1;
        ArrayList arrayList2 = zd8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            xd8 xd8Var2 = new xd8(activity);
            TextView textView = new TextView(activity);
            xd8Var2.a = textView;
            int i3 = lvb.G6;
            int i4 = zd8.E1;
            hvb hvbVar = zd8Var.H0;
            boolean z3 = zd8Var.z1;
            jwb.X(textView, i3, hvbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((ag6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = ag6.a0;
            xd8Var2.addView(textView, j0f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            xd8Var2.b = textView2;
            jwb.X(textView2, lvb.z6, zd8Var.H0);
            xq8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(ag6.a0 ? 5 : 3);
            boolean z5 = ag6.a0;
            xd8Var2.addView(textView2, j0f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            xd8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            jwb.s(imageView, lvb.m6, zd8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = ag6.a0;
            xd8Var2.addView(imageView, j0f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            xd8Var = xd8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                xd8Var2.d = r8;
                int i5 = lvb.M6;
                int i6 = lvb.N6;
                int i7 = lvb.d6;
                r8.d(i5, i6, i7, i7);
                xd8Var2.addView(r8, j0f.d(37, 40.0f, (ag6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                xd8Var = xd8Var2;
            }
        } else {
            ?? yd8Var = new yd8(activity);
            yd8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = zd8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((ol) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = ag6.d0(zd8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.s(pl.M(30.0f));
            pc0Var.q(tL_userContact_old2);
            bf0 bf0Var = new bf0(activity);
            bf0Var.setRoundRadius(pl.M(40.0f));
            bf0Var.g(tL_userContact_old2, pc0Var);
            yd8Var.addView(bf0Var, j0f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            xq8.v(textView3, 1, 17.0f);
            jwb.X(textView3, lvb.j5, zd8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(ix2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            yd8Var.addView(textView3, j0f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            xd8Var = yd8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                jwb.X(textView4, lvb.r5, zd8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                yd8Var.addView(textView4, j0f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                xd8Var = yd8Var;
            }
        }
        if (z2) {
            xd8 xd8Var3 = xd8Var;
            int i8 = zd8Var.v1;
            char c2 = 2;
            if (i < i8 || i >= zd8Var.w1) {
                olVar = (ol) arrayList.get(i - zd8Var.x1);
                int i9 = olVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(olVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                olVar = (ol) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != zd8Var.u1 - 1;
            xd8Var3.a.setText(olVar.c(true));
            TextView textView5 = xd8Var3.b;
            int i10 = olVar.c;
            if (i10 == 4) {
                str2 = ag6.M0(2131751744, null);
            } else if (i10 == 3) {
                str2 = ag6.M0(2131751738, null);
            } else if (i10 == 5) {
                str2 = ag6.M0(2131751760, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(olVar.a(true)) ? ag6.M0(2131751749, null) : ag6.M0(2131751748, null);
            } else {
                int indexOf = olVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = olVar.b.substring(0, indexOf);
                    if (olVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 1:
                                substring = ag6.M0(2131746965, null);
                                break;
                            case 2:
                                substring = ag6.M0(2131746967, null);
                                break;
                            case 3:
                                substring = ag6.M0(2131746966, null);
                                break;
                            case 4:
                                substring = ag6.M0(2131746955, null);
                                break;
                            case 5:
                                substring = ag6.M0(2131746956, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = xd8Var3.d;
            if (r2 != null) {
                r2.c(olVar.d, false);
            }
            xd8Var3.c.setImageResource(i2);
            xd8Var3.e = z7;
            xd8Var3.setWillNotDraw(!z7);
        }
        return xd8Var;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void L() {
    }

    @Override // fj4
    public final void a(float f) {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // fj4
    public final void j(int i) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // dh9
    public final void t() {
    }

    @Override // dh9
    public final void v() {
    }

    @Override // l39
    public final Object get() {
        ml4 ml4Var = (ml4) ((ru5) this.a).a;
        ml4Var.getClass();
        pga pgaVar = pga.a;
        return pga.a(ml4Var);
    }

    @Override // fj4
    public final void l(int i, int i2) {
    }

    public /* synthetic */ ap3(Object obj) {
        this.a = obj;
    }

    public ap3(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(a10.h(i, i2, str, "_"), 0);
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
