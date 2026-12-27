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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public pt1 I;
    public mi4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final tq1 f;
    public xi4 h;
    public final wi4 n;
    public rx1 r;
    public vh7 s;
    public long w;
    public boolean x;
    public String y;

    public r22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new tq1(this, (byte) 22);
        this.n = new wi4();
        this.a = pxa.c1;
    }

    public final void a(vh7 vh7Var, String str, String str2, String str3, boolean z) {
        vh7 vh7Var2 = vh7Var;
        long[] g = (vh7Var2 == null || vh7.E0(vh7Var2.k) != this.w) ? null : g(vh7Var);
        if (g == null) {
            return;
        }
        long j = vh7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        fv6 fv6Var = this.r.U6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < fv6Var.m(); i3++) {
            qh7 qh7Var = (qh7) fv6Var.n(i3);
            if (!qh7Var.d.isEmpty() && ((vh7) qh7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(qh7Var));
            }
        }
        TLRPC.Chat O0 = kq7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        k11 k11Var = this.r.Rb;
        qi4 qi4Var = new qi4(j3, j2, i2, str, str2, str4, k11Var != null ? k11Var.a(i2, j) : null, ni4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            qi4Var.k = this.w;
            qi4Var.l = vh7Var2.i1();
        }
        if (!z) {
            vh7Var2 = null;
        }
        this.s = vh7Var2;
        xi4 xi4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        xi4Var.a(qi4Var, equals, z2);
        ni4.c(this.r.getCurrentAccount(), qi4Var, str3);
        h(100L);
    }

    public final void b(final vh7 vh7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = wtg.b(str, str != null && g31.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            wi4 wi4Var = this.n;
            if (str == null || !str.equals(wi4Var.a) || uptimeMillis - wi4Var.b >= 1000) {
                wi4Var.a = str;
                wi4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = g31.C(Uri.parse(str)).toString();
                    ti4 ti4Var = ni4.h;
                    Runnable runnable = new Runnable(this) { // from class: p22
                        public final /* synthetic */ r22 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(vh7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(vh7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    ti4Var.b = str;
                    ti4Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(vh7Var, "open_link", b3, null, false);
                    return;
                }
                ti4 ti4Var2 = ni4.h;
                Runnable runnable2 = new Runnable(this) { // from class: p22
                    public final /* synthetic */ r22 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(vh7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(vh7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                ti4Var2.b = str;
                ti4Var2.c = runnable2;
            }
        }
    }

    public final void c(rx1 rx1Var, long j, ViewGroup viewGroup, pt1 pt1Var) {
        this.r = rx1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = pt1Var;
        this.h = new xi4(new bv3((byte) 27), new hg3(ni4.i(rx1Var.getCurrentAccount()), (byte) 1));
        boolean V = yg2.V(rx1Var.e);
        this.x = V;
        String str = j == mfe.h(rx1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? zfe.v(rx1Var.j()) ? "bot" : "chat" : V ? "channel" : rx1Var.z4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new mi4(rx1Var.getCurrentAccount(), this.y);
    }

    public final int d(qh7 qh7Var) {
        ArrayList arrayList = qh7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((vh7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [wf2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long i1;
        qh7 qh7Var;
        wf2 wf2Var;
        qh7 qh7Var2;
        int i3;
        qh7 qh7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        wf2 wf2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        rx1 rx1Var = this.r;
        long[] jArr = null;
        if (rx1Var.Rb != null) {
            int currentAccount = rx1Var.getCurrentAccount();
            rx1 rx1Var2 = this.r;
            k11 k11Var = rx1Var2.Rb;
            if (ni4.a.a.get(Integer.valueOf(currentAccount)) != rx1Var2 || ni4.c > k11Var.b) {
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
            ?? r9 = childAt instanceof wf2 ? (wf2) childAt : jArr;
            vh7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || vh7.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (ipe.c(childAt, viewGroup, rectF)) {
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
                    q22 q22Var = (q22) longSparseArray2.get(i1);
                    if (q22Var == null) {
                        long i12 = j != 0 ? j : messageObject.i1();
                        q22 q22Var2 = new q22();
                        longSparseArray2.put(i12, q22Var2);
                        q22Var2.a.set(rectF);
                        q22Var2.c = j;
                        q22Var2.d = g[c];
                        q22Var2.e = messageObject.i1();
                        q22Var = q22Var2;
                    }
                    HashMap hashMap = q22Var.j;
                    q22Var.a.union(rectF);
                    q22Var.f = (int) Math.min(q22Var.f, g[b]);
                    qh7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    nh7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (q22Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            fv6 fv6Var = this.r.U6;
                            int i9 = 0;
                            wf2 wf2Var3 = r9;
                            while (i9 < fv6Var.m()) {
                                qh7 qh7Var4 = (qh7) fv6Var.n(i9);
                                if (arrayList.contains(qh7Var4) || qh7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    wf2Var2 = wf2Var3;
                                } else {
                                    i7 = childCount;
                                    wf2Var2 = wf2Var3;
                                    if (((vh7) qh7Var4.d.get(0)).k.grouped_id == q22Var.c) {
                                        arrayList.add(qh7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                wf2Var3 = wf2Var2;
                            }
                            i = childCount;
                            wf2Var = wf2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            q22Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new c21(this, b));
                                q22Var.f = Math.min(q22Var.f, d((qh7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((qh7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i13 = size;
                                        float f4 = ((nh7) obj2).s;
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
                                    qh7 qh7Var5 = (qh7) obj3;
                                    int length = q22Var.i.length;
                                    hashMap.put(qh7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = qh7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        qh7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(q22Var.i, length + 1);
                                        q22Var.i = copyOf;
                                        vh7 vh7Var = (vh7) qh7Var5.d.get(0);
                                        if (vh7Var.g3() || vh7Var.U3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize y = hk4.y(vh7Var.p0, an.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        qh7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i15 = 0;
                                    while (i15 < size4) {
                                        Object obj4 = arrayList3.get(i15);
                                        i15++;
                                        int i16 = ((nh7) obj4).d + length;
                                        float[] fArr2 = q22Var.i;
                                        int i17 = size4;
                                        if (i16 >= fArr2.length) {
                                            q22Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                        }
                                        size4 = i17;
                                    }
                                    int size5 = arrayList3.size();
                                    int i18 = 0;
                                    while (i18 < size5) {
                                        Object obj5 = arrayList3.get(i18);
                                        i18++;
                                        nh7 nh7Var = (nh7) obj5;
                                        int i19 = nh7Var.c;
                                        int i20 = size5;
                                        while (true) {
                                            if (i19 <= nh7Var.d) {
                                                float[] fArr3 = q22Var.i;
                                                int i21 = length + i19;
                                                float f5 = fArr3[i21];
                                                int i22 = i18;
                                                float f6 = nh7Var.f;
                                                float f7 = nh7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i21] = Math.max(f5, (f7 * f6) / ((r2 - nh7Var.c) + 1));
                                                i19++;
                                                i18 = i22;
                                            }
                                        }
                                        size5 = i20;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = qh7Var3;
                                    i8 = i4;
                                }
                            }
                            qh7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            qh7Var = currentMessagesGroup;
                            i2 = i8;
                            wf2Var = r9;
                        }
                        if (qh7Var == null) {
                            int i110 = messageObject.i1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    qh7Var2 = null;
                                    break;
                                }
                                qh7 qh7Var6 = (qh7) it.next();
                                ArrayList arrayList4 = qh7Var6.d;
                                int size6 = arrayList4.size();
                                int i23 = 0;
                                while (i23 < size6) {
                                    Object obj6 = arrayList4.get(i23);
                                    i23++;
                                    if (((vh7) obj6).i1() == i110) {
                                        qh7Var2 = qh7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            qh7Var2 = qh7Var;
                        }
                        Integer num = qh7Var2 != null ? (Integer) hashMap.get(qh7Var2) : null;
                        if (num != null && (currentPosition != null || qh7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = wf2Var.getPhotoImage();
                            boolean z = !qh7Var2.i && !messageObject.g3() && !messageObject.U3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            q22Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            q22Var.g = Math.min(q22Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            q22Var.h = Math.max(q22Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            q22 q22Var3 = (q22) longSparseArray2.valueAt(i24);
            int i25 = q22Var3.h;
            RectF rectF2 = q22Var3.a;
            if (i25 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = q22Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = q22Var3.i;
                int i26 = q22Var3.g;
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
            long j2 = q22Var3.d;
            int i28 = q22Var3.f;
            long j3 = q22Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            k11 k11Var2 = this.r.Rb;
            pi4 a = wtg.a(j2, i28, j3, f17, f18, f19, f20, k11Var2 != null ? k11Var2.a(i28, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = q22Var3.e;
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
        mi4 mi4Var = this.J;
        if (mi4Var != null) {
            mi4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(vh7 vh7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (vh7Var.i1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int i1 = vh7Var.i1();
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
        if (vh7Var.i1() > 0) {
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
        mi4 mi4Var = this.J;
        if (mi4Var != null) {
            mi4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, ord.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((q22) longSparseArray.valueAt(i)).a, ord.Bm);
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
