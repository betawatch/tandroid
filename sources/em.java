// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class em {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public long i;
    public boolean j;
    public float k;
    public final /* synthetic */ fm l;

    public em(fm fmVar) {
        this.l = fmVar;
    }

    public final void a() {
        long j;
        fm fmVar = this.l;
        boolean z = fmVar.f;
        ArrayList arrayList = fmVar.c;
        Rect rect = fmVar.b;
        float f = 0.0f;
        this.h = 0.0f;
        float b = b();
        float c = c();
        for (int i = 0; i < 20; i++) {
            float b2 = b();
            float c2 = c();
            float f2 = 2.1474836E9f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                float f3 = ((em) arrayList.get(i2)).c - b2;
                float f4 = ((em) arrayList.get(i2)).d - c2;
                float f5 = (f4 * f4) + (f3 * f3);
                if (f5 < f2) {
                    f2 = f5;
                }
            }
            if (f2 > f) {
                b = b2;
                c = c2;
                f = f2;
            }
        }
        float f6 = z ? 0.8f : 0.5f;
        this.c = b;
        if (b > rect.width() * f6) {
            this.a = rect.width() * f6;
        } else {
            float width = rect.width() * f6;
            this.a = width;
            if (this.c > width) {
                this.c = width - 0.1f;
            }
        }
        float height = rect.height() * 0.1f;
        gad gadVar = Utilities.c;
        this.b = z00.B(Math.abs(((int) gadVar.nextLong()) % 100), 100.0f, height, rect.height() * 0.45f);
        if (z) {
            float B = z00.B(Math.abs(((int) gadVar.nextLong()) % 100), 100.0f, rect.width() * 0.1f, rect.width() * 0.05f);
            this.f = B;
            this.g = (((Math.abs(((int) gadVar.nextLong()) % 100) / 100.0f) * 1.5f) + 1.5f) * B;
            this.d = z00.B(Math.abs(((int) gadVar.nextLong()) % 100), 100.0f, rect.height() * 0.1f, this.f / 2.0f);
            this.e = rect.height() + this.f;
            j = Math.abs(((int) gadVar.nextLong()) % 600) + 1000;
            this.i = j;
        } else {
            float B2 = z00.B(Math.abs(((int) gadVar.nextLong()) % 100), 100.0f, rect.width() * 0.1f, rect.width() * 0.05f);
            this.f = B2;
            this.g = (((Math.abs(((int) gadVar.nextLong()) % 100) / 100.0f) * 0.5f) + 1.5f) * B2;
            this.d = c;
            this.e = c + rect.height();
            j = 1800;
            this.i = 1800L;
        }
        this.i = (long) (j / 1.75f);
        this.j = gadVar.nextBoolean();
        this.k = ((((int) gadVar.nextLong()) % 100) / 100.0f) * 20.0f;
    }

    public final float b() {
        fm fmVar = this.l;
        boolean z = fmVar.f;
        Rect rect = fmVar.b;
        if (!z) {
            return (Math.abs(((int) Utilities.c.nextLong()) % 100) / 100.0f) * rect.width();
        }
        return z00.B(Math.abs(((int) Utilities.c.nextLong()) % 100), 100.0f, rect.width() * 1.5f, rect.width() * (-0.25f));
    }

    public final float c() {
        return (Math.abs(((int) Utilities.c.nextLong()) % 100) / 100.0f) * this.l.b.height() * 0.5f;
    }
}
