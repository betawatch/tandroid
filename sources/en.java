// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class en {
    public static int m;
    public cn a;
    public Rect b;
    public ArrayList c;
    public View d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public ImageReceiver j;
    public int k;
    public long l;

    public static en a(cn cnVar, boolean z, boolean z2) {
        int i = t9f.w0;
        en enVar = new en();
        enVar.b = new Rect();
        enVar.c = new ArrayList();
        enVar.g = true;
        enVar.k = -1;
        enVar.a = cnVar;
        enVar.f = z;
        enVar.h = i;
        enVar.i = z2;
        enVar.e = System.currentTimeMillis();
        if (z2 && tuh.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            enVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return enVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0189 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        Rect rect = this.b;
        ImageReceiver imageReceiver = this.j;
        ArrayList arrayList = this.c;
        boolean z = this.f;
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() < 12) {
                long j = currentTimeMillis - this.e;
                if (j < 1500 && j > 200 && currentTimeMillis - this.l > 50 && ((int) Utilities.c.nextLong()) % 6 == 0) {
                    dn dnVar = new dn(this);
                    dnVar.a();
                    arrayList.add(dnVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                dn dnVar2 = new dn(this);
                dnVar2.a();
                arrayList.add(dnVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.x() == null || !imageReceiver.x().w())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.g(canvas);
                canvas.restore();
            } else {
                imageReceiver.g(canvas);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            dn dnVar3 = (dn) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / nm.r) / dnVar3.i) + dnVar3.h;
            dnVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            dnVar3.h = i3;
            i63 i63Var = i63.g;
            float interpolation = i63Var.getInterpolation(i3);
            float V1 = nm.V1(dnVar3.a, dnVar3.c, interpolation);
            en enVar = dnVar3.l;
            cn cnVar = enVar.a;
            float f2 = dnVar3.h;
            float V12 = f2 < 0.3f ? nm.V1(dnVar3.b, dnVar3.d, i63Var.getInterpolation(f2 / 0.3f)) : nm.V1(dnVar3.d, dnVar3.e, i63.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float V13 = nm.V1(dnVar3.f, dnVar3.g, interpolation);
            if (!enVar.f) {
                float height = enVar.b.height() * 0.8f;
                if (V12 > height) {
                    f = 1.0f - Utilities.i((V12 - height) / nm.M(16.0f), 1.0f, 0.0f);
                    float f3 = (V13 / 2.0f) * f;
                    canvas.save();
                    if (dnVar3.j) {
                        canvas.scale(-1.0f, 1.0f, V1, V12);
                    }
                    canvas.rotate(dnVar3.k, V1, V12);
                    cnVar.setAlpha((int) (Utilities.i(dnVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    cnVar.setBounds((int) (V1 - f3), (int) (V12 - f3), (int) (V1 + f3), (int) (V12 + f3));
                    cnVar.draw(canvas);
                    cnVar.setAlpha(ex7.d4);
                    canvas.restore();
                    if (((dn) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (V13 / 2.0f) * f;
            canvas.save();
            if (dnVar3.j) {
            }
            canvas.rotate(dnVar3.k, V1, V12);
            cnVar.setAlpha((int) (Utilities.i(dnVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            cnVar.setBounds((int) (V1 - f32), (int) (V12 - f32), (int) (V1 + f32), (int) (V12 + f32));
            cnVar.draw(canvas);
            cnVar.setAlpha(ex7.d4);
            canvas.restore();
            if (((dn) arrayList.get(i2)).h < 1.0f) {
            }
            i2++;
        }
        canvas.restore();
        View view = this.d;
        if (view != null) {
            view.invalidate();
        }
        this.g = false;
    }

    public final boolean c() {
        return System.currentTimeMillis() - this.e > 2500;
    }

    public final void d(View view) {
        this.a.o(view);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.J();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.h0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        lsb lsbVar;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        cn cnVar = this.a;
        cnVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.H();
        TLRPC.Document document2 = cnVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String W = dc7.W(document2, null, null);
        if (W == null || (lsbVar = (lsb) zz6.e0(i).r.get(W)) == null || (document = lsbVar.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.y1 = mob.k(sb, i2, " ");
                int f = sz3.f();
                TLRPC.Document document3 = lsbVar.around_animation;
                z = true;
                imageReceiver.b0(au5.b(lsbVar.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                au5 b = au5.b(document);
                String a = we9.a();
                TLRPC.Document document4 = lsbVar.around_animation;
                z = true;
                imageReceiver.b0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = t9f.h(i).h0;
            if (str != null && (tL_messages_stickerSet = zz6.e0(i).r0(str)) == null) {
                tL_messages_stickerSet = zz6.e0(i).p0(str);
            }
            if (tL_messages_stickerSet != null) {
                int i3 = this.k;
                if (i3 < 0) {
                    i3 = Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size());
                    this.k = i3;
                }
                if (z3) {
                    StringBuilder sb2 = new StringBuilder();
                    int i4 = m;
                    m = i4 + 1;
                    imageReceiver.y1 = mob.k(sb2, i4, " ");
                    int f2 = sz3.f();
                    imageReceiver.b0(au5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.b0(au5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.e0(new ic9(R.raw.custom_emoji_reaction, nm.M(60.0f), nm.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.x() != null) {
            imageReceiver.x().J(0, false, z);
        }
        imageReceiver.L(0);
    }
}
