// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lm {
    public static int m;
    public jm a;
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

    public static lm a(jm jmVar, boolean z, boolean z2) {
        int i = uic.t0;
        lm lmVar = new lm();
        lmVar.b = new Rect();
        lmVar.c = new ArrayList();
        lmVar.g = true;
        lmVar.k = -1;
        lmVar.a = jmVar;
        lmVar.f = z;
        lmVar.h = i;
        lmVar.i = z2;
        lmVar.e = System.currentTimeMillis();
        if (z2 && wc6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            lmVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return lmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018a A[SYNTHETIC] */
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
                    km kmVar = new km(this);
                    kmVar.a();
                    arrayList.add(kmVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                km kmVar2 = new km(this);
                kmVar2.a();
                arrayList.add(kmVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.y() == null || !imageReceiver.y().w())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.h(canvas, null);
                canvas.restore();
            } else {
                imageReceiver.h(canvas, null);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            km kmVar3 = (km) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / ul.r) / kmVar3.i) + kmVar3.h;
            kmVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            kmVar3.h = i3;
            n63 n63Var = n63.g;
            float interpolation = n63Var.getInterpolation(i3);
            float T1 = ul.T1(kmVar3.a, kmVar3.c, interpolation);
            lm lmVar = kmVar3.l;
            jm jmVar = lmVar.a;
            float f2 = kmVar3.h;
            float T12 = f2 < 0.3f ? ul.T1(kmVar3.b, kmVar3.d, n63Var.getInterpolation(f2 / 0.3f)) : ul.T1(kmVar3.d, kmVar3.e, n63.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float T13 = ul.T1(kmVar3.f, kmVar3.g, interpolation);
            if (!lmVar.f) {
                float height = lmVar.b.height() * 0.8f;
                if (T12 > height) {
                    f = 1.0f - Utilities.i((T12 - height) / ul.M(16.0f), 1.0f, 0.0f);
                    float f3 = (T13 / 2.0f) * f;
                    canvas.save();
                    if (kmVar3.j) {
                        canvas.scale(-1.0f, 1.0f, T1, T12);
                    }
                    canvas.rotate(kmVar3.k, T1, T12);
                    jmVar.setAlpha((int) (Utilities.i(kmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    jmVar.setBounds((int) (T1 - f3), (int) (T12 - f3), (int) (T1 + f3), (int) (T12 + f3));
                    jmVar.draw(canvas);
                    jmVar.setAlpha(yt7.d4);
                    canvas.restore();
                    if (((km) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (T13 / 2.0f) * f;
            canvas.save();
            if (kmVar3.j) {
            }
            canvas.rotate(kmVar3.k, T1, T12);
            jmVar.setAlpha((int) (Utilities.i(kmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            jmVar.setBounds((int) (T1 - f32), (int) (T12 - f32), (int) (T1 + f32), (int) (T12 + f32));
            jmVar.draw(canvas);
            jmVar.setAlpha(yt7.d4);
            canvas.restore();
            if (((km) arrayList.get(i2)).h < 1.0f) {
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
            imageReceiver.K();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.j0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        jm jmVar = this.a;
        jmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = jmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = k97.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = to9.l(sb, i2, " ");
                int f = cy3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(sr5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                sr5 b = sr5.b(document);
                String a = sb9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = uic.h(i).e0;
            if (str != null && (tL_messages_stickerSet = yw6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = yw6.d0(i).o0(str);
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
                    imageReceiver.w1 = to9.l(sb2, i4, " ");
                    int f2 = cy3.f();
                    imageReceiver.d0(sr5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(sr5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new d99(R.raw.custom_emoji_reaction, ul.M(60.0f), ul.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().J(0, false, z);
        }
        imageReceiver.M(0);
    }
}
