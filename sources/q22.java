// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public ot1 I;
    public li4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final sq1 f;
    public wi4 h;
    public final vi4 n;
    public qx1 r;
    public hh7 s;
    public long w;
    public boolean x;
    public String y;

    public q22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new sq1(this, (byte) 22);
        this.n = new vi4();
        this.a = pwa.c1;
    }

    public final void a(hh7 hh7Var, String str, String str2, String str3, boolean z) {
        hh7 hh7Var2 = hh7Var;
        long[] g = (hh7Var2 == null || hh7.E0(hh7Var2.k) != this.w) ? null : g(hh7Var);
        if (g == null) {
            return;
        }
        long j = hh7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        dv6 dv6Var = this.r.U6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < dv6Var.m(); i3++) {
            ch7 ch7Var = (ch7) dv6Var.n(i3);
            if (!ch7Var.d.isEmpty() && ((hh7) ch7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(ch7Var));
            }
        }
        TLRPC.Chat O0 = wp7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        k11 k11Var = this.r.Rb;
        pi4 pi4Var = new pi4(j3, j2, i2, str, str2, str4, k11Var != null ? k11Var.a(i2, j) : null, mi4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            pi4Var.k = this.w;
            pi4Var.l = hh7Var2.i1();
        }
        if (!z) {
            hh7Var2 = null;
        }
        this.s = hh7Var2;
        wi4 wi4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        wi4Var.a(pi4Var, equals, z2);
        mi4.c(this.r.getCurrentAccount(), pi4Var, str3);
        h(100L);
    }

    public final void b(final hh7 hh7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = nsg.b(str, str != null && f31.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            vi4 vi4Var = this.n;
            if (str == null || !str.equals(vi4Var.a) || uptimeMillis - vi4Var.b >= 1000) {
                vi4Var.a = str;
                vi4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = f31.C(Uri.parse(str)).toString();
                    si4 si4Var = mi4.h;
                    Runnable runnable = new Runnable(this) { // from class: o22
                        public final /* synthetic */ q22 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(hh7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(hh7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    si4Var.b = str;
                    si4Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(hh7Var, "open_link", b3, null, false);
                    return;
                }
                si4 si4Var2 = mi4.h;
                Runnable runnable2 = new Runnable(this) { // from class: o22
                    public final /* synthetic */ q22 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(hh7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(hh7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                si4Var2.b = str;
                si4Var2.c = runnable2;
            }
        }
    }

    public final void c(qx1 qx1Var, long j, ViewGroup viewGroup, ot1 ot1Var) {
        this.r = qx1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = ot1Var;
        this.h = new wi4(new av3((byte) 28), new gg3(mi4.i(qx1Var.getCurrentAccount()), (byte) 1));
        boolean V = xg2.V(qx1Var.e);
        this.x = V;
        String str = j == aee.h(qx1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? nee.v(qx1Var.j()) ? "bot" : "chat" : V ? "channel" : qx1Var.z4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new li4(qx1Var.getCurrentAccount(), this.y);
    }

    public final int d(ch7 ch7Var) {
        ArrayList arrayList = ch7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((hh7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [vf2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long i1;
        ch7 ch7Var;
        vf2 vf2Var;
        ch7 ch7Var2;
        int i3;
        ch7 ch7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        vf2 vf2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        qx1 qx1Var = this.r;
        long[] jArr = null;
        if (qx1Var.Rb != null) {
            int currentAccount = qx1Var.getCurrentAccount();
            qx1 qx1Var2 = this.r;
            k11 k11Var = qx1Var2.Rb;
            if (mi4.a.a.get(Integer.valueOf(currentAccount)) != qx1Var2 || mi4.c > k11Var.b) {
                this.r.Rb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.I.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.I.getChildAt(i8);
            ?? r9 = childAt instanceof vf2 ? (vf2) childAt : jArr;
            hh7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || hh7.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (tne.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        i1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        i1 = messageObject.i1();
                    }
                    p22 p22Var = (p22) longSparseArray2.get(i1);
                    if (p22Var == null) {
                        long i12 = j != 0 ? j : messageObject.i1();
                        p22 p22Var2 = new p22();
                        longSparseArray2.put(i12, p22Var2);
                        p22Var2.a.set(rectF);
                        p22Var2.c = j;
                        p22Var2.d = g[c];
                        p22Var2.e = messageObject.i1();
                        p22Var = p22Var2;
                    }
                    HashMap hashMap = p22Var.j;
                    p22Var.a.union(rectF);
                    p22Var.f = (int) Math.min(p22Var.f, g[b]);
                    ch7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    zg7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (p22Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            dv6 dv6Var = this.r.U6;
                            int i9 = 0;
                            vf2 vf2Var3 = r9;
                            while (i9 < dv6Var.m()) {
                                ch7 ch7Var4 = (ch7) dv6Var.n(i9);
                                if (arrayList.contains(ch7Var4) || ch7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    vf2Var2 = vf2Var3;
                                } else {
                                    i7 = childCount;
                                    vf2Var2 = vf2Var3;
                                    if (((hh7) ch7Var4.d.get(0)).k.grouped_id == p22Var.c) {
                                        arrayList.add(ch7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                vf2Var3 = vf2Var2;
                            }
                            i = childCount;
                            vf2Var = vf2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            p22Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new b21(this, b));
                                p22Var.f = Math.min(p22Var.f, d((ch7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((ch7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i13 = size;
                                        float f4 = ((zg7) obj2).s;
                                        if (f4 > f) {
                                            f3 = f4;
                                        }
                                        size = i13;
                                    }
                                }
                                int size3 = arrayList.size();
                                int i14 = 0;
                                while (i14 < size3) {
                                    Object obj3 = arrayList.get(i14);
                                    i14++;
                                    ch7 ch7Var5 = (ch7) obj3;
                                    int length = p22Var.i.length;
                                    hashMap.put(ch7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = ch7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        ch7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(p22Var.i, length + 1);
                                        p22Var.i = copyOf;
                                        hh7 hh7Var = (hh7) ch7Var5.d.get(0);
                                        if (hh7Var.g3() || hh7Var.U3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize y = gk4.y(hh7Var.p0, an.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        ch7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i15 = 0;
                                    while (i15 < size4) {
                                        Object obj4 = arrayList3.get(i15);
                                        i15++;
                                        int i16 = ((zg7) obj4).d + length;
                                        float[] fArr2 = p22Var.i;
                                        int i17 = size4;
                                        if (i16 >= fArr2.length) {
                                            p22Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                        }
                                        size4 = i17;
                                    }
                                    int size5 = arrayList3.size();
                                    int i18 = 0;
                                    while (i18 < size5) {
                                        Object obj5 = arrayList3.get(i18);
                                        i18++;
                                        zg7 zg7Var = (zg7) obj5;
                                        int i19 = zg7Var.c;
                                        int i20 = size5;
                                        while (true) {
                                            if (i19 <= zg7Var.d) {
                                                float[] fArr3 = p22Var.i;
                                                int i21 = length + i19;
                                                float f5 = fArr3[i21];
                                                int i22 = i18;
                                                float f6 = zg7Var.f;
                                                float f7 = zg7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i21] = Math.max(f5, (f7 * f6) / ((r2 - zg7Var.c) + 1));
                                                i19++;
                                                i18 = i22;
                                            }
                                        }
                                        size5 = i20;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = ch7Var3;
                                    i8 = i4;
                                }
                            }
                            ch7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            ch7Var = currentMessagesGroup;
                            i2 = i8;
                            vf2Var = r9;
                        }
                        if (ch7Var == null) {
                            int i110 = messageObject.i1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    ch7Var2 = null;
                                    break;
                                }
                                ch7 ch7Var6 = (ch7) it.next();
                                ArrayList arrayList4 = ch7Var6.d;
                                int size6 = arrayList4.size();
                                int i23 = 0;
                                while (i23 < size6) {
                                    Object obj6 = arrayList4.get(i23);
                                    i23++;
                                    if (((hh7) obj6).i1() == i110) {
                                        ch7Var2 = ch7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            ch7Var2 = ch7Var;
                        }
                        Integer num = ch7Var2 != null ? (Integer) hashMap.get(ch7Var2) : null;
                        if (num != null && (currentPosition != null || ch7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = vf2Var.getPhotoImage();
                            boolean z = !ch7Var2.i && !messageObject.g3() && !messageObject.U3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            p22Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            p22Var.g = Math.min(p22Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            p22Var.h = Math.max(p22Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
                        }
                        i8 = i2 + 1;
                        childCount = i;
                        jArr = null;
                        c = 0;
                    }
                }
            }
            i = childCount;
            i2 = i8;
            i8 = i2 + 1;
            childCount = i;
            jArr = null;
            c = 0;
        }
        ArrayList arrayList5 = new ArrayList();
        int i24 = 0;
        while (i24 < longSparseArray2.size()) {
            p22 p22Var3 = (p22) longSparseArray2.valueAt(i24);
            int i25 = p22Var3.h;
            RectF rectF2 = p22Var3.a;
            if (i25 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = p22Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = p22Var3.i;
                int i26 = p22Var3.g;
                longSparseArray = longSparseArray2;
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                for (int i27 = 0; i27 < fArr4.length; i27++) {
                    if (i27 < i26) {
                        f14 += fArr4[i27];
                    } else if (i27 > i25) {
                        f15 += fArr4[i27];
                    } else {
                        f13 += fArr4[i27];
                    }
                }
                float f16 = f13 > 0.0f ? (f12 - f11) / f13 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f14 * f16)), Math.max(f10, (f15 * f16) + f12)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = p22Var3.d;
            int i28 = p22Var3.f;
            long j3 = p22Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            k11 k11Var2 = this.r.Rb;
            oi4 a = nsg.a(j2, i28, j3, f17, f18, f19, f20, k11Var2 != null ? k11Var2.a(i28, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = p22Var3.e;
                }
                arrayList5.add(a);
            }
            i24++;
            longSparseArray2 = longSparseArray;
        }
        this.J.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        li4 li4Var = this.J;
        if (li4Var != null) {
            li4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(hh7 hh7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = hh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (hh7Var.i1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int i1 = hh7Var.i1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, i1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (hh7Var.i1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        an.i3(this.f, j);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.M = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.M.addOnGlobalLayoutListener(this);
        this.M.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.M.removeOnPreDrawListener(this);
            this.M.removeOnGlobalLayoutListener(this);
            this.M.removeOnScrollChangedListener(this);
        }
        this.M = null;
        an.r(this.f);
        this.L = false;
        li4 li4Var = this.J;
        if (li4Var != null) {
            li4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, fqd.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((p22) longSparseArray.valueAt(i)).a, fqd.Bm);
            i++;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.K = true;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.K) {
            return true;
        }
        e();
        this.K = false;
        if (this.e.size() <= 0) {
            return true;
        }
        h(100L);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.K = true;
    }
}
