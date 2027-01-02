// default package

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k84 extends i13 {
    public final yg2 b;
    public final wog c;
    public final Object d;
    public boolean e;

    public k84(wog wogVar) {
        super((byte) 2);
        this.b = new yg2((byte) 3);
        this.d = new Object();
        this.e = true;
        this.c = wogVar;
    }

    public final void finalize() {
        try {
            synchronized (this.d) {
                if (this.e) {
                    Log.w("FaceDetector", "FaceDetector was not released with FaceDetector.release()");
                    l();
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // i13
    public final void l() {
        super.l();
        synchronized (this.d) {
            if (this.e) {
                this.c.l();
                this.e = false;
            }
        }
    }

    public final SparseArray q(qg2 qg2Var) {
        ByteBuffer u;
        i84[] n;
        Bitmap bitmap = (Bitmap) qg2Var.d;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            u = ByteBuffer.allocateDirect(((((height + 1) / 2) * ((width + 1) / 2)) << 1) + i);
            int i2 = i;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 % width;
                int i5 = i3 / width;
                int pixel = bitmap.getPixel(i4, i5);
                float red = Color.red(pixel);
                float green = Color.green(pixel);
                float blue = Color.blue(pixel);
                u.put(i3, (byte) ((0.114f * blue) + (0.587f * green) + (0.299f * red)));
                if (i5 % 2 == 0 && i4 % 2 == 0) {
                    float i6 = sr2.i(blue, 0.5f, ((-0.331f) * green) + ((-0.169f) * red), 128.0f);
                    float i7 = sr2.i(blue, -0.081f, (green * (-0.419f)) + (red * 0.5f), 128.0f);
                    int i8 = i2 + 1;
                    u.put(i2, (byte) i6);
                    i2 += 2;
                    u.put(i8, (byte) i7);
                }
            }
        } else {
            u = qg2Var.u();
        }
        synchronized (this.d) {
            if (!this.e) {
                throw new IllegalStateException("Cannot use detector after release()");
            }
            wog wogVar = this.c;
            c7i.h(u);
            n = wogVar.n(u, tpi.b(qg2Var));
        }
        HashSet hashSet = new HashSet();
        SparseArray sparseArray = new SparseArray(n.length);
        int i9 = 0;
        for (i84 i84Var : n) {
            int i10 = i84Var.a;
            i9 = Math.max(i9, i10);
            if (hashSet.contains(Integer.valueOf(i10))) {
                i10 = i9 + 1;
                i9 = i10;
            }
            hashSet.add(Integer.valueOf(i10));
            sparseArray.append(this.b.k0(i10), i84Var);
        }
        return sparseArray;
    }
}
