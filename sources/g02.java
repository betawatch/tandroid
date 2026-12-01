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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public jr1 F;
    public bc4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final no1 f;
    public lc4 h;
    public final kc4 n;
    public ov1 r;
    public a87 s;
    public long w;
    public boolean x;
    public String y;

    public g02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new no1(this, (byte) 20);
        this.n = new kc4();
        this.a = vja.c1;
    }

    public final void a(a87 a87Var, String str, String str2, String str3, boolean z) {
        a87 a87Var2 = a87Var;
        long[] g = (a87Var2 == null || a87.B0(a87Var2.k) != this.w) ? null : g(a87Var);
        if (g == null) {
            return;
        }
        long j = a87Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        gl6 gl6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < gl6Var.m(); i3++) {
            v77 v77Var = (v77) gl6Var.n(i3);
            if (!v77Var.d.isEmpty() && ((a87) v77Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(v77Var));
            }
        }
        TLRPC.Chat M0 = fg7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        fz0 fz0Var = this.r.Cb;
        fc4 fc4Var = new fc4(j3, j2, i2, str, str2, str4, fz0Var != null ? fz0Var.a(i2, j) : null, cc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            fc4Var.k = this.w;
            fc4Var.l = a87Var2.e1();
        }
        if (!z) {
            a87Var2 = null;
        }
        this.s = a87Var2;
        lc4 lc4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        lc4Var.a(fc4Var, equals, z2);
        cc4.c(this.r.getCurrentAccount(), fc4Var, str3);
        h(100L);
    }

    public final void b(final a87 a87Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = yqe.b(str, str != null && y01.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            kc4 kc4Var = this.n;
            if (str == null || !str.equals(kc4Var.a) || uptimeMillis - kc4Var.b >= 1000) {
                kc4Var.a = str;
                kc4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = y01.C(Uri.parse(str)).toString();
                    ni2 ni2Var = cc4.g;
                    Runnable runnable = new Runnable(this) { // from class: e02
                        public final /* synthetic */ g02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(a87Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(a87Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    ni2Var.b = str;
                    ni2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(a87Var, "open_link", b3, null, false);
                    return;
                }
                ni2 ni2Var2 = cc4.g;
                Runnable runnable2 = new Runnable(this) { // from class: e02
                    public final /* synthetic */ g02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(a87Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(a87Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                ni2Var2.b = str;
                ni2Var2.c = runnable2;
            }
        }
    }

    public final void c(ov1 ov1Var, long j, ViewGroup viewGroup, jr1 jr1Var) {
        this.r = ov1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = jr1Var;
        this.h = new lc4(new et3((byte) 23), new wb4(cc4.i(ov1Var.getCurrentAccount()), (byte) 0));
        boolean V = ae2.V(ov1Var.e);
        this.x = V;
        String str = j == bgc.h(ov1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? ogc.v(ov1Var.i()) ? "bot" : "chat" : V ? "channel" : ov1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new bc4(ov1Var.getCurrentAccount(), this.y);
    }

    public final int d(v77 v77Var) {
        ArrayList arrayList = v77Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((a87) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [yc2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long e1;
        v77 v77Var;
        yc2 yc2Var;
        v77 v77Var2;
        int i3;
        v77 v77Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        yc2 yc2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        ov1 ov1Var = this.r;
        long[] jArr = null;
        if (ov1Var.Cb != null) {
            int currentAccount = ov1Var.getCurrentAccount();
            ov1 ov1Var2 = this.r;
            fz0 fz0Var = ov1Var2.Cb;
            if (((HashMap) cc4.a.b).get(Integer.valueOf(currentAccount)) != ov1Var2 || cc4.c > fz0Var.b) {
                this.r.Cb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof yc2 ? (yc2) childAt : jArr;
            a87 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || a87.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (aoc.c(childAt, viewGroup, rectF)) {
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
                    f02 f02Var = (f02) longSparseArray2.get(e1);
                    if (f02Var == null) {
                        long e12 = j != 0 ? j : messageObject.e1();
                        f02 f02Var2 = new f02();
                        longSparseArray2.put(e12, f02Var2);
                        f02Var2.a.set(rectF);
                        f02Var2.c = j;
                        f02Var2.d = g[c];
                        f02Var2.e = messageObject.e1();
                        f02Var = f02Var2;
                    }
                    HashMap hashMap = f02Var.j;
                    f02Var.a.union(rectF);
                    f02Var.f = (int) Math.min(f02Var.f, g[b]);
                    v77 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    s77 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (f02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            gl6 gl6Var = this.r.P6;
                            int i9 = 0;
                            yc2 yc2Var3 = r9;
                            while (i9 < gl6Var.m()) {
                                v77 v77Var4 = (v77) gl6Var.n(i9);
                                if (arrayList.contains(v77Var4) || v77Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    yc2Var2 = yc2Var3;
                                } else {
                                    i7 = childCount;
                                    yc2Var2 = yc2Var3;
                                    if (((a87) v77Var4.d.get(0)).k.grouped_id == f02Var.c) {
                                        arrayList.add(v77Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                yc2Var3 = yc2Var2;
                            }
                            i = childCount;
                            yc2Var = yc2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            f02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new vz0(this, b));
                                f02Var.f = Math.min(f02Var.f, d((v77) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((v77) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((s77) obj2).s;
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
                                    v77 v77Var5 = (v77) obj3;
                                    int length = f02Var.i.length;
                                    hashMap.put(v77Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = v77Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        v77Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(f02Var.i, length + 1);
                                        f02Var.i = copyOf;
                                        a87 a87Var = (a87) v77Var5.d.get(0);
                                        if (a87Var.U2() || a87Var.I3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = vd4.x(a87Var.p0, gl.Z0(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        v77Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((s77) obj4).d + length;
                                        float[] fArr2 = f02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            f02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        s77 s77Var = (s77) obj5;
                                        int i18 = s77Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= s77Var.d) {
                                                float[] fArr3 = f02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = s77Var.f;
                                                float f7 = s77Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - s77Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = v77Var3;
                                    i8 = i4;
                                }
                            }
                            v77Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            v77Var = currentMessagesGroup;
                            i2 = i8;
                            yc2Var = r9;
                        }
                        if (v77Var == null) {
                            int e13 = messageObject.e1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    v77Var2 = null;
                                    break;
                                }
                                v77 v77Var6 = (v77) it.next();
                                ArrayList arrayList4 = v77Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((a87) obj6).e1() == e13) {
                                        v77Var2 = v77Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            v77Var2 = v77Var;
                        }
                        Integer num = v77Var2 != null ? (Integer) hashMap.get(v77Var2) : null;
                        if (num != null && (currentPosition != null || v77Var2.e.isEmpty())) {
                            ImageReceiver photoImage = yc2Var.getPhotoImage();
                            boolean z = !v77Var2.i && !messageObject.U2() && !messageObject.I3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            f02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            f02Var.g = Math.min(f02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            f02Var.h = Math.max(f02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            f02 f02Var3 = (f02) longSparseArray2.valueAt(i23);
            int i24 = f02Var3.h;
            RectF rectF2 = f02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = f02Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = f02Var3.i;
                int i25 = f02Var3.g;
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
            long j2 = f02Var3.d;
            int i27 = f02Var3.f;
            long j3 = f02Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            fz0 fz0Var2 = this.r.Cb;
            ec4 a = yqe.a(j2, i27, j3, f17, f18, f19, f20, fz0Var2 != null ? fz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = f02Var3.e;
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
        bc4 bc4Var = this.G;
        if (bc4Var != null) {
            bc4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(a87 a87Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = a87Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (a87Var.e1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int e1 = a87Var.e1();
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
        if (a87Var.e1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        gl.e3(this.f, j);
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
        gl.r(this.f);
        this.I = false;
        bc4 bc4Var = this.G;
        if (bc4Var != null) {
            bc4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, ctb.Im);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((f02) longSparseArray.valueAt(i)).a, ctb.Jm);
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
