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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public xs1 I;
    public ph4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final fq1 f;
    public ai4 h;
    public final yh4 n;
    public zw1 r;
    public ug7 s;
    public long w;
    public boolean x;
    public String y;

    public b22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new fq1(this, (byte) 19);
        this.n = new yh4();
        this.a = hwa.c1;
    }

    public final void a(ug7 ug7Var, String str, String str2, String str3, boolean z) {
        ug7 ug7Var2 = ug7Var;
        long[] g = (ug7Var2 == null || ug7.B0(ug7Var2.k) != this.w) ? null : g(ug7Var);
        if (g == null) {
            return;
        }
        long j = ug7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        cu6 cu6Var = this.r.S6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < cu6Var.m(); i3++) {
            pg7 pg7Var = (pg7) cu6Var.n(i3);
            if (!pg7Var.d.isEmpty() && ((ug7) pg7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(pg7Var));
            }
        }
        TLRPC.Chat M0 = ep7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        q01 q01Var = this.r.Ob;
        th4 th4Var = new th4(j3, j2, i2, str, str2, str4, q01Var != null ? q01Var.a(i2, j) : null, qh4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            th4Var.k = this.w;
            th4Var.l = ug7Var2.f1();
        }
        if (!z) {
            ug7Var2 = null;
        }
        this.s = ug7Var2;
        ai4 ai4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.q0().V0())) {
            z2 = false;
        }
        ai4Var.a(th4Var, equals, z2);
        qh4.c(this.r.getCurrentAccount(), th4Var, str3);
        h(100L);
    }

    public final void b(final ug7 ug7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = a8f.b(str, str != null && l21.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            yh4 yh4Var = this.n;
            if (str == null || !str.equals(yh4Var.a) || uptimeMillis - yh4Var.b >= 1000) {
                yh4Var.a = str;
                yh4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = l21.C(Uri.parse(str)).toString();
                    bb4 bb4Var = qh4.g;
                    Runnable runnable = new Runnable(this) { // from class: z12
                        public final /* synthetic */ b22 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(ug7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(ug7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    bb4Var.b = str;
                    bb4Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(ug7Var, "open_link", b3, null, false);
                    return;
                }
                bb4 bb4Var2 = qh4.g;
                Runnable runnable2 = new Runnable(this) { // from class: z12
                    public final /* synthetic */ b22 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(ug7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(ug7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                bb4Var2.b = str;
                bb4Var2.c = runnable2;
            }
        }
    }

    public final void c(zw1 zw1Var, long j, ViewGroup viewGroup, xs1 xs1Var) {
        this.r = zw1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = xs1Var;
        this.h = new ai4(new au3((byte) 27), new lf3(qh4.i(zw1Var.getCurrentAccount()), (byte) 1));
        boolean V = dg2.V(zw1Var.e);
        this.x = V;
        String str = j == ztc.h(zw1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? muc.v(zw1Var.j()) ? "bot" : "chat" : V ? "channel" : zw1Var.y4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new ph4(zw1Var.getCurrentAccount(), this.y);
    }

    public final int d(pg7 pg7Var) {
        ArrayList arrayList = pg7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((ug7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [bf2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long f1;
        pg7 pg7Var;
        bf2 bf2Var;
        pg7 pg7Var2;
        int i3;
        pg7 pg7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        bf2 bf2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        zw1 zw1Var = this.r;
        long[] jArr = null;
        if (zw1Var.Ob != null) {
            int currentAccount = zw1Var.getCurrentAccount();
            zw1 zw1Var2 = this.r;
            q01 q01Var = zw1Var2.Ob;
            if (qh4.a.a.get(Integer.valueOf(currentAccount)) != zw1Var2 || qh4.c > q01Var.b) {
                this.r.Ob = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.I.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.I.getChildAt(i8);
            ?? r9 = childAt instanceof bf2 ? (bf2) childAt : jArr;
            ug7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || ug7.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (s3d.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        f1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        f1 = messageObject.f1();
                    }
                    a22 a22Var = (a22) longSparseArray2.get(f1);
                    if (a22Var == null) {
                        long f12 = j != 0 ? j : messageObject.f1();
                        a22 a22Var2 = new a22();
                        longSparseArray2.put(f12, a22Var2);
                        a22Var2.a.set(rectF);
                        a22Var2.c = j;
                        a22Var2.d = g[c];
                        a22Var2.e = messageObject.f1();
                        a22Var = a22Var2;
                    }
                    HashMap hashMap = a22Var.j;
                    a22Var.a.union(rectF);
                    a22Var.f = (int) Math.min(a22Var.f, g[b]);
                    pg7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    mg7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (a22Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            cu6 cu6Var = this.r.S6;
                            int i9 = 0;
                            bf2 bf2Var3 = r9;
                            while (i9 < cu6Var.m()) {
                                pg7 pg7Var4 = (pg7) cu6Var.n(i9);
                                if (arrayList.contains(pg7Var4) || pg7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    bf2Var2 = bf2Var3;
                                } else {
                                    i7 = childCount;
                                    bf2Var2 = bf2Var3;
                                    if (((ug7) pg7Var4.d.get(0)).k.grouped_id == a22Var.c) {
                                        arrayList.add(pg7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                bf2Var3 = bf2Var2;
                            }
                            i = childCount;
                            bf2Var = bf2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            a22Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new i11(this, b));
                                a22Var.f = Math.min(a22Var.f, d((pg7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((pg7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((mg7) obj2).s;
                                        if (f4 > f) {
                                            f3 = f4;
                                        }
                                        size = i12;
                                    }
                                }
                                int size3 = arrayList.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    Object obj3 = arrayList.get(i13);
                                    i13++;
                                    pg7 pg7Var5 = (pg7) obj3;
                                    int length = a22Var.i.length;
                                    hashMap.put(pg7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = pg7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        pg7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(a22Var.i, length + 1);
                                        a22Var.i = copyOf;
                                        ug7 ug7Var = (ug7) pg7Var5.d.get(0);
                                        if (ug7Var.Z2() || ug7Var.N3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = kj4.x(ug7Var.p0, cm.a1(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        pg7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((mg7) obj4).d + length;
                                        float[] fArr2 = a22Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            a22Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        mg7 mg7Var = (mg7) obj5;
                                        int i18 = mg7Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= mg7Var.d) {
                                                float[] fArr3 = a22Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = mg7Var.f;
                                                float f7 = mg7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - mg7Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = pg7Var3;
                                    i8 = i4;
                                }
                            }
                            pg7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            pg7Var = currentMessagesGroup;
                            i2 = i8;
                            bf2Var = r9;
                        }
                        if (pg7Var == null) {
                            int f13 = messageObject.f1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    pg7Var2 = null;
                                    break;
                                }
                                pg7 pg7Var6 = (pg7) it.next();
                                ArrayList arrayList4 = pg7Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((ug7) obj6).f1() == f13) {
                                        pg7Var2 = pg7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            pg7Var2 = pg7Var;
                        }
                        Integer num = pg7Var2 != null ? (Integer) hashMap.get(pg7Var2) : null;
                        if (num != null && (currentPosition != null || pg7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = bf2Var.getPhotoImage();
                            boolean z = !pg7Var2.i && !messageObject.Z2() && !messageObject.N3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            a22Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            a22Var.g = Math.min(a22Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            a22Var.h = Math.max(a22Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
        int i23 = 0;
        while (i23 < longSparseArray2.size()) {
            a22 a22Var3 = (a22) longSparseArray2.valueAt(i23);
            int i24 = a22Var3.h;
            RectF rectF2 = a22Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = a22Var3.b;
                float f11 = rectF3.top;
                float f14 = rectF3.bottom;
                float[] fArr4 = a22Var3.i;
                int i25 = a22Var3.g;
                longSparseArray = longSparseArray2;
                float f15 = 0.0f;
                float f16 = 0.0f;
                float f17 = 0.0f;
                for (int i26 = 0; i26 < fArr4.length; i26++) {
                    if (i26 < i25) {
                        f16 += fArr4[i26];
                    } else if (i26 > i24) {
                        f17 += fArr4[i26];
                    } else {
                        f15 += fArr4[i26];
                    }
                }
                float f18 = f15 > 0.0f ? (f14 - f11) / f15 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f16 * f18)), Math.max(f10, (f17 * f18) + f14)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = a22Var3.d;
            int i27 = a22Var3.f;
            long j3 = a22Var3.c;
            float f19 = rectF2.top;
            float f20 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f21 = rectF4.top;
            float f22 = rectF4.bottom;
            q01 q01Var2 = this.r.Ob;
            sh4 a = a8f.a(j2, i27, j3, f19, f20, f21, f22, q01Var2 != null ? q01Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = a22Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        this.J.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        ph4 ph4Var = this.J;
        if (ph4Var != null) {
            ph4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(ug7 ug7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = ug7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (ug7Var.f1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int f1 = ug7Var.f1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, f1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (ug7Var.f1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        cm.g3(this.f, j);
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
        cm.r(this.f);
        this.L = false;
        ph4 ph4Var = this.J;
        if (ph4Var != null) {
            ph4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, j6c.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((a22) longSparseArray.valueAt(i)).a, j6c.Bm);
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
