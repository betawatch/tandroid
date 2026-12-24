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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public yr1 F;
    public ae4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ep1 f;
    public ke4 h;
    public final je4 n;
    public zv1 r;
    public fc7 s;
    public long w;
    public boolean x;
    public String y;

    public s02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ep1(this, (byte) 20);
        this.n = new je4();
        this.a = hqa.d1;
    }

    public final void a(fc7 fc7Var, String str, String str2, String str3, boolean z) {
        fc7 fc7Var2 = fc7Var;
        long[] g = (fc7Var2 == null || fc7.E0(fc7Var2.k) != this.w) ? null : g(fc7Var);
        if (g == null) {
            return;
        }
        long j = fc7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        kp6 kp6Var = this.r.Q6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < kp6Var.m(); i3++) {
            ac7 ac7Var = (ac7) kp6Var.n(i3);
            if (!ac7Var.d.isEmpty() && ((fc7) ac7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(ac7Var));
            }
        }
        TLRPC.Chat M0 = pk7.u1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        yz0 yz0Var = this.r.Mb;
        ee4 ee4Var = new ee4(j3, j2, i2, str, str2, str4, yz0Var != null ? yz0Var.a(i2, j) : null, be4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            ee4Var.k = this.w;
            ee4Var.l = fc7Var2.i1();
        }
        if (!z) {
            fc7Var2 = null;
        }
        this.s = fc7Var2;
        ke4 ke4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        ke4Var.a(ee4Var, equals, z2);
        be4.c(this.r.getCurrentAccount(), ee4Var, str3);
        h(100L);
    }

    public final void b(final fc7 fc7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = pze.b(str, str != null && s11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            je4 je4Var = this.n;
            if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                je4Var.a = str;
                je4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = s11.C(Uri.parse(str)).toString();
                    vj2 vj2Var = be4.h;
                    Runnable runnable = new Runnable(this) { // from class: q02
                        public final /* synthetic */ s02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(fc7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(fc7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    vj2Var.b = str;
                    vj2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(fc7Var, "open_link", b3, null, false);
                    return;
                }
                vj2 vj2Var2 = be4.h;
                Runnable runnable2 = new Runnable(this) { // from class: q02
                    public final /* synthetic */ s02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(fc7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(fc7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                vj2Var2.b = str;
                vj2Var2.c = runnable2;
            }
        }
    }

    public final void c(zv1 zv1Var, long j, ViewGroup viewGroup, yr1 yr1Var) {
        this.r = zv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = yr1Var;
        this.h = new ke4(new xu3((byte) 22), new vd4(be4.i(zv1Var.getCurrentAccount()), (byte) 0));
        boolean V = bf2.V(zv1Var.e);
        this.x = V;
        String str = j == znc.h(zv1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? moc.v(zv1Var.i()) ? "bot" : "chat" : V ? "channel" : zv1Var.w4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new ae4(zv1Var.getCurrentAccount(), this.y);
    }

    public final int d(ac7 ac7Var) {
        ArrayList arrayList = ac7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((fc7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [yd2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long i1;
        ac7 ac7Var;
        yd2 yd2Var;
        ac7 ac7Var2;
        int i3;
        ac7 ac7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        yd2 yd2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        zv1 zv1Var = this.r;
        long[] jArr = null;
        if (zv1Var.Mb != null) {
            int currentAccount = zv1Var.getCurrentAccount();
            zv1 zv1Var2 = this.r;
            yz0 yz0Var = zv1Var2.Mb;
            if (((HashMap) be4.a.a).get(Integer.valueOf(currentAccount)) != zv1Var2 || be4.c > yz0Var.b) {
                this.r.Mb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof yd2 ? (yd2) childAt : jArr;
            fc7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || fc7.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (rwc.c(childAt, viewGroup, rectF)) {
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
                    r02 r02Var = (r02) longSparseArray2.get(i1);
                    if (r02Var == null) {
                        long i12 = j != 0 ? j : messageObject.i1();
                        r02 r02Var2 = new r02();
                        longSparseArray2.put(i12, r02Var2);
                        r02Var2.a.set(rectF);
                        r02Var2.c = j;
                        r02Var2.d = g[c];
                        r02Var2.e = messageObject.i1();
                        r02Var = r02Var2;
                    }
                    HashMap hashMap = r02Var.j;
                    r02Var.a.union(rectF);
                    r02Var.f = (int) Math.min(r02Var.f, g[b]);
                    ac7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    xb7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (r02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            kp6 kp6Var = this.r.Q6;
                            int i9 = 0;
                            yd2 yd2Var3 = r9;
                            while (i9 < kp6Var.m()) {
                                ac7 ac7Var4 = (ac7) kp6Var.n(i9);
                                if (arrayList.contains(ac7Var4) || ac7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    yd2Var2 = yd2Var3;
                                } else {
                                    i7 = childCount;
                                    yd2Var2 = yd2Var3;
                                    if (((fc7) ac7Var4.d.get(0)).k.grouped_id == r02Var.c) {
                                        arrayList.add(ac7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                yd2Var3 = yd2Var2;
                            }
                            i = childCount;
                            yd2Var = yd2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            r02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new p01(this, b));
                                r02Var.f = Math.min(r02Var.f, d((ac7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((ac7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i13 = size;
                                        float f4 = ((xb7) obj2).s;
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
                                    ac7 ac7Var5 = (ac7) obj3;
                                    int length = r02Var.i.length;
                                    hashMap.put(ac7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = ac7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        ac7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(r02Var.i, length + 1);
                                        r02Var.i = copyOf;
                                        fc7 fc7Var = (fc7) ac7Var5.d.get(0);
                                        if (fc7Var.e3() || fc7Var.S3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize y = uf4.y(fc7Var.p0, bm.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        ac7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i15 = 0;
                                    while (i15 < size4) {
                                        Object obj4 = arrayList3.get(i15);
                                        i15++;
                                        int i16 = ((xb7) obj4).d + length;
                                        float[] fArr2 = r02Var.i;
                                        int i17 = size4;
                                        if (i16 >= fArr2.length) {
                                            r02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                        }
                                        size4 = i17;
                                    }
                                    int size5 = arrayList3.size();
                                    int i18 = 0;
                                    while (i18 < size5) {
                                        Object obj5 = arrayList3.get(i18);
                                        i18++;
                                        xb7 xb7Var = (xb7) obj5;
                                        int i19 = xb7Var.c;
                                        int i20 = size5;
                                        while (true) {
                                            if (i19 <= xb7Var.d) {
                                                float[] fArr3 = r02Var.i;
                                                int i21 = length + i19;
                                                float f5 = fArr3[i21];
                                                int i22 = i18;
                                                float f6 = xb7Var.f;
                                                float f7 = xb7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i21] = Math.max(f5, (f7 * f6) / ((r2 - xb7Var.c) + 1));
                                                i19++;
                                                i18 = i22;
                                            }
                                        }
                                        size5 = i20;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = ac7Var3;
                                    i8 = i4;
                                }
                            }
                            ac7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            ac7Var = currentMessagesGroup;
                            i2 = i8;
                            yd2Var = r9;
                        }
                        if (ac7Var == null) {
                            int i110 = messageObject.i1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    ac7Var2 = null;
                                    break;
                                }
                                ac7 ac7Var6 = (ac7) it.next();
                                ArrayList arrayList4 = ac7Var6.d;
                                int size6 = arrayList4.size();
                                int i23 = 0;
                                while (i23 < size6) {
                                    Object obj6 = arrayList4.get(i23);
                                    i23++;
                                    if (((fc7) obj6).i1() == i110) {
                                        ac7Var2 = ac7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            ac7Var2 = ac7Var;
                        }
                        Integer num = ac7Var2 != null ? (Integer) hashMap.get(ac7Var2) : null;
                        if (num != null && (currentPosition != null || ac7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = yd2Var.getPhotoImage();
                            boolean z = !ac7Var2.i && !messageObject.e3() && !messageObject.S3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            r02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            r02Var.g = Math.min(r02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            r02Var.h = Math.max(r02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            r02 r02Var3 = (r02) longSparseArray2.valueAt(i24);
            int i25 = r02Var3.h;
            RectF rectF2 = r02Var3.a;
            if (i25 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = r02Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = r02Var3.i;
                int i26 = r02Var3.g;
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
            long j2 = r02Var3.d;
            int i28 = r02Var3.f;
            long j3 = r02Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            yz0 yz0Var2 = this.r.Mb;
            de4 a = pze.a(j2, i28, j3, f17, f18, f19, f20, yz0Var2 != null ? yz0Var2.a(i28, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = r02Var3.e;
                }
                arrayList5.add(a);
            }
            i24++;
            longSparseArray2 = longSparseArray;
        }
        this.G.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        ae4 ae4Var = this.G;
        if (ae4Var != null) {
            ae4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(fc7 fc7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (fc7Var.i1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int i1 = fc7Var.i1();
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
        if (fc7Var.i1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        bm.h3(this.f, j);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.J.addOnGlobalLayoutListener(this);
        this.J.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
            this.J.removeOnGlobalLayoutListener(this);
            this.J.removeOnScrollChangedListener(this);
        }
        this.J = null;
        bm.r(this.f);
        this.I = false;
        ae4 ae4Var = this.G;
        if (ae4Var != null) {
            ae4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, p0c.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((r02) longSparseArray.valueAt(i)).a, p0c.Bm);
            i++;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.H = true;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.H) {
            return true;
        }
        e();
        this.H = false;
        if (this.e.size() <= 0) {
            return true;
        }
        h(100L);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.H = true;
    }
}
