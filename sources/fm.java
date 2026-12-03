// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fm {
    public static int m;
    public dm a;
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

    public static fm a(dm dmVar, boolean z, boolean z2) {
        int i = xgc.t0;
        fm fmVar = new fm();
        fmVar.b = new Rect();
        fmVar.c = new ArrayList();
        fmVar.g = true;
        fmVar.k = -1;
        fmVar.a = dmVar;
        fmVar.f = z;
        fmVar.h = i;
        fmVar.i = z2;
        fmVar.e = System.currentTimeMillis();
        if (z2 && fc6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            fmVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return fmVar;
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
                    em emVar = new em(this);
                    emVar.a();
                    arrayList.add(emVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                em emVar2 = new em(this);
                emVar2.a();
                arrayList.add(emVar2);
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
            em emVar3 = (em) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / ol.r) / emVar3.i) + emVar3.h;
            emVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            emVar3.h = i3;
            j63 j63Var = j63.g;
            float interpolation = j63Var.getInterpolation(i3);
            float S1 = ol.S1(emVar3.a, emVar3.c, interpolation);
            fm fmVar = emVar3.l;
            dm dmVar = fmVar.a;
            float f2 = emVar3.h;
            float S12 = f2 < 0.3f ? ol.S1(emVar3.b, emVar3.d, j63Var.getInterpolation(f2 / 0.3f)) : ol.S1(emVar3.d, emVar3.e, j63.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float S13 = ol.S1(emVar3.f, emVar3.g, interpolation);
            if (!fmVar.f) {
                float height = fmVar.b.height() * 0.8f;
                if (S12 > height) {
                    f = 1.0f - Utilities.i((S12 - height) / ol.M(16.0f), 1.0f, 0.0f);
                    float f3 = (S13 / 2.0f) * f;
                    canvas.save();
                    if (emVar3.j) {
                        canvas.scale(-1.0f, 1.0f, S1, S12);
                    }
                    canvas.rotate(emVar3.k, S1, S12);
                    dmVar.setAlpha((int) (Utilities.i(emVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    dmVar.setBounds((int) (S1 - f3), (int) (S12 - f3), (int) (S1 + f3), (int) (S12 + f3));
                    dmVar.draw(canvas);
                    dmVar.setAlpha(ds7.d4);
                    canvas.restore();
                    if (((em) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (S13 / 2.0f) * f;
            canvas.save();
            if (emVar3.j) {
            }
            canvas.rotate(emVar3.k, S1, S12);
            dmVar.setAlpha((int) (Utilities.i(emVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            dmVar.setBounds((int) (S1 - f32), (int) (S12 - f32), (int) (S1 + f32), (int) (S12 + f32));
            dmVar.draw(canvas);
            dmVar.setAlpha(ds7.d4);
            canvas.restore();
            if (((em) arrayList.get(i2)).h < 1.0f) {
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
        dm dmVar = this.a;
        dmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = dmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = s87.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = cn9.l(sb, i2, " ");
                int f = wx3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(cr5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                cr5 b = cr5.b(document);
                String a = aa9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = xgc.h(i).e0;
            if (str != null && (tL_messages_stickerSet = gw6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = gw6.d0(i).o0(str);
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
                    imageReceiver.w1 = cn9.l(sb2, i4, " ");
                    int f2 = wx3.f();
                    imageReceiver.d0(cr5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(cr5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new k79(R.raw.custom_emoji_reaction, ol.M(60.0f), ol.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().J(0, false, z);
        }
        imageReceiver.M(0);
    }
}
