// default package

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kkf implements r04 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public Object c;

    public kkf(MessageDigest messageDigest, int i) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.c = messageDigest;
        this.b = i;
    }

    public static long b(int i, boolean z, byte[] bArr) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    public final boolean a() {
        w14 w14Var;
        hx1 hx1Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.p4) {
            return (chatActivityEnterView.r4 || (hx1Var = chatActivityEnterView.I0) == null || hx1Var.length() <= 0) && (w14Var = chatActivityEnterView.Y0.C0) != null && w14Var.b() > 0 && !chatActivityEnterView.c4;
        }
        return false;
    }

    public final boolean c(Bitmap bitmap) {
        if (!this.a) {
            return true;
        }
        WeakReference weakReference = (WeakReference) this.c;
        if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            return ((bitmap == null || bitmap.isRecycled()) ? 0 : bitmap.getGenerationId()) != this.b;
        }
        return true;
    }

    public final void d() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        gla glaVar = chatActivityEnterView.e2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.w4 = true;
            this.a = chatActivityEnterView.r4;
            chatActivityEnterView.r4 = true;
            jq7.e().k(jq7.l1, 1);
            int height = ((((glaVar.getHeight() - pm.m) - pm.n) - pm.M(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.v4 = height;
            if (chatActivityEnterView.J2 == 2) {
                int M = pm.M(175.0f);
                Point point = pm.q;
                chatActivityEnterView.v4 = Math.min(height, M + (point.x > point.y ? chatActivityEnterView.q3 : chatActivityEnterView.p3));
            }
            if (chatActivityEnterView.d9 == null) {
                chatActivityEnterView.Y0.getLayoutParams().height = chatActivityEnterView.v4;
            }
            chatActivityEnterView.Y0.setLayerType(2, null);
            glaVar.requestLayout();
            if (chatActivityEnterView.l6) {
                glaVar.setForeground(new ub1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            iy1 iy1Var = chatActivityEnterView.R3;
            if (iy1Var != null) {
                iy1Var.L0();
            }
        }
    }

    public final long e(ab3 ab3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!ab3Var.f(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i4] & i3) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.b = i2;
            if (i2 == -1) {
                fce.b("No valid varint length mask found");
                return 0L;
            }
            this.a = true;
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            ab3Var.f(bArr, 1, i5 - 1, false);
        }
        this.a = false;
        return b(this.b, z2, bArr);
    }

    public final void f(Bitmap bitmap) {
        this.c = bitmap != null ? new WeakReference(bitmap) : null;
        this.b = (bitmap == null || bitmap.isRecycled()) ? 0 : bitmap.getGenerationId();
        this.a = true;
    }

    public /* synthetic */ kkf(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public kkf() {
        this.c = new byte[8];
    }
}
