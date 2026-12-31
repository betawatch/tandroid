// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class oo6 {
    public static final ExecutorService a = Executors.newFixedThreadPool(4);

    public static Bitmap a(jye jyeVar, double d, double d2, int i, int i2) {
        final jye jyeVar2 = jyeVar;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(jyeVar2.d());
        float pow = (float) Math.pow(2.0d, 0.0d);
        int i3 = jyeVar2.d;
        double sin = Math.sin(Math.toRadians(Math.max(-85.0511d, Math.min(85.0511d, d))));
        double d3 = i3 * pow;
        double d4 = 32768.0d * d3;
        double d5 = i;
        double d6 = (d5 / 2.0d) - (((d2 + 180.0d) / 360.0d) * d4);
        double d7 = i2;
        double log = (d7 / 2.0d) - ((0.5d - (Math.log((sin + 1.0d) / (1.0d - sin)) / 12.566370614359172d)) * d4);
        int floor = (int) Math.floor((-d6) / d3);
        int floor2 = (int) Math.floor((d5 - d6) / d3);
        int max = Math.max(0, (int) Math.floor((-log) / d3));
        int min = Math.min(32767, (int) Math.floor((d7 - log) / d3));
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (final int i4 = max; i4 <= min; i4++) {
            int i5 = floor;
            while (i5 <= floor2) {
                int i6 = max;
                final int i7 = ((i5 % 32768) + 32768) % 32768;
                int i8 = i5;
                double d8 = d6;
                if (hashSet.add(Long.valueOf(((i7 >> 1) << 32) | (i4 >> 1)))) {
                    final int i9 = 15;
                    arrayList.add(a.submit(new Callable() { // from class: no6
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            jye jyeVar3 = jye.this;
                            hye hyeVar = new hye(jyeVar3, i9, i7, i4);
                            jyeVar3.h(hyeVar.e, hyeVar.f, hyeVar.g);
                            return null;
                        }
                    }));
                }
                i5 = i8 + 1;
                max = i6;
                d6 = d8;
            }
        }
        int i10 = max;
        double d9 = d6;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            try {
                ((Future) obj).get();
            } catch (Exception e) {
                throw new IOException(e);
            }
        }
        int[] iArr = {floor >> 1, i10 >> 1, floor2 >> 1, min >> 1};
        int i12 = i10;
        while (i12 <= min) {
            int i13 = floor;
            while (i13 <= floor2) {
                canvas.save();
                canvas.translate((float) ((i13 * d3) + d9), (float) ((i12 * d3) + log));
                canvas.scale(pow, pow);
                long nanoTime = System.nanoTime();
                hye hyeVar = new hye(jyeVar2, 15, ((i13 % 32768) + 32768) % 32768, i12);
                int i14 = min;
                hyeVar.j = jyeVar2.h(hyeVar.e, hyeVar.f, hyeVar.g);
                long nanoTime2 = System.nanoTime();
                canvas.save();
                canvas.clipRect(0, 0, i3, i3);
                Canvas canvas2 = canvas;
                jyeVar2.b(canvas2, hyeVar, nanoTime, nanoTime2, iArr);
                canvas2.restore();
                canvas2.restore();
                i13++;
                jyeVar2 = jyeVar;
                canvas = canvas2;
                floor2 = floor2;
                min = i14;
                pow = pow;
            }
            i12++;
            jyeVar2 = jyeVar;
            min = min;
            pow = pow;
        }
        return createBitmap;
    }
}
