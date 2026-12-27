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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class die implements r74 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public Object c;

    public die(MessageDigest messageDigest, int i) {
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
        b94 b94Var;
        p02 p02Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.p4) {
            return (chatActivityEnterView.r4 || (p02Var = chatActivityEnterView.I0) == null || p02Var.length() <= 0) && (b94Var = chatActivityEnterView.Y0.C0) != null && b94Var.b() > 0 && !chatActivityEnterView.c4;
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
        b6b b6bVar = chatActivityEnterView.e2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.w4 = true;
            this.a = chatActivityEnterView.r4;
            chatActivityEnterView.r4 = true;
            e38.e().k(e38.l1, 1);
            int height = ((((b6bVar.getHeight() - an.m) - an.n) - an.M(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.v4 = height;
            if (chatActivityEnterView.J2 == 2) {
                int M = an.M(175.0f);
                Point point = an.q;
                chatActivityEnterView.v4 = Math.min(height, M + (point.x > point.y ? chatActivityEnterView.q3 : chatActivityEnterView.p3));
            }
            if (chatActivityEnterView.d9 == null) {
                chatActivityEnterView.Y0.getLayoutParams().height = chatActivityEnterView.v4;
            }
            chatActivityEnterView.Y0.setLayerType(2, null);
            b6bVar.requestLayout();
            if (chatActivityEnterView.l6) {
                b6bVar.setForeground(new wd1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            t12 t12Var = chatActivityEnterView.R3;
            if (t12Var != null) {
                t12Var.H0();
            }
        }
    }

    public final long e(pg3 pg3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!pg3Var.d(bArr, 0, 1, z)) {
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
                dld.b("No valid varint length mask found");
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
            pg3Var.d(bArr, 1, i5 - 1, false);
        }
        this.a = false;
        return b(this.b, z2, bArr);
    }

    public final void f(Bitmap bitmap) {
        this.c = bitmap != null ? new WeakReference(bitmap) : null;
        this.b = (bitmap == null || bitmap.isRecycled()) ? 0 : bitmap.getGenerationId();
        this.a = true;
    }

    public /* synthetic */ die(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public die() {
        this.c = new byte[8];
    }
}
