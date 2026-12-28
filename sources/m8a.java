// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m8a implements bf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wie c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ v9a e;

    public m8a(v9a v9aVar, int i, Context context, wie wieVar, Integer num) {
        this.e = v9aVar;
        this.a = i;
        this.b = context;
        this.c = wieVar;
        this.d = num;
    }

    @Override // bf9
    public final boolean e(float f, float f2, int i, View view) {
        v9a v9aVar = this.e;
        int i2 = v9aVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && v9aVar.l1 && (view instanceof f9a)) {
            if (i3 == 1 || i3 == 8) {
                v9aVar.j();
                try {
                    v9aVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                f9a f9aVar = (f9a) view;
                if (!f9aVar.r && !b6f.h(i2).p()) {
                    nn nnVar = f9aVar.e;
                    TLRPC.Document document = nnVar.document;
                    if (document == null) {
                        document = cn.e(i2, nnVar.documentId);
                    }
                    v9aVar.n(f9aVar, Long.valueOf(f9aVar.e.documentId), document, f9aVar.s, null);
                    return true;
                }
                v9aVar.W0 = f9aVar;
                v9aVar.Y0 = 0.0f;
                v9aVar.X0 = false;
                if (f9aVar.r) {
                    v9aVar.setBigReactionAnimatedEmoji(null);
                    dqb dqbVar = (dqb) sy6.e0(i2).r.get(v9aVar.W0.x.f);
                    if (dqbVar != null) {
                        v9aVar.Z0.X(yt5.b(dqbVar.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", v9aVar.W0.x, 0);
                    }
                } else {
                    v9aVar.setBigReactionAnimatedEmoji(new cn(4, i2, v9aVar.W0.e.documentId));
                }
                v9aVar.l0.invalidate();
                v9aVar.k();
                return true;
            }
            f9a f9aVar2 = (f9a) view;
            if (f9aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = f9aVar2.s;
                l8a l8aVar = new l8a(this, this.b, v9aVar.Y1, v9aVar, f9aVar2, this.c, view, tL_starGiftUnique);
                v9aVar.b1 = l8aVar;
                l8aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // bf9
    public final void j() {
        v9a v9aVar = this.e;
        if (v9aVar.W0 != null) {
            v9aVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(v9aVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new k6a(this, (byte) 1));
            ofFloat.addListener(new kw8((Object) this, (byte) 19));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(h63.f);
            ofFloat.start();
        }
    }

    @Override // bf9
    public final void p(float f) {
    }
}
