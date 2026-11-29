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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public wr1 F;
    public gb4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final zo1 f;
    public qb4 h;
    public final pb4 n;
    public zv1 r;
    public s67 s;
    public long w;
    public boolean x;
    public String y;

    public r02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new zo1(this, (byte) 20);
        this.n = new pb4();
        this.a = rha.c1;
    }

    public final void a(s67 s67Var, String str, String str2, String str3, boolean z) {
        s67 s67Var2 = s67Var;
        long[] g = (s67Var2 == null || s67.B0(s67Var2.k) != this.w) ? null : g(s67Var);
        if (g == null) {
            return;
        }
        long j = s67Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        zj6 zj6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < zj6Var.m(); i3++) {
            n67 n67Var = (n67) zj6Var.n(i3);
            if (!n67Var.d.isEmpty() && ((s67) n67Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(n67Var));
            }
        }
        TLRPC.Chat N0 = ye7.t1(this.r.getCurrentAccount()).N0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (N0 != null && !N0.min) {
            j2 = N0.access_hash;
        }
        String str4 = this.y;
        tz0 tz0Var = this.r.zb;
        kb4 kb4Var = new kb4(j3, j2, i2, str, str2, str4, tz0Var != null ? tz0Var.a(i2, j) : null, hb4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            kb4Var.k = this.w;
            kb4Var.l = s67Var2.e1();
        }
        if (!z) {
            s67Var2 = null;
        }
        this.s = s67Var2;
        qb4 qb4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        qb4Var.a(kb4Var, equals, z2);
        hb4.c(this.r.getCurrentAccount(), kb4Var, str3);
        h(100L);
    }

    public final void b(final s67 s67Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = ioe.b(str, str != null && m11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            pb4 pb4Var = this.n;
            if (str == null || !str.equals(pb4Var.a) || uptimeMillis - pb4Var.b >= 1000) {
                pb4Var.a = str;
                pb4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = m11.C(Uri.parse(str)).toString();
                    si2 si2Var = hb4.g;
                    Runnable runnable = new Runnable(this) { // from class: p02
                        public final /* synthetic */ r02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(s67Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(s67Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    si2Var.b = str;
                    si2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(s67Var, "open_link", b3, null, false);
                    return;
                }
                si2 si2Var2 = hb4.g;
                Runnable runnable2 = new Runnable(this) { // from class: p02
                    public final /* synthetic */ r02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(s67Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(s67Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                si2Var2.b = str;
                si2Var2.c = runnable2;
            }
        }
    }

    public final void c(zv1 zv1Var, long j, ViewGroup viewGroup, wr1 wr1Var) {
        this.r = zv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = wr1Var;
        this.h = new qb4(new et3((byte) 23), new bb4(hb4.i(zv1Var.getCurrentAccount()), (byte) 0));
        boolean V = de2.V(zv1Var.e);
        this.x = V;
        String str = j == aec.h(zv1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? nec.v(zv1Var.i()) ? "bot" : "chat" : V ? "channel" : zv1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new gb4(zv1Var.getCurrentAccount(), this.y);
    }

    public final int d(n67 n67Var) {
        ArrayList arrayList = n67Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((s67) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [bd2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long e1;
        n67 n67Var;
        bd2 bd2Var;
        n67 n67Var2;
        int i3;
        n67 n67Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        bd2 bd2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        zv1 zv1Var = this.r;
        long[] jArr = null;
        if (zv1Var.zb != null) {
            int currentAccount = zv1Var.getCurrentAccount();
            zv1 zv1Var2 = this.r;
            tz0 tz0Var = zv1Var2.zb;
            if (((HashMap) hb4.a.a).get(Integer.valueOf(currentAccount)) != zv1Var2 || hb4.c > tz0Var.b) {
                this.r.zb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof bd2 ? (bd2) childAt : jArr;
            s67 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || s67.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (amc.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        e1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        e1 = messageObject.e1();
                    }
                    q02 q02Var = (q02) longSparseArray2.get(e1);
                    if (q02Var == null) {
                        long e12 = j != 0 ? j : messageObject.e1();
                        q02 q02Var2 = new q02();
                        longSparseArray2.put(e12, q02Var2);
                        q02Var2.a.set(rectF);
                        q02Var2.c = j;
                        q02Var2.d = g[c];
                        q02Var2.e = messageObject.e1();
                        q02Var = q02Var2;
                    }
                    HashMap hashMap = q02Var.j;
                    q02Var.a.union(rectF);
                    q02Var.f = (int) Math.min(q02Var.f, g[b]);
                    n67 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    k67 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (q02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            zj6 zj6Var = this.r.P6;
                            int i9 = 0;
                            bd2 bd2Var3 = r9;
                            while (i9 < zj6Var.m()) {
                                n67 n67Var4 = (n67) zj6Var.n(i9);
                                if (arrayList.contains(n67Var4) || n67Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    bd2Var2 = bd2Var3;
                                } else {
                                    i7 = childCount;
                                    bd2Var2 = bd2Var3;
                                    if (((s67) n67Var4.d.get(0)).k.grouped_id == q02Var.c) {
                                        arrayList.add(n67Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                bd2Var3 = bd2Var2;
                            }
                            i = childCount;
                            bd2Var = bd2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            q02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new j01(this, b));
                                q02Var.f = Math.min(q02Var.f, d((n67) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((n67) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((k67) obj2).s;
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
                                    n67 n67Var5 = (n67) obj3;
                                    int length = q02Var.i.length;
                                    hashMap.put(n67Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = n67Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        n67Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(q02Var.i, length + 1);
                                        q02Var.i = copyOf;
                                        s67 s67Var = (s67) n67Var5.d.get(0);
                                        if (s67Var.U2() || s67Var.I3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize w = ad4.w(s67Var.p0, hm.Y0(false), false, null, false);
                                            f2 = ((w == null || (i5 = w.w) <= 0 || (i6 = w.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        n67Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((k67) obj4).d + length;
                                        float[] fArr2 = q02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            q02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        k67 k67Var = (k67) obj5;
                                        int i18 = k67Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= k67Var.d) {
                                                float[] fArr3 = q02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = k67Var.f;
                                                float f7 = k67Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - k67Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = n67Var3;
                                    i8 = i4;
                                }
                            }
                            n67Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            n67Var = currentMessagesGroup;
                            i2 = i8;
                            bd2Var = r9;
                        }
                        if (n67Var == null) {
                            int e13 = messageObject.e1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    n67Var2 = null;
                                    break;
                                }
                                n67 n67Var6 = (n67) it.next();
                                ArrayList arrayList4 = n67Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((s67) obj6).e1() == e13) {
                                        n67Var2 = n67Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            n67Var2 = n67Var;
                        }
                        Integer num = n67Var2 != null ? (Integer) hashMap.get(n67Var2) : null;
                        if (num != null && (currentPosition != null || n67Var2.e.isEmpty())) {
                            ImageReceiver photoImage = bd2Var.getPhotoImage();
                            boolean z = !n67Var2.i && !messageObject.U2() && !messageObject.I3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            q02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            q02Var.g = Math.min(q02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            q02Var.h = Math.max(q02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            q02 q02Var3 = (q02) longSparseArray2.valueAt(i23);
            int i24 = q02Var3.h;
            RectF rectF2 = q02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = q02Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = q02Var3.i;
                int i25 = q02Var3.g;
                longSparseArray = longSparseArray2;
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                for (int i26 = 0; i26 < fArr4.length; i26++) {
                    if (i26 < i25) {
                        f14 += fArr4[i26];
                    } else if (i26 > i24) {
                        f15 += fArr4[i26];
                    } else {
                        f13 += fArr4[i26];
                    }
                }
                float f16 = f13 > 0.0f ? (f12 - f11) / f13 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f14 * f16)), Math.max(f10, (f15 * f16) + f12)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = q02Var3.d;
            int i27 = q02Var3.f;
            long j3 = q02Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            tz0 tz0Var2 = this.r.zb;
            jb4 a = ioe.a(j2, i27, j3, f17, f18, f19, f20, tz0Var2 != null ? tz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = q02Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        this.G.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        gb4 gb4Var = this.G;
        if (gb4Var != null) {
            gb4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(s67 s67Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (s67Var.e1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int e1 = s67Var.e1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, e1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (s67Var.e1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        hm.d3(this.f, j);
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
        hm.r(this.f);
        this.I = false;
        gb4 gb4Var = this.G;
        if (gb4Var != null) {
            gb4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, brb.Im);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((q02) longSparseArray.valueAt(i)).a, brb.Jm);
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
