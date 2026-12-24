// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sd2 {
    public final boolean a;
    public final ImageReceiver b;
    public final ad0 c;
    public final RectF d;
    public final b61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public StaticLayout i;
    public int j;
    public int[] k;
    public int[] l;
    public boolean m;
    public int n;
    public int o;
    public tx9 p;
    public int q;
    public ci6 r;
    public boolean s;
    public final float[] t;
    public final /* synthetic */ yd2 u;

    public sd2(yd2 yd2Var, boolean z) {
        this.u = yd2Var;
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.b = imageReceiver;
        this.c = new ad0((k0c) null);
        this.d = new RectF();
        this.e = new b61(yd2Var);
        this.t = new float[8];
        this.a = z;
        imageReceiver.o0(bm.M(16.0f) / 2);
        if (yd2Var.O0) {
            imageReceiver.H();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i, boolean z) {
        float f;
        float f2;
        boolean z2;
        int min;
        int i2;
        int i3;
        StaticLayout staticLayout;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        CharSequence charSequence3 = charSequence;
        int M = i - (z ? 0 : bm.M(22.0f));
        int i4 = i - M;
        this.o = bm.M(16.0f);
        StaticLayout h3 = yd2.h3(M, yd2.we, str);
        this.f = h3;
        if (h3 != null) {
            int M2 = bm.M(4.0f) + yd2.O1(h3);
            M -= M2;
            this.o = nu9.w(6.0f, M2, this.o);
        }
        yd2 yd2Var = this.u;
        boolean z3 = this.a;
        this.n = z3 ? 0 : yd2Var.P1(tLObject);
        boolean z4 = z3 && tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.m = z4;
        ImageReceiver imageReceiver = this.b;
        if (z4) {
            ad0 ad0Var = this.c;
            ad0Var.o(tLObject);
            imageReceiver.S(tLObject, ad0Var, null);
            M -= bm.M(21.0f);
            this.o = nu9.w(21.0f, this.f == null ? bm.M(6.0f) : 0, this.o);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder d4 = yd2.d4(charSequence2);
        int i5 = i / 2;
        if (d4 == null) {
            f = 6.0f;
            f2 = 4.0f;
            z2 = z3;
            min = 0;
        } else {
            f = 6.0f;
            f2 = 4.0f;
            z2 = z3;
            min = Math.min(i5, (int) Math.ceil(yd2.xe.measureText(d4, 0, d4.length())));
        }
        xd2 xd2Var = yd2Var.N6;
        int i6 = (xd2Var != null || z2) ? ConnectionsManager.DEFAULT_DATACENTER_ID : (int) (i * 0.3f);
        if (d4 == null) {
            min = 0;
        } else if (!z2 && xd2Var == null) {
            min = Math.min(min, bm.M(48.0f));
        }
        if (!z2 && charSequence3 != null && charSequence3.length() > 14) {
            int i7 = 13;
            if (Character.isLowSurrogate(charSequence3.charAt(13)) && Character.isHighSurrogate(charSequence3.charAt(12))) {
                i7 = 12;
            }
            if (charSequence3 instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence3;
                Object[] spans = spanned.getSpans(0, charSequence3.length(), Object.class);
                int length = spans.length;
                int i8 = 0;
                while (i8 < length) {
                    Object obj = spans[i8];
                    int i9 = M;
                    int spanStart = spanned.getSpanStart(obj);
                    int spanEnd = spanned.getSpanEnd(obj);
                    if (spanStart < i7 && spanEnd > i7) {
                        i7 = spanStart;
                    }
                    i8++;
                    M = i9;
                }
            }
            i2 = M;
            while (true) {
                if (i7 > 0) {
                    if (!Character.isWhitespace(charSequence3.charAt(i7 - 1))) {
                        charSequence3 = new SpannableStringBuilder(charSequence3.subSequence(0, i7)).append((char) 8230);
                        break;
                    }
                    i7--;
                } else {
                    break;
                }
            }
        } else {
            i2 = M;
        }
        StaticLayout h32 = yd2.h3(Math.min(i6, i2 - (d4 != null ? bm.M(f2) + min : 0)), textPaint, charSequence3);
        this.g = h32;
        if (h32 != null) {
            int M3 = bm.M(f2) + yd2.O1(h32);
            i3 = i2 - M3;
            this.o = ((this.f != null || this.m) ? 0 : bm.M(f)) + M3 + this.o;
        } else {
            i3 = i2;
        }
        this.i = null;
        this.j = 0;
        if (z2 || yd2Var.N6 != null || d4 == null || this.g == null || i3 <= bm.M(24.0f)) {
            if (i3 > bm.M(24.0f)) {
                TextPaint textPaint2 = yd2.xe;
                if (yd2Var.N6 == null) {
                    i3 = Math.min(i5, i3);
                }
                staticLayout = yd2.h3(i3, textPaint2, d4);
            } else {
                staticLayout = null;
            }
            this.h = staticLayout;
        } else {
            int M4 = bm.M(f2) + yd2.O1(this.g) + i3;
            int e = j47.e(f2, yd2.O1(this.g), 1);
            this.j = e;
            this.k = new int[]{e, 0};
            int[] iArr = {0, Math.max(0, Math.min(j47.x(16.0f, bm.M(60.0f), i4), M4 / 2))};
            this.l = iArr;
            StaticLayout x = yd2.x(d4, yd2.xe, M4, this.k, iArr);
            this.h = x;
            if (x.getLineCount() > 1) {
                this.i = this.h;
            }
        }
        if (this.h == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.o -= bm.M(4.0f);
            return;
        }
        int M5 = this.o + ((this.f == null && !this.m && this.g == null) ? bm.M(f) : 0);
        int i10 = this.j;
        StaticLayout staticLayout2 = this.h;
        if (i10 <= 0) {
            this.o = yd2.O1(staticLayout2) + M5;
            return;
        }
        int ceil = ((int) Math.ceil(staticLayout2.getLineWidth(0))) + M5;
        this.o = ceil;
        if (this.i != null) {
            this.o = Math.max(ceil, (M5 - this.j) + ((int) Math.ceil(r3.getLineWidth(1))));
        }
    }
}
