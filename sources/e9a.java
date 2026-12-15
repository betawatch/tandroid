// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e9a implements xf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cyb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ paa e;

    public e9a(paa paaVar, int i, Context context, cyb cybVar, Integer num) {
        this.e = paaVar;
        this.a = i;
        this.b = context;
        this.c = cybVar;
        this.d = num;
    }

    @Override // xf9
    public final void e() {
        paa paaVar = this.e;
        if (paaVar.T0 != null) {
            paaVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(paaVar.V0, 0.0f);
            ofFloat.addUpdateListener(new h29(this, (byte) 28));
            ofFloat.addListener(new c19((Object) this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
        }
    }

    @Override // xf9
    public final boolean g(float f, float f2, int i, View view) {
        paa paaVar = this.e;
        int i2 = paaVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && paaVar.i1 && (view instanceof x9a)) {
            if (i3 == 1 || i3 == 8) {
                paaVar.k();
                try {
                    paaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                x9a x9aVar = (x9a) view;
                if (!x9aVar.s && !ilc.h(i2).p()) {
                    bn bnVar = x9aVar.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    paaVar.o(x9aVar, Long.valueOf(x9aVar.e.documentId), document, x9aVar.w, null);
                    return true;
                }
                paaVar.T0 = x9aVar;
                paaVar.V0 = 0.0f;
                paaVar.U0 = false;
                if (x9aVar.s) {
                    paaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i2).r.get(paaVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        paaVar.W0.Z(vt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", paaVar.T0.y, 0);
                    }
                } else {
                    paaVar.setBigReactionAnimatedEmoji(new qm(4, i2, paaVar.T0.e.documentId));
                }
                paaVar.i0.invalidate();
                paaVar.l();
                return true;
            }
            x9a x9aVar2 = (x9a) view;
            if (x9aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = x9aVar2.w;
                d9a d9aVar = new d9a(this, this.b, paaVar.V1, paaVar, x9aVar2, this.c, view, tL_starGiftUnique);
                paaVar.Y0 = d9aVar;
                d9aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // xf9
    public final void h(float f) {
    }
}
