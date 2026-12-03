// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gm {
    public static int m;
    public em a;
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

    public static gm a(em emVar, boolean z, boolean z2) {
        int i = ygc.t0;
        gm gmVar = new gm();
        gmVar.b = new Rect();
        gmVar.c = new ArrayList();
        gmVar.g = true;
        gmVar.k = -1;
        gmVar.a = emVar;
        gmVar.f = z;
        gmVar.h = i;
        gmVar.i = z2;
        gmVar.e = System.currentTimeMillis();
        if (z2 && hc6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            gmVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return gmVar;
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
                    fm fmVar = new fm(this);
                    fmVar.a();
                    arrayList.add(fmVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                fm fmVar2 = new fm(this);
                fmVar2.a();
                arrayList.add(fmVar2);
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
            fm fmVar3 = (fm) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / pl.r) / fmVar3.i) + fmVar3.h;
            fmVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            fmVar3.h = i3;
            k63 k63Var = k63.g;
            float interpolation = k63Var.getInterpolation(i3);
            float T1 = pl.T1(fmVar3.a, fmVar3.c, interpolation);
            gm gmVar = fmVar3.l;
            em emVar = gmVar.a;
            float f2 = fmVar3.h;
            float T12 = f2 < 0.3f ? pl.T1(fmVar3.b, fmVar3.d, k63Var.getInterpolation(f2 / 0.3f)) : pl.T1(fmVar3.d, fmVar3.e, k63.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float T13 = pl.T1(fmVar3.f, fmVar3.g, interpolation);
            if (!gmVar.f) {
                float height = gmVar.b.height() * 0.8f;
                if (T12 > height) {
                    f = 1.0f - Utilities.i((T12 - height) / pl.M(16.0f), 1.0f, 0.0f);
                    float f3 = (T13 / 2.0f) * f;
                    canvas.save();
                    if (fmVar3.j) {
                        canvas.scale(-1.0f, 1.0f, T1, T12);
                    }
                    canvas.rotate(fmVar3.k, T1, T12);
                    emVar.setAlpha((int) (Utilities.i(fmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    emVar.setBounds((int) (T1 - f3), (int) (T12 - f3), (int) (T1 + f3), (int) (T12 + f3));
                    emVar.draw(canvas);
                    emVar.setAlpha(es7.d4);
                    canvas.restore();
                    if (((fm) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (T13 / 2.0f) * f;
            canvas.save();
            if (fmVar3.j) {
            }
            canvas.rotate(fmVar3.k, T1, T12);
            emVar.setAlpha((int) (Utilities.i(fmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            emVar.setBounds((int) (T1 - f32), (int) (T12 - f32), (int) (T1 + f32), (int) (T12 + f32));
            emVar.draw(canvas);
            emVar.setAlpha(es7.d4);
            canvas.restore();
            if (((fm) arrayList.get(i2)).h < 1.0f) {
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
        em emVar = this.a;
        emVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = emVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = u87.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = ep9.k(sb, i2, " ");
                int f = xx3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(er5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                er5 b = er5.b(document);
                String a = ca9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = ygc.h(i).e0;
            if (str != null && (tL_messages_stickerSet = iw6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = iw6.d0(i).o0(str);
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
                    imageReceiver.w1 = ep9.k(sb2, i4, " ");
                    int f2 = xx3.f();
                    imageReceiver.d0(er5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(er5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new l79(R.raw.custom_emoji_reaction, pl.M(60.0f), pl.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().J(0, false, z);
        }
        imageReceiver.M(0);
    }
}
