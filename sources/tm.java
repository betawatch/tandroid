// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tm {
    public static int m;
    public rm a;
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

    public static tm a(rm rmVar, boolean z, boolean z2) {
        int i = ztc.w0;
        tm tmVar = new tm();
        tmVar.b = new Rect();
        tmVar.c = new ArrayList();
        tmVar.g = true;
        tmVar.k = -1;
        tmVar.a = rmVar;
        tmVar.f = z;
        tmVar.h = i;
        tmVar.i = z2;
        tmVar.e = System.currentTimeMillis();
        if (z2 && fk6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            tmVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return tmVar;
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
                    sm smVar = new sm(this);
                    smVar.a();
                    arrayList.add(smVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                sm smVar2 = new sm(this);
                smVar2.a();
                arrayList.add(smVar2);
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
            sm smVar3 = (sm) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / cm.r) / smVar3.i) + smVar3.h;
            smVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            smVar3.h = i3;
            i83 i83Var = i83.g;
            float interpolation = i83Var.getInterpolation(i3);
            float U1 = cm.U1(smVar3.a, smVar3.c, interpolation);
            tm tmVar = smVar3.l;
            rm rmVar = tmVar.a;
            float f2 = smVar3.h;
            float U12 = f2 < 0.3f ? cm.U1(smVar3.b, smVar3.d, i83Var.getInterpolation(f2 / 0.3f)) : cm.U1(smVar3.d, smVar3.e, i83.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float U13 = cm.U1(smVar3.f, smVar3.g, interpolation);
            if (!tmVar.f) {
                float height = tmVar.b.height() * 0.8f;
                if (U12 > height) {
                    f = 1.0f - Utilities.i((U12 - height) / cm.M(16.0f), 1.0f, 0.0f);
                    float f3 = (U13 / 2.0f) * f;
                    canvas.save();
                    if (smVar3.j) {
                        canvas.scale(-1.0f, 1.0f, U1, U12);
                    }
                    canvas.rotate(smVar3.k, U1, U12);
                    rmVar.setAlpha((int) (Utilities.i(smVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    rmVar.setBounds((int) (U1 - f3), (int) (U12 - f3), (int) (U1 + f3), (int) (U12 + f3));
                    rmVar.draw(canvas);
                    rmVar.setAlpha(v18.d4);
                    canvas.restore();
                    if (((sm) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (U13 / 2.0f) * f;
            canvas.save();
            if (smVar3.j) {
            }
            canvas.rotate(smVar3.k, U1, U12);
            rmVar.setAlpha((int) (Utilities.i(smVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            rmVar.setBounds((int) (U1 - f32), (int) (U12 - f32), (int) (U1 + f32), (int) (U12 + f32));
            rmVar.draw(canvas);
            rmVar.setAlpha(v18.d4);
            canvas.restore();
            if (((sm) arrayList.get(i2)).h < 1.0f) {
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
            imageReceiver.i0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        rm rmVar = this.a;
        rmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.H();
        TLRPC.Document document2 = rmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = ug7.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.y1 = cyb.h(sb, i2, " ");
                int f = q14.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.c0(qy5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                qy5 b = qy5.b(document);
                String a = rk9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.c0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = ztc.h(i).h0;
            if (str != null && (tL_messages_stickerSet = l47.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = l47.d0(i).o0(str);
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
                    imageReceiver.y1 = cyb.h(sb2, i4, " ");
                    int f2 = q14.f();
                    imageReceiver.c0(qy5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.c0(qy5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.f0(new bi9(R.raw.custom_emoji_reaction, cm.M(60.0f), cm.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.x() != null) {
            imageReceiver.x().J(0, false, z);
        }
        imageReceiver.L(0);
    }
}
