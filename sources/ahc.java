// default package

import android.animation.AnimatorSet;
import android.graphics.Point;
import android.view.Window;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ahc implements h14 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public final Object c;

    public ahc(MessageDigest messageDigest, int i) {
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
        s24 s24Var;
        wx1 wx1Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.m4) {
            return (chatActivityEnterView.o4 || (wx1Var = chatActivityEnterView.F0) == null || wx1Var.length() <= 0) && (s24Var = chatActivityEnterView.V0.z0) != null && s24Var.b() > 0 && !chatActivityEnterView.Z3;
        }
        return false;
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        rqa rqaVar = chatActivityEnterView.b2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.t4 = true;
            this.a = chatActivityEnterView.o4;
            chatActivityEnterView.o4 = true;
            lq7.e().k(lq7.j1, 1);
            int height = ((((rqaVar.getHeight() - hl.m) - hl.n) - hl.M(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.s4 = height;
            if (chatActivityEnterView.G2 == 2) {
                int M = hl.M(175.0f);
                Point point = hl.q;
                chatActivityEnterView.s4 = Math.min(height, M + (point.x > point.y ? chatActivityEnterView.n3 : chatActivityEnterView.m3));
            }
            if (chatActivityEnterView.I7 == null) {
                chatActivityEnterView.V0.getLayoutParams().height = chatActivityEnterView.s4;
            }
            chatActivityEnterView.V0.setLayerType(2, null);
            rqaVar.requestLayout();
            if (chatActivityEnterView.i6) {
                rqaVar.setForeground(new ab1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            az1 az1Var = chatActivityEnterView.O3;
            if (az1Var != null) {
                az1Var.Z0();
            }
        }
    }

    public final long d(ob3 ob3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!ob3Var.c(bArr, 0, 1, z)) {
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
                llb.g("No valid varint length mask found");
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
            ob3Var.c(bArr, 1, i5 - 1, false);
        }
        this.a = false;
        return b(this.b, z2, bArr);
    }

    public /* synthetic */ ahc(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public ahc(Window window) {
        this.c = new dxb(new WeakReference(window), (byte) 24);
    }

    public ahc(nv4 nv4Var, boolean z, int i) {
        this.c = nv4Var;
        this.a = z;
        this.b = i;
    }

    public ahc() {
        this.c = new byte[8];
    }
}
